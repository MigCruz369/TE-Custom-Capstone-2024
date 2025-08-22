import axios from "axios";

const http = axios.create({
    baseURL: "http://localhost:9000"
});

export default {
    getServices() {
        return http.get('/service');
    },
    getSpecificServiceData(serviceId) {
        return http.get(`/service/${serviceId}`);
    },
}