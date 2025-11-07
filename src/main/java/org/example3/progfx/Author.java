package org.example3.progfx;

public class Author {
    private int authorId;
    private String firstName;
    private String lastName;
    private String country;
    private String bio;
    
    public Author() {}
    
    public Author(int authorId, String firstName, String lastName, String country, String bio) {
        this.authorId = authorId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.country = country;
        this.bio = bio;
    }
    
    // Getters and Setters
    public int getAuthorId() { return authorId; }
    public void setAuthorId(int authorId) { this.authorId = authorId; }
    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    
    public String getFullName() {
        return firstName + " " + lastName;
    }
}