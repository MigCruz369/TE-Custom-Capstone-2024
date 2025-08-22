import axios from "axios";

const http = axios.create({
    baseURL: "http://localhost:9000"
});

export default {
    getReviews() {
        return http.get('/review');
    },
    getReviewById(reviewId) {
        return http.get(`/review/${reviewId}`);
    },
    createReview(reviewData) {
        return http.post('/review', reviewData);
    },
    updateReview(reviewId, reviewData) {
        return http.put(`/review/${reviewId}`, reviewData);
    },
    deleteReview(reviewId) {
        return http.delete(`/review/${reviewId}`);
    },
}