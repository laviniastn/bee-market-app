import { useState, useEffect, useCallback } from "react";
import "./Profile.css";

import ProfileCard from "../../Users/Admin/components/ProfileCard";
import ProfileDetailsCard from "../../Users/Admin/components/ProfileDetailsCard";
import EditUserDetailsDialog from "../../Users/Admin/components/EditUserDetailsDialog";

import {
  findUserByEmail,
  updateUser,
  uploadProfilePhoto,
} from "../../../services/ApiService";

import {
  getLoggedInUserEmail,
  updateLoggedInUser,
} from "../../../services/AuthService";

import {
  formatUserData,
  formatUpdateUserData,
} from "../../../utils/IConstants";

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

  const fetchUser = useCallback(async () => {
    try {
      const data = await getUser();

      setUser({
        ...data,
      });
    } catch (error) {
      console.error("Error fetching user:", error);
    }
  }, []);

  useEffect(() => {
    fetchUser();
  }, []);

  const handleSave = async (updatedUser) => {
    try {
      alert(JSON.stringify(updatedUser, null, 2));

      const formattedData = formatUpdateUserData(updatedUser);
      alert(JSON.stringify(formattedData, null, 2));

      await updateUser(formattedData);

      updateLoggedInUser(updatedUser.userEmail, updatedUser.roleName);

      fetchUser();
      setOpenEdit(false);
    } catch (error) {
      console.error("Error updating user:", error);
    }
  };

  const handlePhotoUpload = async (file) => {
    const formData = new FormData();
    formData.append("photo", file);

    try {
      await uploadProfilePhoto(user.id, formData);

      console.log("Profile photo uploaded successfully");
    } catch (error) {
      console.error("Photo upload failed:", error);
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
            <ProfileCard user={user} onPhotoUpload={handlePhotoUpload} />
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
