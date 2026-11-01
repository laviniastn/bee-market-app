import React from "react";
import "./Navbar.css";
import logo from "../../../src/asserts/logo3.png";
import searchIcon from "../../../src/asserts/home/search-icon.png";
import shoppingBag from "../../../src/asserts/home/shopping-bag.png";
import login from "../../../src/asserts/home/login.png";

function Navbar() {
  return (
    <div className="navbar">
      <div className="logo">
        <a href="/">
          <img src={logo} alt="" width="50" height="37" />
        </a>
      </div>
      <ul className="navigation">
        <li>
          <a href="/">Home</a>
        </li>
        <li>
          <a href="/">Products</a>
        </li>
        <li>
          <a href="/">Origins</a>
        </li>
        <li>
          <a href="/">FAQs</a>
        </li>
        <li>
          <a href="/contact">Contact</a>
        </li>
        <li>
          <a href="/">
            <img src={searchIcon} alt="" width="18" height="18" />
          </a>
        </li>
        <li>
          <a href="/">
            <img src={shoppingBag} alt="" width="15" height="15" />
          </a>
        </li>
        <li>
          <a href="/login">
            <img src={login} alt="" width="18" height="18" />
          </a>
        </li>
      </ul>
    </div>
  );
}

export default Navbar;
