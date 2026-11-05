import React from "react";
import "./BeeKeeperNavbar.css";
import logo from "../../../../src/asserts/logo.png";
import { logout } from "../../../services/AuthService";
import { useNavigate } from "react-router-dom";
import { isUserLoggedIn } from "../../../services/AuthService";

import { useState } from "react";

function BeeKeeperNavbar() {
  const [userLogged] = useState(isUserLoggedIn());
  const navigate = useNavigate();

  const handleLogout = () => {
    if (userLogged === true) logout();
    navigate("/login");
    window.location.reload();
  };

  return (
    <div className="bknavbar">
      <div className="bklogo">
        <a href="/">
          <img src={logo} alt="" width="40" height="25" />
        </a>
      </div>
      <ul className="bkpnavigation">
        <li>
          <a href="/beekeeper">Profile</a>
        </li>
        <li>
          <a href="/beekeeper">Inventory</a>
        </li>
      </ul>

      <ul className="bknavigation">
        <li>
          <button className="bkbutton" onClick={handleLogout}>
            Logout
          </button>
        </li>
      </ul>
    </div>
  );
}

export default BeeKeeperNavbar;
