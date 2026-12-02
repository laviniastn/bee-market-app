import React from "react";
import UserNavbar from "./../../Navbar/UserNavbar/UserNavbar.js";
import BeeSidebar from "./../../Sidebar/BeeSidebar.js";
import { useState, useEffect } from "react";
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
  const [userLogged] = useState(isUserLoggedIn());
  const navigate = useNavigate();

  const toggleSidebar = () => {
    setIsSidebarOpen(!isSidebarOpen);
  };

  const closeSidebar = () => {
    setIsSidebarOpen(false);
  };

  const handleLogout = () => {
    if (userLogged === true) logout();
    navigate("/login");
    window.location.reload();
  };

  useEffect(() => {
    if (hasUserLoggedInCustomerRole) setEntries(customerSidebar);
    else setEntries([]);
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
          toPath={"/customer"}
        />
      </main>
    </>
  );
};

export default Customer;
