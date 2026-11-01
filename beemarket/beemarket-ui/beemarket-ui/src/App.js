import "./App.css";
import { BrowserRouter, Routes, Route } from "react-router-dom";
import Navbar from "./modules/Navbar/Navbar";
import Footer from "./modules/Footer/Footer";
import Home from "./modules/Home/Home";
import Customer from "./modules/Users/Customer/Customer.js";
import Admin from "./modules/Users/Admin/Admin.js";
import BeeKeeper from "./modules/Users/BeeKeeper/BeeKeeper.js";
import Login from "./modules/Login/Login";
import {
  isUserLoggedIn,
  getLoggedInUserEmail,
  getLoggedInUserRole,
  hasUserLoggedInCustomerRole,
  hasUserLoggedInAdminRole,
  hasUserLoggedInSellerRole,
} from "./services/AuthService";

import { useState, useEffect } from "react";

function App() {
  const [userLogged] = useState(isUserLoggedIn());

  return (
    <BrowserRouter>
      <Navbar />
      <Routes>
        {isUserLoggedIn() === false && <Route path="/" element={<Home />} />}

        {isUserLoggedIn() === false && (
          <Route path="/login" element={<Login />} />
        )}

        {isUserLoggedIn() === true &&
          hasUserLoggedInCustomerRole() === true && (
            <Route path="/customer" element={<Customer />} />
          )}

        {isUserLoggedIn() === true && hasUserLoggedInAdminRole() === true && (
          <Route path="/admin" element={<Admin />} />
        )}

        {isUserLoggedIn() === true && hasUserLoggedInSellerRole() === true && (
          <Route path="/beekeeper" element={<BeeKeeper />} />
        )}
      </Routes>
      <Footer />
    </BrowserRouter>
  );
}

export default App;
