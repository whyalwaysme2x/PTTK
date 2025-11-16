package model;

import java.util.Date;

public class User {

    private int id;
    private String username;
    private String password;
    private String fullName;
    private Date birthDate;
    private String address;
    private String phone;
    private String role;
    private String email;  // thêm field email

    public User() {
    }

    /**
     * Constructor cũ: (int, String, String, Date, String, String, String)
     * để tương thích với Customer, Staff đang gọi super(...)
     * Giả sử thứ tự là:
     *  id, username, password, birthDate, address, phone, role
     */
    public User(int id,
                String username,
                String password,
                Date birthDate,
                String address,
                String phone,
                String role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.birthDate = birthDate;
        this.address = address;
        this.phone = phone;
        this.role = role;
    }

    // (tuỳ chọn) Constructor đầy đủ hơn nếu sau này cần
    public User(int id,
                String username,
                String password,
                Date birthDate,
                String fullName,
                String address,
                String phone,
                String role,
                String email) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.birthDate = birthDate;
        this.fullName = fullName;
        this.address = address;
        this.phone = phone;
        this.role = role;
        this.email = email;
    }

    // --- Getter & Setter ---

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    // --- Email ---

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
