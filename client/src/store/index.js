import { createStore as _createStore } from 'vuex';
import axios from 'axios';

import ServicesService from '../services/ServicesService';
import UsersService from '../services/UsersService';
import EstimatesService from '../services/EstimatesService';
import VehiclesService from '../services/VehiclesService';
import ReviewsService from '../services/ReviewsService';

export function createStore(currentToken, currentUser) {
  let store = _createStore({
    state: {
      token: currentToken || '',
      user: currentUser || {},
      userId: currentUser ? currentUser.id : null,
      servicesArr: [],
      vehiclesArr: [],
      estimatesArr: [],
      reviewsArr: [],
      isLoading: false,
    },
    mutations: {
      SET_AUTH_TOKEN(state, token) {
        state.token = token;
        localStorage.setItem('token', token);
        axios.defaults.headers.common['Authorization'] = `Bearer ${token}`
      },
      SET_USER(state, user) {
        state.user = user;
        localStorage.setItem('user', JSON.stringify(user));
      },
      LOGOUT(state) {
        localStorage.removeItem('token');
        localStorage.removeItem('user');
        state.token = '';
        state.user = {};
        axios.defaults.headers.common = {};
      },

      SET_SERVICES(state, servicesArr) {
        state.servicesArr = servicesArr;
      },
      SET_VEHICLES_DATA(state, vehiclesArr) {
        state.vehiclesArr = vehiclesArr;
      },
      SET_REVIEWS_DATA(state, reviewsArr) {
        state.reviewsArr = reviewsArr;
      },
      SET_ESTIMATES_DATA(state, estimatesArr) {
        state.estimatesArr = estimatesArr;
      },
      SET_LOADING_STATUS(state, status) {
        state.isLoading = status;
      },

    },
    actions: {
      populateServices(context) {
        context.commit('SET_LOADING_STATUS', true);
        ServicesService.getServices().then(response => {
          context.commit('SET_SERVICES', response.data);
        }).catch(error => {
          console.error('Error fetching services:', error);
        }).finally(() => {
          context.commit('SET_LOADING_STATUS', false);
        });
      },
      populateUser(context) {
        context.commit('SET_LOADING_STATUS', true);
        UsersService.getUserById().then(response => {
          context.commit('SET_USER', response.data);
        }).catch(error => {
          console.error('Error fetching data:', error);
        }).finally(() => {
          context.commit('SET_LOADING_STATUS', false);
        });
      },
      populateReviews(context) {
        context.commit('SET_LOADING_STATUS', true);
        ReviewsService.getReviews().then(response => {
          context.commit('SET_REVIEWS_DATA', response.data);
        }).catch(error => {
          console.error('Error fetching data:', error);
        }).finally(() => {
          context.commit('SET_LOADING_STATUS', false);
        });
      },
      populateVehicles(context) {
        context.commit('SET_LOADING_STATUS', true);
        VehiclesService.getVehicles().then(response => {
          context.commit('SET_VEHICLES_DATA', response.data);
        }).catch(error => {
          console.error('Error fetching data:', error);
        }).finally(() => {
          context.commit('SET_LOADING_STATUS', false);
        });
      },
      populateEstimates(context) {
        context.commit('SET_LOADING_STATUS', true);
        EstimatesService.getEstimates().then(response => {
          context.commit('SET_ESTIMATES_DATA', response.data);
        }).catch(error => {
          console.error('Error fetching estimates:', error);
        }).finally(() => {
          context.commit('SET_LOADING_STATUS', false);
        });
      },
    
    },
    getters: {
    isAuthenticated(state) {
      return !!state.token;
    },
    getToken(state) {
      return state.token;
    },
    isLoading(state) {
      return state.isLoading;
    },
    getUserVehicles(state) {
      return state.vehiclesArr.filter(vehicle => vehicle.userId === state.userId);
    },
    getUserVehiclesById(state) {
      return (id) => state.vehiclesArr.find(vehicle => vehicle.id === id && vehicle.userId === state.userId);
    },
    getVehicleTypes(state) {
      return state.vehiclesArr.map(vehicle => vehicle.vehicleType);
    },
    getUserEstimates(state) {
      return state.estimatesArr.filter(estimate => estimate.userId === state.userId);
    },
    getUserReviews(state) {
      return state.reviewsArr.filter(review => review.userId === state.userId);
    },
    getReviews(state) {
      return state.reviewsArr;
    },
    getReviewUsername(state) {
      return state.reviewsArr.map(review => review.username);
    },
    getReviewsByService(state) {
      return (serviceType) => state.reviewsArr.filter(review => review.serviceType === serviceType);
    },
    getReviewDescriptions(state) {
      return state.reviewsArr.map(review => review.reviewDescription);
    },
    getServices(state) {
      return state.servicesArr;
    },
    getServiceNames(state) {
      return state.servicesArr.map(service => service.serviceType);
    },
    getServiceDescriptions(state) {
      return state.servicesArr.map(service => service.serviceDescription);
    },
    getServicePriceStatements(state) {
      return state.servicesArr.map(service => service.servicePriceStatement);
    },
    getServiceComponents(state) {
      return state.servicesArr.map(service => service.serviceComponents);
    },
    getServiceRates(state) {
      return state.servicesArr.map(service => service.serviceRateHourly);
    },
  },
})
return store;
}