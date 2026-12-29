export const USER_SESSION_ATTRIBUTE_EMAIL = "authenticatedUser";
export const USER_SESSION_ATTRIBUTE_ROLE = "authenticatedUserRole";
export const USER_SESSION_ATTRIBUTE_ID = "authenticatedUserId";

function registerSuccessfulLogin(email, role, id) {
  sessionStorage.setItem(USER_SESSION_ATTRIBUTE_EMAIL, email);
  sessionStorage.setItem(USER_SESSION_ATTRIBUTE_ROLE, role);
  sessionStorage.setItem(USER_SESSION_ATTRIBUTE_ID, id);
}

function updateLoggedInUser(email, role) {
  sessionStorage.removeItem(USER_SESSION_ATTRIBUTE_EMAIL);
  sessionStorage.removeItem(USER_SESSION_ATTRIBUTE_ROLE);

  sessionStorage.setItem(USER_SESSION_ATTRIBUTE_EMAIL, email);
  sessionStorage.setItem(USER_SESSION_ATTRIBUTE_ROLE, role);
}

function logout() {
  sessionStorage.removeItem(USER_SESSION_ATTRIBUTE_EMAIL);
  sessionStorage.removeItem(USER_SESSION_ATTRIBUTE_ROLE);
}

function isUserLoggedIn() {
  let user = sessionStorage.getItem(USER_SESSION_ATTRIBUTE_EMAIL);
  if (user === null || user === "") return false;
  return true;
}

function hasUserLoggedInAdminRole() {
  let role = sessionStorage.getItem(USER_SESSION_ATTRIBUTE_ROLE);
  if (role === "ROLE_ADMIN") return true;
  return false;
}

function hasUserLoggedInCustomerRole() {
  let role = sessionStorage.getItem(USER_SESSION_ATTRIBUTE_ROLE);
  if (role === "ROLE_CUSTOMER") return true;
  return false;
}

function hasUserLoggedInSellerRole() {
  let role = sessionStorage.getItem(USER_SESSION_ATTRIBUTE_ROLE);
  if (role === "ROLE_BEEKEEPER") return true;
  return false;
}

function getLoggedInUserEmail() {
  let user = sessionStorage.getItem(USER_SESSION_ATTRIBUTE_EMAIL);
  if (user === null) return "";
  return user;
}

function getLoggedInUserId() {
  let user = sessionStorage.getItem(USER_SESSION_ATTRIBUTE_ID);
  if (user === null) return "";
  return user;
}

function getLoggedInUserRole() {
  let role = sessionStorage.getItem(USER_SESSION_ATTRIBUTE_ROLE);
  if (role === null) return "";
  return role;
}

export {
  registerSuccessfulLogin,
  logout,
  isUserLoggedIn,
  getLoggedInUserEmail,
  getLoggedInUserRole,
  hasUserLoggedInSellerRole,
  hasUserLoggedInAdminRole,
  hasUserLoggedInCustomerRole,
  getLoggedInUserId,
  updateLoggedInUser,
};
