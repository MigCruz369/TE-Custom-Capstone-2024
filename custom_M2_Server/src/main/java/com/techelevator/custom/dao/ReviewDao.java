package com.techelevator.custom.dao;

import com.techelevator.custom.model.Review;

import java.util.List;

public interface ReviewDao {
    Review getReviewById(int reviewId);
    List<Review>getReviews();
    Review createReview(Review review);
    Review updateReview(Review review, int reviewId);
    boolean deleteReview(int reviewId);
}
