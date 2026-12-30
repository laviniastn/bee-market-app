import React, { useState, useEffect } from "react";

import UserNavbar from "./../../Navbar/UserNavbar/UserNavbar.js";
import BeeSidebar from "./../../Sidebar/BeeSidebar.js";
import Profile from "../../Users/Profile/Profile.js";
import ProductsList from "./ProductsList.js";

import { customerSidebar } from "../../../utils/IConstants.js";
import { useNavigate } from "react-router-dom";

import {
  logout,
  isUserLoggedIn,
  hasUserLoggedInCustomerRole,
} from "../../../services/AuthService";

const Customer = () => {
  const [entries, setEntries] = useState([]);
  const [isSidebarOpen, setIsSidebarOpen] = useState(false);
  const [side, setSide] = useState("profile");

  const [userLogged] = useState(isUserLoggedIn());
  const navigate = useNavigate();

  const toggleSidebar = () => {
    setIsSidebarOpen((prev) => !prev);
  };

  const closeSidebar = () => {
    setIsSidebarOpen(false);
  };

  const handleLogout = () => {
    if (userLogged) logout();

    navigate("/login");
    window.location.reload();
  };

  useEffect(() => {
    if (hasUserLoggedInCustomerRole()) {
      setEntries(customerSidebar);
    } else {
      setEntries([]);
    }
  }, []);

  return (
    <>
      <UserNavbar onMenuClick={toggleSidebar} />

      <main>
        <BeeSidebar
          entries={entries}
          isOpen={isSidebarOpen}
          onClose={closeSidebar}
          handleLogout={handleLogout}
          setSide={setSide}
          toPath="/customer"
        />

        {side === "profile" && <Profile />}

        {side === "products" && (
          <ProductsList
            onAddToCart={(product) => alert("Add to cart:", product)}
            onViewProduct={(product) => alert("View product:", product)}
          />
        )}
      </main>
    </>
  );
};

export default Customer;
