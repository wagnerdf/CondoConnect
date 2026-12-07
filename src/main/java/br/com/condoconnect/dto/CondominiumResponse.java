package br.com.condoconnect.dto;

import br.com.condoconnect.model.Condominium;

/**
 * Represents the condominium data returned by the REST API.
 */
public class CondominiumResponse {

    private Long id;
    private String name;
    private String cnpj;
    private String phone;
    private String email;
    private String zipCode;
    private String street;
    private String number;
    private String complement;
    private String neighborhood;
    private String city;
    private String state;

    public CondominiumResponse() {
    }

    /**
     * Converts a Condominium entity into a response DTO.
     */
    public CondominiumResponse(Condominium condominium) {
        this.id = condominium.getId();
        this.name = condominium.getName();
        this.cnpj = condominium.getCnpj();
        this.phone = condominium.getPhone();
        this.email = condominium.getEmail();
        this.zipCode = condominium.getZipCode();
        this.street = condominium.getStreet();
        this.number = condominium.getNumber();
        this.complement = condominium.getComplement();
        this.neighborhood = condominium.getNeighborhood();
        this.city = condominium.getCity();
        this.state = condominium.getState();
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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