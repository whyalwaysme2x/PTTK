package model;

public class ManagementStaff {
    private int id;
    private Staff staff;
    private String position;

    public ManagementStaff() {}

    public ManagementStaff(int id, Staff staff, String position) {
        this.id = id;
        this.staff = staff;
        this.position = position;
    }

    // Getters & setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Staff getStaff() { return staff; }
    public void setStaff(Staff staff) { this.staff = staff; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
}
