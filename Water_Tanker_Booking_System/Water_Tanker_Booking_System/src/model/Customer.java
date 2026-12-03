package model;

public class Customer extends Person {
    private int customerId;
    private String password;
    private String mobile;
    private String address;

    public Customer() {}

    public Customer(String name, String email, String password, String mobile, String address) {
        super(name, email);
        this.password = password;
        this.mobile = mobile;
        this.address = address;
    }

    public Customer(int customerId, String name, String email, String password, String mobile, String address) {
        super(name, email);
        this.customerId = customerId;
        this.password = password;
        this.mobile = mobile;
        this.address = address;
    }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }
    public String getAddress() { return address; }

    public void setAddress(String address2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setAddress'");
    }
}
