import React from "react";
import "./CustomerNavbar.css";
import logo from "../../../../src/asserts/logo.png";
// import cart from "../../../src/asserts/cart.png";
import { logout } from "../../../services/AuthService";
import { useNavigate } from "react-router-dom";
import { isUserLoggedIn } from "../../../services/AuthService";

import { useState } from "react";

function CustomerNavbar() {
  const [userLogged] = useState(isUserLoggedIn());
  const navigate = useNavigate();

  const handleLogout = () => {
    if (userLogged === true) logout();
    navigate("/login");
    window.location.reload();
  };

  return (
    <div className="cnavbar">
      <div className="clogo">
        <a href="/">
          <img src={logo} alt="" width="40" height="25" />
        </a>
      </div>
      <ul className="cpnavigation">
        <li>
          <a href="/customer">Profile</a>
        </li>
      </ul>

      <ul className="cnavigation">
        <li>
          <a href="/customer ">Products</a>
        </li>
        <li>
          <a href="/customer ">
            Cart
            {/* <img src={cart} alt="" width="20" height="20" /> */}
          </a>
        </li>
        <li>
          <button className="cbutton" onClick={handleLogout}>
            Logout
          </button>
        </li>
      </ul>
    </div>
  );
}

export default CustomerNavbar;
