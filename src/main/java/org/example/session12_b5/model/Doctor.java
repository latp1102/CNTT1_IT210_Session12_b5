package org.example.session12_b5.model;

import lombok.Data;

import java.time.LocalDate;

@Data
public class Doctor {
    private String id;
    private String name;
    private String speciality;
    private int experience;
    private String phone;
    private String address;
    private LocalDate joinedDate;
    private String avatar;

    public Doctor() {
    }

    public Doctor(String id,String name, String speciality, int experience, String phone, String address, LocalDate joinedDate, String avatar) {
        this.id = id;
        this.name = name;
        this.speciality = speciality;
        this.experience = experience;
        this.avatar = avatar;
        this.address = address;
        this.joinedDate = joinedDate;
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDate getJoinedDate() {
        return joinedDate;
    }

    public void setJoinedDate(LocalDate joinedDate) {
        this.joinedDate = joinedDate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getSpeciality() {
        return speciality;
    }

    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }
}
