import * as React from "react";
import { useState, useEffect, useRef } from "react";

import {
  Card,
  CardContent,
  CardMedia,
  Typography,
  Box,
  Divider,
  IconButton,
  Tooltip,
} from "@mui/material";

import PhotoCameraIcon from "@mui/icons-material/PhotoCamera";

import profile from "../../../../asserts/user/profile.jpg";

import {
  hasUserLoggedInAdminRole,
  hasUserLoggedInSellerRole,
  hasUserLoggedInCustomerRole,
} from "../../../../services/AuthService";

import { getProfilePhoto } from "../../../../services/ApiService";

export default function ProfileCard({ user, onPhotoUpload }) {
  const [photo, setPhoto] = useState(profile);
  const [statistics, setStatistics] = useState([]);

  const fileInputRef = useRef(null);
  const previewUrlRef = useRef(null);

  const statisticsAdmin = [
    { value: "124", label: "Users" },
    { value: "256", label: "Products" },
    { value: "1.2K", label: "Orders" },
  ];

  const statisticsSeller = [
    { value: "124", label: "Reviews" },
    { value: "256", label: "Products" },
    { value: "1.2K", label: "Orders" },
  ];

  const statisticsCustomer = [
    { value: "124", label: "Reviews" },
    { value: "1.2K", label: "Orders" },
  ];

  useEffect(() => {
    if (hasUserLoggedInAdminRole()) {
      setStatistics(statisticsAdmin);
    } else if (hasUserLoggedInSellerRole()) {
      setStatistics(statisticsSeller);
    } else if (hasUserLoggedInCustomerRole()) {
      setStatistics(statisticsCustomer);
    } else {
      setStatistics([]);
    }
  }, []);

  useEffect(() => {
    return () => {
      if (previewUrlRef.current) {
        URL.revokeObjectURL(previewUrlRef.current);
      }
    };
  }, []);

  useEffect(() => {
    let imageUrl;

    const fetchPhoto = async () => {
      try {
        const response = await getProfilePhoto(user.id);

        imageUrl = URL.createObjectURL(response.data);

        setPhoto(imageUrl);
        previewUrlRef.current = imageUrl;
      } catch (error) {
        setPhoto(profile);
      }
    };

    if (user?.id) {
      fetchPhoto();
    }

    return () => {
      if (imageUrl) {
        URL.revokeObjectURL(imageUrl);
      }
    };
  }, [user?.id]);

  const handlePhotoChange = (event) => {
    const file = event.target.files?.[0];

    if (!file) return;

    if (!file.type.startsWith("image/")) {
      alert("Please select an image file.");
      event.target.value = "";
      return;
    }

    if (file.size > 5 * 1024 * 1024) {
      alert("Image size must be less than 5 MB.");
      event.target.value = "";
      return;
    }

    // Release previous preview
    if (previewUrlRef.current) {
      URL.revokeObjectURL(previewUrlRef.current);
    }

    // Create new preview
    const imageUrl = URL.createObjectURL(file);

    previewUrlRef.current = imageUrl;
    setPhoto(imageUrl);

    // Send file to parent
    onPhotoUpload?.(file);

    event.target.value = "";
  };

  return (
    <Card
      sx={{
        width: 220,
        borderRadius: 2,
        boxShadow: 1,
        overflow: "hidden",
      }}
    >
      <Box sx={{ position: "relative" }}>
        <CardMedia
          component="img"
          height="200"
          image={photo}
          alt="User profile"
          sx={{ objectFit: "cover" }}
        />

        <Tooltip title="Upload profile photo">
          <IconButton
            onClick={() => fileInputRef.current?.click()}
            sx={{
              position: "absolute",
              bottom: 8,
              right: 8,
              backgroundColor: "white",
              boxShadow: 1,
              width: 32,
              height: 32,
              "&:hover": {
                backgroundColor: "#ffda45",
              },
            }}
          >
            <PhotoCameraIcon sx={{ fontSize: 18 }} />
          </IconButton>
        </Tooltip>

        <input
          type="file"
          accept="image/png,image/jpeg,image/webp"
          ref={fileInputRef}
          hidden
          onChange={handlePhotoChange}
        />
      </Box>

      <CardContent sx={{ textAlign: "center", py: 1, px: 1 }}>
        <Typography variant="subtitle2" fontWeight={600}>
          {user?.firstName} {user?.lastName}
        </Typography>
      </CardContent>

      <Divider />

      <Box
        sx={{
          display: "flex",
          alignItems: "center",
          py: 1,
          px: 0.5,
        }}
      >
        {statistics.map((stat, index) => (
          <React.Fragment key={stat.label}>
            {index > 0 && <Divider orientation="vertical" flexItem />}

            <Box sx={{ textAlign: "center", flex: 1 }}>
              <Typography sx={{ fontSize: 14, fontWeight: 700 }}>
                {stat.value}
              </Typography>

              <Typography sx={{ fontSize: 10, color: "text.secondary" }}>
                {stat.label}
              </Typography>
            </Box>
          </React.Fragment>
        ))}
      </Box>
    </Card>
  );
}
