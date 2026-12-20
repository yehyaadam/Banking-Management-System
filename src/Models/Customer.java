package Models;

import java.util.Objects;
import java.util.UUID;

public class Customer {
    private final UUID customerID;
    private String fullName;
    private String email;
    private String phone;

    public Customer(String fullName, String email, String phone) {
        if(fullName != null && !fullName.trim().isEmpty() && email != null && !email.trim().isEmpty() && phone != null && !phone.trim().isEmpty()) {
            this.fullName = fullName.trim();
            this.email = email.trim();
            this.phone = phone.trim();
            this.customerID = UUID.randomUUID();
        }
        else
            throw new IllegalArgumentException("Enter Valid Data to Create Customer");
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if(fullName != null && !fullName.trim().isEmpty())
            this.fullName = fullName.trim();
        else
            throw new IllegalArgumentException("Enter Valid Customer's Full Name");
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if(email != null && !email.trim().isEmpty())
            this.email = email.trim();
        else
            throw new IllegalArgumentException("Enter Valid Customer's Email");
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        if(phone != null && !phone.trim().isEmpty())
            this.phone = phone.trim();
        else
            throw new IllegalArgumentException("Enter Valid Customer's Phone");
    }

    public UUID getCustomerID() {
        return customerID;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return Objects.equals(customerID, customer.customerID);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(customerID);
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customerID=" + customerID +
                ", fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}
