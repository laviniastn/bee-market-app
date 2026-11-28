import React from "react";
import AdminNavbar from "./../../Navbar/AdminNavbar/AdminNavbar.js";
import BeeSidebar from "./../../Sidebar/BeeSidebar.js";
import { useState, useEffect } from "react";
import { adminSidebar } from "../../../utils/IConstants.js";
import { useNavigate } from "react-router-dom";
import {
  logout,
  isUserLoggedIn,
  hasUserLoggedInAdminRole,
} from "../../../services/AuthService";

const Admin = () => {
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
    if (hasUserLoggedInAdminRole) setEntries(adminSidebar);
    else setEntries([]);
  }, []);

  return (
    <>
      <AdminNavbar onMenuClick={toggleSidebar} />
      <main>
        <BeeSidebar
          entries={entries}
          isOpen={isSidebarOpen}
          onClose={closeSidebar}
          handleLogout={handleLogout}
        />
      </main>
    </>
  );
};

export default Admin;
