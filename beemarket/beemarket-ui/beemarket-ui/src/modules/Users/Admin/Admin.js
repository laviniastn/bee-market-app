import React from "react";
import "./Admin.css";
import UserNavbar from "./../../Navbar/UserNavbar/UserNavbar.js";
import BeeSidebar from "./../../Sidebar/BeeSidebar.js";
import UsersTable from "./UsersTable/UsersTable.js";
import ProductsTable from "./ProductsTable/ProductsTable.js";
import Profile from "../../Users/Profile/Profile.js";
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
  const [side, setSide] = useState("profile");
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
    if (hasUserLoggedInAdminRole()) {
      setEntries(adminSidebar);
    } else {
      setEntries([]);
    }
  }, []);

  return (
    <>
      <UserNavbar onMenuClick={toggleSidebar} />
      <BeeSidebar
        entries={entries}
        isOpen={isSidebarOpen}
        onClose={closeSidebar}
        handleLogout={handleLogout}
        setSide={setSide}
        toPath={"/admin"}
      />
      {side === "profile" && <Profile />}
      {side === "users" && (
        <div className="table-container">
          <UsersTable />
        </div>
      )}
      {side === "products" && (
        <div className="table-container">
          <ProductsTable />
        </div>
      )}
    </>
  );
};

export default Admin;
