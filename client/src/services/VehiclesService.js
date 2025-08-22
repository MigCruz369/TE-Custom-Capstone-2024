import axios from "axios";

const http = axios.create({
    baseURL: "http://localhost:9000"
});

export default {
    getVehicles() {
        return http.get('/vehicle');
    },
    getVehicleById(vehicleId) {
        return http.get(`/vehicle/${vehicleId}`);
    },
    createVehicle(vehicleData) {
        return http.post('/vehicle', vehicleData);
    },
    updateVehicle(vehicleId, vehicleData) {
        return http.put(`/vehicle/${vehicleId}`, vehicleData);
    },
    deleteVehicle(vehicleId) {
        return http.delete(`/vehicle/${vehicleId}`);
    }
}