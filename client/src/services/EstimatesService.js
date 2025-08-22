import axios from "axios";

const http = axios.create({
    baseURL: "http://localhost:9000"
});

export default {
    getEstimates() {
        return http.get('/estimate');
    },
    getEstimateById(estimateId) {
        return http.get(`/estimate/${estimateId}`);
    },
    createEstimate(estimateData) {
        return http.post('/estimate', estimateData);
    },
    updateEstimate(estimateId, estimateData) {
        return http.put(`/estimate/${estimateId}`, estimateData);
    },
    deleteEstimate(estimateId) {
        return http.delete(`/estimate/${estimateId}`);
    }
}