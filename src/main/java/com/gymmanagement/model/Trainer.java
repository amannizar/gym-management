package com.gymmanagement.model;

public class Trainer {
    private Integer id;
    private String name;
    private String specialty;
    private String bio;
    private String phone;
    private String email;
    private String photoUrl;
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String s) { this.specialty = s; }
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    public String getPhone() { return phone; }
    public void setPhone(String p) { this.phone = p; }
    public String getEmail() { return email; }
    public void setEmail(String e) { this.email = e; }
    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String p) { this.photoUrl = p; }
}
