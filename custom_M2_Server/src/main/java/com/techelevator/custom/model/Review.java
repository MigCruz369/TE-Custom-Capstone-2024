package com.techelevator.custom.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Objects;

public class Review {
    @NotNull
    int reviewId;
    @NotNull(message = "Username can not be empty!") @NotEmpty(message = "Username can not be empty!") @NotBlank(message = "Username can not be empty!")
    String username;
    @NotNull(message = "Service type can not be empty!") @NotEmpty(message = "Service type can not be empty!") @NotBlank(message = "Service type can not be empty!")
    String serviceType;
    @NotNull(message = "Description can not be empty!") @NotEmpty(message = "Description can not be empty!") @NotBlank(message = "Description can not be empty!")
    @Min(value = 20, message = "Description must be at least 20 characters long.")
    String description;

    public Review(){

    }

    public Review(int reviewId, String username, String serviceType, String description) {
        this.reviewId = reviewId;
        this.username = username;
        this.serviceType = serviceType;
        this.description = description;
    }

    @Override
    public String toString() {
        return "Review{" +
                "username='" + username + '\'' +
                ", serviceType='" + serviceType + '\'' +
                ", description='" + description + '\'' +
                ", reviewId='" + reviewId + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Review review = (Review) o;
        return Objects.equals(username, review.username) && Objects.equals(serviceType, review.serviceType) && Objects.equals(description, review.description) && Objects.equals(reviewId, review.reviewId);
    }

    public int getReviewId() {
        return reviewId;
    }

    public void setReviewId(int reviewId) {
        this.reviewId = reviewId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(username, serviceType, description, reviewId);
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
