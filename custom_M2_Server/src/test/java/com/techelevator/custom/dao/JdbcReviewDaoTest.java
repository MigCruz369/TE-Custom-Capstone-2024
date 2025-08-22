package com.techelevator.custom.dao;

import static org.junit.jupiter.api.Assertions.*;

import com.techelevator.custom.exception.DaoException;
import com.techelevator.custom.model.Review;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import java.util.List;

public class JdbcReviewDaoTest extends BaseDaoTest {

    private JdbcReviewDao sut;
    private JdbcTemplate jdbcTemplate;

    @BeforeEach
    public void setUp() {
        sut = new JdbcReviewDao(dataSource);
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    private int insertTestReview(String username, String serviceType, String description) {
        String sql = "INSERT INTO review (username, service_type, description) VALUES (?, ?, ?) RETURNING review_id;";
        return jdbcTemplate.queryForObject(sql, Integer.class, username, serviceType, description);
    }


@Test
public void getReviewById_returns_review_for_valid_id() {
    int id = insertTestReview("alex.brown", "Exterior Reset", "Great clean!");

    Review review = sut.getReviewById(id);

    assertNotNull(review);
    assertEquals(id, review.getReviewId());
    assertEquals("alex.brown", review.getUsername());
    assertEquals("Exterior Reset", review.getServiceType());
    assertEquals("Great clean!", review.getDescription());
}

@Test
public void getReviewById_returns_null_for_invalid_id() {
    Review review = sut.getReviewById(-999);
    assertNull(review);
}

@Test
public void getReviews_returns_all_inserted_reviews() {
    insertTestReview("john.smith", "Interior Refresh", "Smells clean");
    insertTestReview("sarah.jones", "Paint Correction", "Very glossy");

    List<Review> reviews = sut.getReviews();

    assertTrue(reviews.size() >= 2);
    assertTrue(reviews.stream().anyMatch(r -> r.getUsername().equals("john.smith")));
    assertTrue(reviews.stream().anyMatch(r -> r.getServiceType().equals("Paint Correction")));
}

@Test
public void createReview_saves_and_returns_review() {
    Review review = new Review();
    review.setUsername("olivia.nguyen");
    review.setServiceType("Complete Detail");
    review.setDescription("Flawless work!");

    Review created = sut.createReview(review);

    assertNotNull(created);
    assertTrue(created.getReviewId() > 0);
    assertEquals("olivia.nguyen", created.getUsername());
    assertEquals("Complete Detail", created.getServiceType());
    assertEquals("Flawless work!", created.getDescription());
}

@Test
public void updateReview_changes_existing_review() {
    int id = insertTestReview("brian.lee", "Interior Refresh", "Old text");

    Review update = new Review();
    update.setUsername("brian.lee");
    update.setServiceType("Interior Refresh");
    update.setDescription("Updated review!");

    Review result = sut.updateReview(update, id);

    assertNotNull(result);
    assertEquals("Updated review!", result.getDescription());
}

@Test
public void updateReview_throws_if_review_does_not_exist() {
    Review update = new Review();
    update.setUsername("alex.morgan");
    update.setServiceType("Complete Detail");
    update.setDescription("Update test");

    assertThrows(DaoException.class, () -> sut.updateReview(update, -999));
}

@Test
public void deleteReview_returns_true_when_successful() {
    int id = insertTestReview("david.clark", "Exterior Reset", "Before delete");

    boolean deleted = sut.deleteReview(id);

    assertTrue(deleted);
    assertNull(sut.getReviewById(id));
}

@Test
public void deleteReview_returns_false_when_id_does_not_exist() {
    boolean result = sut.deleteReview(-9999);
    assertFalse(result);
}

@Test
public void createReview_throws_when_user_does_not_exist() {
    Review badReview = new Review();
    badReview.setUsername("fake.user");
    badReview.setServiceType("Exterior Reset");
    badReview.setDescription("Invalid");

    assertThrows(DaoException.class, () -> sut.createReview(badReview));
}

}
