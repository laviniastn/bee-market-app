import axios from "axios";

const BASE_URL = `http://localhost:8085`;

function login(user) {
  return axios.post(`${BASE_URL}/userservice/auth/login`, user);
}

function createUser(user) {
  return axios.post(`${BASE_URL}/userservice/users/create`, user);
}

function findUserByEmail(email) {
  return axios.get(`${BASE_URL}/userservice/users/email=` + email);
}

function getAllUsers() {
  return axios.get(`${BASE_URL}/userservice/users/all`);
}

function deleteUserById(id) {
  return axios.delete(`${BASE_URL}/userservice/users/delete?id=` + id);
}

export { login, createUser, findUserByEmail, getAllUsers, deleteUserById };
