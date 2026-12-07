package br.com.condoconnect.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Represents the data received when creating or updating a condominium.
 */
public class CondominiumRequest {

    @NotBlank(message = "Condominium name is required.")
    @Size(max = 150, message = "Name must contain at most 150 characters.")
    private String name;

    @Pattern(
        regexp = "^$|\\d{2}\\.\\d{3}\\.\\d{3}/\\d{4}-\\d{2}",
        message = "Invalid CNPJ format. Expected: 00.000.000/0000-00."
    )
    private String cnpj;

    @Size(max = 20)
    private String phone;

    @Email(message = "Invalid email format.")
    @Size(max = 150)
    private String email;

    @Pattern(
        regexp = "^$|\\d{5}-?\\d{3}",
        message = "Invalid ZIP code format."
    )
    private String zipCode;

    @Size(max = 150)
    private String street;

    @Size(max = 20)
    private String number;

    @Size(max = 100)
    private String complement;

    @Size(max = 100)
    private String neighborhood;

    @Size(max = 100)
    private String city;

    @Pattern(
        regexp = "^$|[A-Za-z]{2}",
        message = "State must contain exactly two letters."
    )
    private String state;

    // Getters and Setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getComplement() {
        return complement;
    }

    public void setComplement(String complement) {
        this.complement = complement;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public void setNeighborhood(String neighborhood) {
        this.neighborhood = neighborhood;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }
}