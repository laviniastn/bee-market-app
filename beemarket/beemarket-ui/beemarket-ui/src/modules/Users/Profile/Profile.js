import React, { useState, useEffect } from "react";
import "./Profile.css";

import ProfileCard from "../../Users/Admin/components/ProfileCard";
import ProfileDetailsCard from "../../Users/Admin/components/ProfileDetailsCard";
import EditUserDetailsDialog from "../../Users/Admin/components/EditUserDetailsDialog";

import { findUserByEmail, updateUser } from "../../../services/ApiService";

import { getLoggedInUserEmail } from "../../../services/AuthService";
import { formatUserData } from "../../../utils/IConstants";

const Profile = () => {
  const [user, setUser] = useState(null);
  const [openEdit, setOpenEdit] = useState(false);

  const getUser = async () => {
    try {
      const response = await findUserByEmail(getLoggedInUserEmail());
      return formatUserData(response.data);
    } catch (error) {
      console.error("Error fetching user data:", error);
      return null;
    }
  };

  useEffect(() => {
    const fetchUser = async () => {
      const data = await getUser();
      setUser(data);
    };

    fetchUser();
  }, []);

  const handleSave = async (updatedUser) => {
    try {
      await updateUser(updatedUser);

      setUser(updatedUser);
      setOpenEdit(false);
    } catch (error) {
      console.error("Error updating user:", error);
    }
  };

  if (!user) {
    return <div>Loading profile...</div>;
  }

  return (
    <>
      <div className="admin-box">
        <div className="admin-box1">
          <center>
            <ProfileCard user={user} />
          </center>
        </div>

        <div className="admin-box2">
          <center>
            <ProfileDetailsCard user={user} onEdit={() => setOpenEdit(true)} />
          </center>
        </div>
      </div>

      <EditUserDetailsDialog
        open={openEdit}
        user={user}
        onClose={() => setOpenEdit(false)}
        onSave={handleSave}
      />
    </>
  );
};

export default Profile;
