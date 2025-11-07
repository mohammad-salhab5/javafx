package org.example3.progfx;

public class Borrower {
    private int borrowerId;
    private String firstName;
    private String lastName;
    private int typeId;
    private String contactInfo;
    
    public Borrower() {}
    
    public Borrower(int borrowerId, String firstName, String lastName, int typeId, String contactInfo) {
        this.borrowerId = borrowerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.typeId = typeId;
        this.contactInfo = contactInfo;
    }
    
    // Getters and Setters
    public int getBorrowerId() { return borrowerId; }
    public void setBorrowerId(int borrowerId) { this.borrowerId = borrowerId; }
    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public int getTypeId() { return typeId; }
    public void setTypeId(int typeId) { this.typeId = typeId; }
    
    public String getContactInfo() { return contactInfo; }
    public void setContactInfo(String contactInfo) { this.contactInfo = contactInfo; }
    
    public String getFullName() {
        return firstName + " " + lastName;
    }
}