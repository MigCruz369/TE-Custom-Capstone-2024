import axios from "axios";

const http = axios.create({
    baseURL: "http://localhost:9000"
});

export default {
    getUsers() {
        return http.get('/users');
    },
    getUserById(userId) {
        return http.get(`/users/${userId}`);
    },
    updateUser(userId, userData) {
        return http.put(`/users/${userId}`, userData);
    },
    deleteUser(userId) {
        return http.delete(`/users/${userId}`);
    },
}