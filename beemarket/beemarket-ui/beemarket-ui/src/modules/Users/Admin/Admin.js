import React from "react";
import "./Admin.css";
import UserNavbar from "./../../Navbar/UserNavbar/UserNavbar.js";
import BeeSidebar from "./../../Sidebar/BeeSidebar.js";
import Table from "../../Table/Table.js";
import { useState, useEffect } from "react";
import {
  formatUsers,
  adminSidebar,
  headUsersCells,
  usersTitle,
  usersSearch,
} from "../../../utils/IConstants.js";
import { useNavigate } from "react-router-dom";
import {
  logout,
  isUserLoggedIn,
  hasUserLoggedInAdminRole,
} from "../../../services/AuthService";

import { getAllUsers, deleteUserById } from "../../../services/ApiService.js";

const Admin = () => {
  const [entries, setEntries] = useState([]);
  const [users, setUsers] = useState([]);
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
    if (hasUserLoggedInAdminRole()) {
      setEntries(adminSidebar);
    } else {
      setEntries([]);
    }
  }, []);

  const getUsers = async () => {
    try {
      const response = await getAllUsers();

      console.log("API response:", response.data);

      const users = Array.isArray(response.data)
        ? response.data
        : response.data?.users || [];

      return formatUsers(users);
    } catch (error) {
      console.error("Error fetching users:", error);
      return [];
    }
  };

  useEffect(() => {
    const fetchUsers = async () => {
      const data = await getUsers();

      console.log("Formatted users:", data);

      setUsers(Array.isArray(data) ? data : []);
    };

    fetchUsers();
  }, []);

  const handleDeleteUser = async (userIds) => {
    try {
      await Promise.all(userIds.map((id) => deleteUserById(id)));

      setUsers((prevUsers) =>
        prevUsers.filter((user) => !userIds.includes(user.id)),
      );
    } catch (error) {
      console.error("Error deleting users:", error);
    }
  };
  return (
    <>
      <UserNavbar onMenuClick={toggleSidebar} />
      <BeeSidebar
        entries={entries}
        isOpen={isSidebarOpen}
        onClose={closeSidebar}
        handleLogout={handleLogout}
      />
      <div className="table-container">
        <Table
          users={users}
          onDeleteUser={handleDeleteUser}
          headCells={headUsersCells}
        />
      </div>
    </>
  );
};

export default Admin;
