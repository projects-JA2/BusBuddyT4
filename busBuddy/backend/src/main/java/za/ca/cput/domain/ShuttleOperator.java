//package za.ca.cput.domain;
//
//import jakarta.persistence.*;
//
//import java.util.List;
//
//@Entity
//@Table(name = "shuttle_operator")
//public class ShuttleOperator {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long operatorId;
//
//    private String firstName;
//    private String lastName;
//
//    @Column(unique = true, nullable = false)
//    private String email;
//    private String password;
//    private String licenseNumber;
//
//
//    @OneToOne(mappedBy = "operator")
//    private Shuttle assignedShuttle;
//
//    protected ShuttleOperator() {}
//
//    private ShuttleOperator(Builder builder) {
//        this.operatorId = builder.operatorId;
//        this.firstName = builder.firstName;
//        this.lastName = builder.lastName;
//        this.email = builder.email;
//        this.password = builder.password;
//        this.licenseNumber = builder.licenseNumber;
//        this.assignedShuttle = builder.assignedShuttle;
//    }
//
//    // Getters and setters
//    public Long getOperatorId() { return operatorId; }
//    public String getFirstName() { return firstName; }
//    public String getLastName() { return lastName; }
//    public String getEmail() { return email; }
//    public String getPassword() { return password; }
//    public String getLicenseNumber() { return licenseNumber; }
//    public Shuttle getAssignedShuttle() { return assignedShuttle; }
//
//    public ShuttleOperator setAssignedShuttle(Shuttle shuttle) { this.assignedShuttle = shuttle; return this; }
//
//    @Override
//    public String toString() {
//        return "ShuttleOperator{" +
//                "operatorId=" + operatorId +
//                ", firstName='" + firstName + '\'' +
//                ", lastName='" + lastName + '\'' +
//                ", email='" + email + '\'' +
//                ", licenseNumber='" + licenseNumber + '\'' +
//                '}';
//    }
//
//    // Builder with copy method
//    public static class Builder {
//        private Long operatorId;
//        private String firstName;
//        private String lastName;
//        private String email;
//        private String password;
//        private String licenseNumber;
//        private Shuttle assignedShuttle;
//
//        public Builder setOperatorId(Long operatorId) { this.operatorId = operatorId; return this; }
//        public Builder setFirstName(String firstName) { this.firstName = firstName; return this; }
//        public Builder setLastName(String lastName) { this.lastName = lastName; return this; }
//        public Builder setEmail(String email) { this.email = email; return this; }
//        public Builder setPassword(String password) { this.password = password; return this; }
//        public Builder setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; return this; }
//        public Builder setAssignedShuttle(Shuttle shuttle) { this.assignedShuttle = shuttle; return this; }
//
//        // **Copy method**
//        public Builder copy(ShuttleOperator operator) {
//            this.operatorId = operator.getOperatorId();
//            this.firstName = operator.getFirstName();
//            this.lastName = operator.getLastName();
//            this.email = operator.getEmail();
//            this.password = operator.getPassword();
//            this.licenseNumber = operator.getLicenseNumber();
//            return this;
//        }
//
//        public ShuttleOperator build() { return new ShuttleOperator(this); }
//    }
//}

package za.ca.cput.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "shuttle_operator")
public class ShuttleOperator {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long operatorId;

    private String firstName;
    private String lastName;

    @Column(unique = true, nullable = false)
    private String email;
    private String password;
    private String licenseNumber;

    @OneToOne(mappedBy = "operator", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private Shuttle assignedShuttle;

    protected ShuttleOperator() {}

    private ShuttleOperator(Builder builder) {
        this.operatorId = builder.operatorId;
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.email = builder.email;
        this.password = builder.password;
        this.licenseNumber = builder.licenseNumber;
        this.assignedShuttle = builder.assignedShuttle;
    }

    public Long getOperatorId() { return operatorId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getLicenseNumber() { return licenseNumber; }
    public Shuttle getAssignedShuttle() { return assignedShuttle; }

    public void setAssignedShuttle(Shuttle shuttle) {
        this.assignedShuttle = shuttle;
        if (shuttle != null && shuttle.getOperator() != this) {
            shuttle.setOperator(this);
        }
    }

    @Override
    public String toString() {
        return "ShuttleOperator{" +
                "operatorId=" + operatorId +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", licenseNumber='" + licenseNumber + '\'' +
                '}';
    }

    // Builder
    public static class Builder {
        private Long operatorId;
        private String firstName;
        private String lastName;
        private String email;
        private String password;
        private String licenseNumber;
        private Shuttle assignedShuttle;

        public Builder setOperatorId(Long operatorId) { this.operatorId = operatorId; return this; }
        public Builder setFirstName(String firstName) { this.firstName = firstName; return this; }
        public Builder setLastName(String lastName) { this.lastName = lastName; return this; }
        public Builder setEmail(String email) { this.email = email; return this; }
        public Builder setPassword(String password) { this.password = password; return this; }
        public Builder setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; return this; }
        public Builder setAssignedShuttle(Shuttle shuttle) { this.assignedShuttle = shuttle; return this; }

        public Builder copy(ShuttleOperator operator) {
            this.operatorId = operator.getOperatorId();
            this.firstName = operator.getFirstName();
            this.lastName = operator.getLastName();
            this.email = operator.getEmail();
            this.password = operator.getPassword();
            this.licenseNumber = operator.getLicenseNumber();
            this.assignedShuttle = operator.getAssignedShuttle();
            return this;
        }

        public ShuttleOperator build() { return new ShuttleOperator(this); }
    }
}

