#!/bin/bash
# Run this in AWS CloudShell (or local AWS CLI configured for the
# codingretro / 576098769808 account, region us-east-2).
#
# It fixes internet connectivity for the comp4410-music-db RDS instance:
#   1. Finds or creates+attaches an Internet Gateway on the VPC.
#   2. Adds a 0.0.0.0/0 -> IGW route to the route table(s) used by the
#      DB's subnets (so the public IP actually has a path to the internet).

set -e
REGION="us-east-2"
VPC_ID="vpc-075e177b803e760b4"
SUBNETS=(subnet-055fa77735aef0fc8 subnet-0dadb55df6f4d9051 subnet-03b6310a810d2dc83)

echo "== Checking for an Internet Gateway attached to $VPC_ID =="
IGW_ID=$(aws ec2 describe-internet-gateways --region "$REGION" \
  --filters "Name=attachment.vpc-id,Values=$VPC_ID" \
  --query "InternetGateways[0].InternetGatewayId" --output text)

if [ "$IGW_ID" == "None" ] || [ -z "$IGW_ID" ]; then
  echo "No IGW attached. Creating a new one..."
  IGW_ID=$(aws ec2 create-internet-gateway --region "$REGION" \
    --tag-specifications 'ResourceType=internet-gateway,Tags=[{Key=Name,Value=comp4410-igw}]' \
    --query "InternetGateway.InternetGatewayId" --output text)
  echo "Created $IGW_ID, attaching to $VPC_ID..."
  aws ec2 attach-internet-gateway --region "$REGION" \
    --internet-gateway-id "$IGW_ID" --vpc-id "$VPC_ID"
else
  echo "Found existing IGW: $IGW_ID"
fi

echo
echo "== Fixing routes for the DB's subnets =="
for SUBNET in "${SUBNETS[@]}"; do
  echo "--- Subnet $SUBNET ---"
  RTB_ID=$(aws ec2 describe-route-tables --region "$REGION" \
    --filters "Name=association.subnet-id,Values=$SUBNET" \
    --query "RouteTables[0].RouteTableId" --output text)

  if [ "$RTB_ID" == "None" ] || [ -z "$RTB_ID" ]; then
    echo "  No explicit route table association, using the VPC's main route table."
    RTB_ID=$(aws ec2 describe-route-tables --region "$REGION" \
      --filters "Name=vpc-id,Values=$VPC_ID" "Name=association.main,Values=true" \
      --query "RouteTables[0].RouteTableId" --output text)
  fi

  echo "  Route table: $RTB_ID"
  aws ec2 create-route --region "$REGION" \
    --route-table-id "$RTB_ID" \
    --destination-cidr-block 0.0.0.0/0 \
    --gateway-id "$IGW_ID" \
    2>&1 | grep -v "RouteAlreadyExists" || echo "  (route already exists, that's fine)"
done

echo
echo "== Final route table check =="
aws ec2 describe-route-tables --region "$REGION" \
  --filters "Name=vpc-id,Values=$VPC_ID" \
  --query "RouteTables[].{RouteTableId:RouteTableId,Routes:Routes[].{Dest:DestinationCidrBlock,Gateway:GatewayId}}" \
  --output table

echo
echo "Done. Internet Gateway: $IGW_ID"
echo "Wait ~10-20 seconds for the change to propagate, then test the connection again."

