import React from "react";
import Table from "../../../Table/Table.js";
import { useState, useEffect } from "react";
import {
  formatUsers,
  headUsersCells,
  usersTitle,
  usersSearch,
} from "../../../../utils/IConstants.js";

import {
  getAllUsers,
  deleteUserById,
} from "../../../../services/ApiService.js";

const UsersTable = () => {
  const [users, setUsers] = useState([]);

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
    <Table
      tableData={users}
      onDeleteRow={handleDeleteUser}
      headCells={headUsersCells}
      title={usersTitle}
      searchField={usersSearch}
    />
  );
};

export default UsersTable;
