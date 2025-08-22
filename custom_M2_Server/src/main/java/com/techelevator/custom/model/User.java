package com.techelevator.custom.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;

import java.security.Principal;
import java.util.Objects;

/**
 * Model class representing an application user.
 *
 * Contains information about the user - their id, username, address information,
 * password (hashed) and authorities (user roles).
 */
public class User {

   @NotNull
   @Min(value = 1, message = "User's ID should be greater than 0!")
   private int id;
   @NotBlank(message = "Username can not be blank!")
   private String username;
   @JsonIgnore
   private String hashedPassword;
   @NotBlank
   private String role;


   @NotBlank(message = "Name can not be blank!")
   private String fullName;
   @Pattern(regexp = "^\\+?[0-9. ()-]{7,25}$", message = "Invalid phone number")
   @NotBlank(message = "Phone number is required")
   private String phoneNumber;
   @Email(message = "Invalid email format")
   @NotBlank(message = "Email is required")
   private String email;
   @NotBlank(message = "Address can not be blank!")
   private String streetAddress;
   @NotBlank(message = "City can not be blank!")
   private String city;
   @NotBlank(message = "State can not be blank!")
   private String state;
   @NotBlank(message = "Zip code can not be blank!")
   private String zipCode;

   public User() { }

   public User(int id, String username, String hashedPassword, String role, String fullName, String phoneNumber, String email, String streetAddress, String city, String state, String zipCode) {
      this.id = id;
      this.username = username;
      this.hashedPassword = hashedPassword;
      this.role = role;
      this.fullName = fullName;
      this.phoneNumber = phoneNumber;
      this.email = email;
      this.streetAddress = streetAddress;
      this.city = city;
      this.state = state;
      this.zipCode = zipCode;
   }

   public String getFullName() {
      return fullName;
   }

   public void setFullName(String fullName) {
      this.fullName = fullName;
   }

   public String getPhoneNumber() {
      return phoneNumber;
   }

   public void setPhoneNumber(String phoneNumber) {
      this.phoneNumber = phoneNumber;
   }

   public String getEmail() {
      return email;
   }

   public void setEmail(String email) {
      this.email = email;
   }

   public String getStreetAddress() {
      return streetAddress;
   }

   public void setStreetAddress(String streetAddress) {
      this.streetAddress = streetAddress;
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

   public String getZipCode() {
      return zipCode;
   }

   public void setZipCode(String zipCode) {
      this.zipCode = zipCode;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;
      User user = (User) o;
      return id == user.id && Objects.equals(username, user.username) && Objects.equals(hashedPassword, user.hashedPassword) && Objects.equals(role, user.role) && Objects.equals(fullName, user.fullName) && Objects.equals(phoneNumber, user.phoneNumber) && Objects.equals(email, user.email) && Objects.equals(streetAddress, user.streetAddress) && Objects.equals(city, user.city) && Objects.equals(state, user.state) && Objects.equals(zipCode, user.zipCode);
   }

   @Override
   public int hashCode() {
      return Objects.hash(id, username, hashedPassword, role, fullName, phoneNumber, email, streetAddress, city, state, zipCode);
   }

   @Override
   public String toString() {
      return "User{" +
              "id=" + id +
              ", username='" + username + '\'' +
              ", hashedPassword='" + hashedPassword + '\'' +
              ", role='" + role + '\'' +
              ", fullName='" + fullName + '\'' +
              ", phoneNumber='" + phoneNumber + '\'' +
              ", email='" + email + '\'' +
              ", streetAddress='" + streetAddress + '\'' +
              ", city='" + city + '\'' +
              ", state='" + state + '\'' +
              ", zipCode='" + zipCode + '\'' +
              '}';
   }

   public User(String username, String hashedPassword, String role, String fullName, String phoneNumber, String email, String streetAddress, String city, String state, String zipCode) {
      this(0, username, hashedPassword, role, fullName, phoneNumber, email, streetAddress, city, state, zipCode);
   }

   public int getId() {
      return id;
   }

   public void setId(int id) {
      this.id = id;
   }

   public String getUsername() {
      return username;
   }

   public void setUsername(String username) {
      this.username = username;
   }

   public String getHashedPassword() {
      return hashedPassword;
   }

   public void setHashedPassword(String hashedPassword) {
      this.hashedPassword = hashedPassword;
   }

   public String getRole() {
      return role;
   }

   public void setRole(String role) {
      this.role = role != null && !role.startsWith("ROLE_")
              ? "ROLE_" + role.toUpperCase()
              : role;
   }

}
