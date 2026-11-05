# COMP 4410 Music Streaming Database

A MySQL database and Java GUI for a mock online music streaming service. The system is designed to manage a music catalog, member subscriptions and listening sessions, playlists, streaming history, and administrator reporting.

## Team

- Seth Audia
- Kensington McGill
- Sarah Reneau
- Landen Riley

## Getting Started (How to Run the Code)

You do **not** need an AWS account or any AWS setup to run this project. The database already lives on AWS RDS (MySQL) and is reachable over the internet — you just need credentials in a local `.env` file.

### Prerequisites

1. **Java 21 (JDK)** — check with `java -version`.
2. **Maven** — check with `mvn -version`. (On macOS: `brew install maven`.)

That's it. You do **not** need to install MySQL, JavaFX, or any JDBC driver by hand — the `pom.xml` tells Maven to download all of those automatically the first time you build. You never need to edit the xml file.

### One-time setup

1. Clone/pull the repo and open a terminal in the `sound-ledger` folder.
2. Copy the env template:

   ```bash
   cp .env.example .env
   ```

3. Open `.env` and fill in `DB_USER` and `DB_PASSWORD` with your own MySQL login (ask Landen for one if you don't have it yet). `DB_HOST`, `DB_PORT`, and `DB_NAME` are already correct in the template.
4. `.env` is gitignored — never commit it or paste credentials in chat/email.

### Running things

All commands are run from the `sound-ledger` folder.

| What you want to do | Command |
| --- | --- |
| Verify your DB connection works | `mvn compile exec:java` |
| Run the JavaFX GUI (`Main`) | `mvn clean javafx:run` |

Start with `mvn compile exec:java` — it runs `TestConnection`, which just connects to RDS and prints the server version. If you see `Connected!`, your setup is done and `mvn javafx:run` will work too.

### Windows setup and run

1. Install **Java 21 (Temurin JDK 21)** from [adoptium.net](https://adoptium.net) and **Maven** from [maven.apache.org](https://maven.apache.org/download.cgi). Check both in a new PowerShell window:

   ```powershell
   java -version
   mvn -version
   ```

   If `mvn` is not recognized, add Maven's `bin` folder to your `PATH` and open a new window.

2. Open PowerShell in the `sound-ledger` folder and create your `.env` file:

   ```powershell
   Copy-Item .env.example .env
   ```

   Edit `.env` in Notepad or VS Code and fill in your `DB_USER` and `DB_PASSWORD`. Make sure the file is named `.env` and not `.env.txt`. Windows can hide the extension, so check it in File Explorer.

3. Run the GUI:

   ```powershell
   mvn javafx:run
   ```

   The first run downloads JavaFX and other dependencies, so it can take a few minutes. The window stays open until you close the app or press `Ctrl+C` in the terminal.

### Choosing a database at startup

When the GUI starts, it asks which database to use:

- **Landen's AWS** uses the `DB_*` settings in `.env`.
- **Local instance** uses the `LOCAL_DB_*` settings in `.env` and never touches AWS.

The app checks the connection before opening. If it fails, an error appears and you can pick again or quit.

### Troubleshooting

- **`Missing DB_HOST in .env file`** — you skipped the `.env` setup, or you ran Maven from the wrong directory. The `.env` must sit in the same folder as `pom.xml`, and you must run Maven from that folder.
- **`Access denied for user ...`** — wrong `DB_USER`/`DB_PASSWORD` in your `.env`.
- **Connection times out** — this is an AWS-side problem, not your setup. Quick check from any terminal: `nc -z -G 5 comp4410-music-db.cpgs2m2e477j.us-east-2.rds.amazonaws.com 3306` — if it doesn't print "succeeded", tell Landen. Whoever administers the AWS account should verify, in the RDS console (us-east-2):
  1. The `comp4410-music-db` instance status is **Available** (not Stopped).
  2. **Publicly accessible** is set to **Yes**.
  3. The instance's **security group** has an inbound rule allowing **MySQL/Aurora (TCP 3306)** from the team's IPs (or `0.0.0.0/0` for the demo).
  4. If all of the above look right, run `scripts/fix-rds-internet-access.sh` in AWS CloudShell to repair the VPC's internet-gateway routing.
- **JavaFX/`Main` won't launch** — use `mvn javafx:run` (not `java Main`); the Maven plugin wires up the JavaFX modules for you.

## Project Status

Status as of October 26, 2026. Phase I and Phase II design work has been completed and documented. Phase III implementation and demonstrations remain.

### Completed

- **Phase I: Conceptual design (October 2)**: project purpose, enterprise assumptions, and an ER diagram were prepared.
- **Phase II: Logical design (report dated October 19)**: the ER model was revised; relational schemas, keys, relationships, and a MySQL Workbench schema/table model were documented.
- **Landen Riley** completed the constraints task for Phase I and the ER-to-relational-schema conversion for Phase II, according to the team task lists.

### Remaining Work

- Build and verify the MySQL database, integrity constraints, and sufficient sample data.
- Implement login/logout triggers or equivalent database logic that records active member sessions and enforces each subscription's simultaneous-login limit (one or three).
- Build the Java GUI and connect it to MySQL. The interface should support member and administrator workflows.
- Implement and test the required queries:
  - Browse songs using artist, album, genre, release-date range, and keywords, with filters for award-winning songs and songs not previously streamed; show each song's Spotify or Apple Music link.
  - View a member's timestamped streaming history, playlists and their songs, and most-listened-to artists.
  - Let administrators see members who streamed a selected song, hourly stream counts for the last 24 hours, the top ten songs for the last month, and artists ranked by stream count.
- Implement and test the required transactions: mock song streaming with timestamp recording; create/delete playlists and add/remove songs; update a member profile; add/remove members; and add/remove or edit songs, albums, and artists as an administrator.
- Complete the query demonstration by **November 6, 2026**, and demonstrate the finished system on **December 4, 2026**.
- Prepare the final report with the purpose, assumptions, ER and schema diagrams, GUI screenshots, trigger explanations, limitations, and possible improvements. Submit the zipped source folder through Blackboard.

Implementation task owners and progress should be updated here as the team assigns and completes the work.

## Project Requirements

- **Database:** MySQL.
- **Application:** Java GUI; streaming is a mock activity and does not play audio.
- **Plans:** one active login or up to three simultaneous active logins per membership.
- **Core data:** songs, albums, artists (solo artists and music groups), group members, songwriters, awards, users, subscription plans, playlists, and stream events.
