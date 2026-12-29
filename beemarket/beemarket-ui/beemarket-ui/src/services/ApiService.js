import axios from "axios";

const BASE_URL = `http://localhost:8085`;
const PRODUCTS_BASE_URL = `http://localhost:8086`;

function login(user) {
  return axios.post(`${BASE_URL}/userservice/auth/login`, user);
}

function createUser(user) {
  return axios.post(`${BASE_URL}/userservice/users/create`, user);
}

function updateUser(user) {
  return axios.put(`${BASE_URL}/userservice/users/update`, user);
}

function findUserByEmail(email) {
  return axios.get(`${BASE_URL}/userservice/users/find?email=` + email);
}

function getAllUsers() {
  return axios.get(`${BASE_URL}/userservice/users/all`);
}

function deleteUserById(id) {
  return axios.delete(`${BASE_URL}/userservice/users/delete?id=` + id);
}

function getAllProducts() {
  return axios.get(`${PRODUCTS_BASE_URL}/productservice/products/all`);
}

function deleteProductById(id) {
  return axios.delete(
    `${PRODUCTS_BASE_URL}/productservice/products/delete?id=` + id,
  );
}

function createProduct(product) {
  return axios.post(
    `${PRODUCTS_BASE_URL}/productservice/products/create`,
    product,
  );
}

function updateProduct(product) {
  return axios.put(
    `${PRODUCTS_BASE_URL}/productservice/products/update`,
    product,
  );
}

function uploadProfilePhoto(userId, formData) {
  return axios.put(`${BASE_URL}/userservice/users/${userId}/photo`, formData);
}

function getProfilePhoto(userId) {
  return axios.get(`${BASE_URL}/userservice/users/${userId}/photo`, {
    responseType: "blob",
  });
}

export {
  login,
  createUser,
  updateUser,
  findUserByEmail,
  getAllUsers,
  deleteUserById,
  getAllProducts,
  deleteProductById,
  createProduct,
  updateProduct,
  getProfilePhoto,
  uploadProfilePhoto,
};
