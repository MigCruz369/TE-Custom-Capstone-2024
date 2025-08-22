package com.techelevator.custom.controller;

import com.techelevator.custom.dao.JdbcReviewDao;
import com.techelevator.custom.dao.ReviewDao;
import com.techelevator.custom.model.Review;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping(path = "/review")
public class ReviewController {
    private final ReviewDao reviewDao;
    public ReviewController(JdbcReviewDao reviewDao){
        this.reviewDao = reviewDao;
    }

    @PreAuthorize("permitAll()")
    @GetMapping(path = "/{id}")
    public Review getReviewById (@PathVariable int id) {
        try {
            return reviewDao.getReviewById(id);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Trouble Retrieving Data! " + e.getMessage());
        }
    }
    @PreAuthorize("permitAll()")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    public List<Review> getAllReviews() {
        return reviewDao.getReviews();
    }
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @ResponseStatus(HttpStatus.OK)
    @PostMapping
    public Review createService (@Valid @RequestBody Review review){
        try {
            return reviewDao.createReview(review);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unsuccessful Update! " + e.getMessage());
        }
    }
    @PreAuthorize("permitAll()")
    @ResponseStatus(HttpStatus.OK)
    @PutMapping(path = "/{id}")
    public Review updateReview (@PathVariable int id, @Valid @RequestBody Review review){
        try {
            return reviewDao.updateReview(review,id);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Update Unsuccessful! " + e.getMessage());
        }
    }
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping(path = "/{id}")
    public Boolean deleteReview (@PathVariable int id) {
        try {
            return reviewDao.deleteReview(id);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.GONE, "Delete Unsuccessful! " + e.getMessage());
        }
    }
}
