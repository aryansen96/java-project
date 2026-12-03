package model;

public class Admin extends Person {
    private int adminId;
    private String password;

    public Admin() {}

    public Admin(int adminId, String name, String email, String password) {
        super(name, email);
        this.adminId = adminId;
        this.password = password;
    }

    public int getAdminId() { return adminId; }
    public void setAdminId(int adminId) { this.adminId = adminId; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
