import React from "react";
import "./UserNavbar.css";
import logo from "../../../../src/asserts/logo.png";
import { getLoggedInUserEmail } from "../../../services/AuthService";
import MenuIcon from "@mui/icons-material/Menu";
import Avatar from "@mui/material/Avatar";
import { findUserByEmail } from "../../../services/ApiService";
import { useState, useEffect } from "react";
import { formatUserData } from "../../../utils/IConstants";

function AdminNavbar({ onMenuClick }) {
  const [userName, setUserName] = useState(" ");

  function stringToColor(string) {
    let hash = 0;
    let i;

    /* eslint-disable no-bitwise */
    for (i = 0; i < string.length; i += 1) {
      hash = string.charCodeAt(i) + ((hash << 5) - hash);
    }

    let color = "#";

    for (i = 0; i < 3; i += 1) {
      const value = (hash >> (i * 8)) & 0xff;
      color += `00${value.toString(16)}`.slice(-2);
    }
    /* eslint-enable no-bitwise */

    return color;
  }
  function stringAvatar(name) {
    return {
      sx: {
        bgcolor: stringToColor(name),
      },
      children: `${name.split(" ")[0][0]}${name.split(" ")[1][0]}`,
    };
  }

  const getUser = async () => {
    try {
      const response = await findUserByEmail(getLoggedInUserEmail());
      const data = response.data;

      return formatUserData(data);
    } catch (error) {
      console.error("Error fetching user data:", error);
      return [];
    }
  };

  useEffect(() => {
    const fetchUser = async () => {
      const data = await getUser();
      setUserName(data.firstName + " " + data.lastName);
    };

    fetchUser();
  }, []);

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
          <Avatar
            {...stringAvatar(userName)}
            sx={{
              width: 20,
              height: 20,
              fontSize: "8px",
              margin: "3px",
            }}
          />
        </li>
        <li>{userName}</li>
      </ul>
    </div>
  );
}

export default AdminNavbar;
