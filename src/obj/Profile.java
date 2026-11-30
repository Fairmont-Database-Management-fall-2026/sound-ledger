package obj;

// class for editing users' information

public class Profile {
    private final String name;
    private final String email;
    private final String address;
    private final Long phone;
    private final String username;
    private final String plan;

    public Profile(String name, String email, String address, Long phone, String username, String plan) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.phone = phone;
        this.username = username;
        this.plan = plan;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public Long getPhone() {
        return phone;
    }

    public String getUsername() {
        return username;
    }

    public String getPlan() {
        return plan;
    }
}
