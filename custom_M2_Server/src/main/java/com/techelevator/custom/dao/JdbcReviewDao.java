package com.techelevator.custom.dao;

import com.techelevator.custom.exception.DaoException;
import com.techelevator.custom.model.Review;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;
@Component
public class JdbcReviewDao implements ReviewDao {

    private final JdbcTemplate jdbcTemplate;

    public JdbcReviewDao(DataSource dataSource){
        jdbcTemplate = new JdbcTemplate(dataSource);
    }
    @Override
    public Review getReviewById(int reviewId){
        try {
            String sql = "SELECT * from review WHERE review_id=?;";
            SqlRowSet rs = jdbcTemplate.queryForRowSet(sql,reviewId);
            if (rs.next()) {
                Review review = mapRowToReview(rs);
                return review;
            }
            return null;
        }catch (DataAccessException | NullPointerException e) {
            throw new DaoException(e.getMessage());
        }
    }
    @Override
    public List<Review> getReviews() {
        try{
            List<Review> allReviews = new ArrayList<>();
            String sql = "SELECT * from review;";
            SqlRowSet rs = jdbcTemplate.queryForRowSet(sql);
            while (rs.next()){
                Review review = mapRowToReview(rs);
                allReviews.add(review);
            }
            return allReviews;
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public Review createReview(Review review) {
        try {
            String sql = "INSERT INTO review (username,service_type,description) VALUES (?,?,?) RETURNING review_id;";
            int reviewId = jdbcTemplate.queryForObject(sql,int.class,review.getUsername(),review.getServiceType(),review.getDescription());
            return getReviewById(reviewId);
        } catch (DataAccessException | NullPointerException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public Review updateReview(Review review, int reviewId){
        try {
            String sql = "UPDATE review SET username=?,service_type=?,description=? WHERE review_id=?;";
            int rowsAffected = jdbcTemplate.update(sql,review.getUsername(),review.getServiceType(),review.getDescription(),reviewId);
            if (rowsAffected == 0) {
                throw new DaoException("No changes were made!");
            }
            return getReviewById(reviewId);
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public boolean deleteReview(int id) {
            try {
                String sqlDelete = "DELETE FROM review WHERE review_id = ?;";
                int rowsAffected = jdbcTemplate.update(sqlDelete, id);
                if (rowsAffected == 1) {
                    return true;
                }
                return false;
            } catch (DataAccessException e) {
                throw new DaoException(e.getMessage());
            }
    }

    private Review mapRowToReview(SqlRowSet rs) {
        Review review = new Review();
        review.setReviewId(rs.getInt("review_id"));
        review.setUsername(rs.getString("username"));
        review.setDescription(rs.getString("description"));
        review.setServiceType(rs.getString("service_type"));
        return review;
    }
}
