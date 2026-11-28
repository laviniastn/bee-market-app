import React from "react";
import "./AdminNavbar.css";
import logo from "../../../../src/asserts/logo.png";
import { useNavigate } from "react-router-dom";
import { getLoggedInUserEmail } from "../../../services/AuthService";
import MenuIcon from "@mui/icons-material/Menu";
import PersonIcon from "@mui/icons-material/Person";
import { useState } from "react";

function AdminNavbar({ onMenuClick }) {
  const [userLogged] = useState(getLoggedInUserEmail());

  return (
    <div className="anavbar">
      <div className="alogo">
        <a href="/">
          <img src={logo} alt="" width="38" height="25" />
        </a>
      </div>
      <ul className="apnavigation">
        <li>
          <MenuIcon onClick={onMenuClick} />
        </li>
      </ul>
      <ul className="anavigation">
        <li>
          <PersonIcon />
        </li>
        <li>{userLogged}</li>
      </ul>
    </div>
  );
}

export default AdminNavbar;
