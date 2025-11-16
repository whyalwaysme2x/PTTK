package model;

import java.util.Date;

public class Customer extends User {

    private String membershipCardNo;

    public Customer() {
        super();
    }

    public Customer(int id, String username, String fullName,
                    Date birthDate, String address, String phone, String role) {
        super(id, username, fullName, birthDate, address, phone, role);
    }

    public String getMembershipCardNo() {
        return membershipCardNo;
    }

    public void setMembershipCardNo(String membershipCardNo) {
        this.membershipCardNo = membershipCardNo;
    }
}
