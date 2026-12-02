import React from "react";
import "./Profile.css";
import ProfileCard from "../../Users/Admin/components/ProfileCard";
import ProfileDetailsCard from "../../Users/Admin/components/ProfileDetailsCard";
import { findUserByEmail } from "../../../services/ApiService";
import { getLoggedInUserEmail } from "../../../services/AuthService";
import { useState, useEffect } from "react";
import { formatUserData } from "../../../utils/IConstants";

const Profile = () => {
  const [user, setUser] = useState([]);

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
      setUser(data);
    };

    fetchUser();
  }, []);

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
            <ProfileDetailsCard user={user} />
          </center>
        </div>
      </div>
    </>
  );
};

export default Profile;
