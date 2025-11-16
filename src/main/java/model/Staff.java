package model;

import java.util.Date;
import java.util.Objects;

public class Staff extends User {

    private String position; // "MANAGER", "WAREHOUSE", ...

    public Staff() {
        super();
    }

    public Staff(String position, int id, String username,
                 String fullName, Date birthDate,
                 String address, String phone, String role) {
        super(id, username, fullName, birthDate, address, phone, role);
        this.position = position;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Staff)) return false;
        Staff other = (Staff) obj;
        return this.getId() == other.getId();
    }
}
