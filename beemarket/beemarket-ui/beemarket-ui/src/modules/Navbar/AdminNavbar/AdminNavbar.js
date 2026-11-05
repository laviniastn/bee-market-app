import React from "react";
import "./AdminNavbar.css";
import logo from "../../../../src/asserts/logo.png";
import { logout } from "../../../services/AuthService";
import { useNavigate } from "react-router-dom";
import { isUserLoggedIn } from "../../../services/AuthService";

import { useState } from "react";

function AdminNavbar() {
  const [userLogged] = useState(isUserLoggedIn());
  const navigate = useNavigate();

  const handleLogout = () => {
    if (userLogged === true) logout();
    navigate("/login");
    window.location.reload();
  };

  return (
    <div className="anavbar">
      <div className="alogo">
        <a href="/">
          <img src={logo} alt="" width="40" height="25" />
        </a>
      </div>
      <ul className="apnavigation">
        <li>
          <a href="/admin">Profile</a>
        </li>
        <li>
          <a href="/admin">Users</a>
        </li>
      </ul>
      <ul className="anavigation">
        <li>
          <button className="abutton" onClick={handleLogout}>
            Logout
          </button>
        </li>
      </ul>
    </div>
  );
}

export default AdminNavbar;
