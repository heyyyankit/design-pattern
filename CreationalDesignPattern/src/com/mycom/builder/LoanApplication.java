package com.mycom.builder;

public class LoanApplication {
    // mandatory
    private String applicantName;
    // optional
    private double amount;
    private int tenure;
    private String type;

    // Accessing Static Inner Class
    private LoanApplication(Builder builder) {
        // Can be accessed by using reference variable instead of Class Name
        this.applicantName = builder.applicantName;
        this.amount = builder.amount;
        this.tenure = builder.tenure;
        this.type = builder.type;
    }
    // Inner class to
    public static class Builder {
        // mandatory
        private String applicantName;
        // optional
        private double amount;
        private int tenure;
        private String type;

        Builder(String name){
            this.applicantName = name;
        }

        public Builder setAmount(double amount) {
            this.amount = amount;
            return this;
        }

        public Builder setTenure(int tenure) {
            this.tenure = tenure;
            return this;
        }

        public Builder setType(String type) {
            this.type = type;
            return this;
        }

        public LoanApplication build() {
            return new LoanApplication(this);
        }
    }

    public String getApplicantName() {
        return applicantName;
    }
    public String getType(){
        return type;
    }
}
