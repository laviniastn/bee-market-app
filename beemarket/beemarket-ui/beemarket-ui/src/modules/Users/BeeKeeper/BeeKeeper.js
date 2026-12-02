import React from "react";
import "./BeeKeeper.css";

import UserNavbar from "./../../Navbar/UserNavbar/UserNavbar.js";
import BeeSidebar from "./../../Sidebar/BeeSidebar.js";
import Profile from "../../Users/Profile/Profile.js";
import BeekeeperProducts from "./BeeKeeperProducts.js";

import { useState, useEffect } from "react";
import { sellerSidebar } from "../../../utils/IConstants.js";
import { useNavigate } from "react-router-dom";
import {
  logout,
  isUserLoggedIn,
  hasUserLoggedInSellerRole,
} from "../../../services/AuthService";

const BeeKeeper = () => {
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
    if (hasUserLoggedInSellerRole) setEntries(sellerSidebar);
    else setEntries([]);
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
        toPath={"/beekeeper"}
      />

      {side === "profile" && <Profile />}
      {side === "products" && (
        <div className="beek-products">
          <BeekeeperProducts />
        </div>
      )}
    </>
  );
};

export default BeeKeeper;
