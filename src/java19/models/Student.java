package java19.models;

import java19.enums.Gender;
import java19.enums.Languages;

import java.time.LocalDate;

public class Student {

    private Long id;
    private String firsName;
    private String lastName;
    private LocalDate date;
    private Gender gender;  // todo   Enumdy ушинтип алып келебиз  !!
    private Languages languages;
    private int phoneNumber;

    public Student() {
    }

    public Student(Long id, String firsName, String lastName, LocalDate date, Gender gender, Languages languages, int phoneNumber) {
        this.id = id;
        this.firsName = firsName;
        this.lastName = lastName;
        this.date = date;
        this.gender = gender;
        this.languages = languages;
        this.phoneNumber = phoneNumber;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirsName() {
        return firsName;
    }

    public void setFirsName(String firsName) {
        this.firsName = firsName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public Languages getLanguages() {
        return languages;
    }

    public void setLanguages(Languages languages) {
        this.languages = languages;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", firsName='" + firsName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", date=" + date +
                ", gender=" + gender +
                ", languages=" + languages +
                '}';
    }
}
