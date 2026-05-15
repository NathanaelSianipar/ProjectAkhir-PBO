package ProjectPbo.nim.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "Nama tidak boleh kosong")
    private String name;

    @Email(message = "Email tidak valid")
    @NotBlank(message = "Email tidak boleh kosong")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Password tidak boleh kosong")
    private String password;

    private String gender;
    private String school;
    private String position;
    private String province;
    private String instagram;
    private String whatsapp;
    private String targetInstitution;
    private String selectedPackage;

    public User() {
    }

    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getGender() {
        return gender;
    }

    public String getSchool() {
        return school;
    }

    public String getPosition() {
        return position;
    }

    public String getProvince() {
        return province;
    }

    public String getInstagram() {
        return instagram;
    }

    public String getWhatsapp() {
        return whatsapp;
    }

    public String getTargetInstitution() {
        return targetInstitution;
    }

    public String getSelectedPackage() {
        return selectedPackage;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public void setInstagram(String instagram) {
        this.instagram = instagram;
    }

    public void setWhatsapp(String whatsapp) {
        this.whatsapp = whatsapp;
    }

    public void setTargetInstitution(String targetInstitution) {
        this.targetInstitution = targetInstitution;
    }

    public void setSelectedPackage(String selectedPackage) {
        this.selectedPackage = selectedPackage;
    }
}