import * as React from "react";
import Card from "@mui/material/Card";
import CardContent from "@mui/material/CardContent";
import CardMedia from "@mui/material/CardMedia";
import Typography from "@mui/material/Typography";
import Box from "@mui/material/Box";
import Divider from "@mui/material/Divider";
import IconButton from "@mui/material/IconButton";
import PhotoCameraIcon from "@mui/icons-material/PhotoCamera";
import admin from "../../../../asserts/admin/admin.jpg";

export default function ProfileCard({ user, onPhotoUpload }) {
  const [photo, setPhoto] = React.useState(admin);
  const fileInputRef = React.useRef(null);

  const statistics = [
    { value: "124", label: "Users" },
    { value: "256", label: "Products" },
    { value: "1.2K", label: "Orders" },
  ];

  const handlePhotoChange = (event) => {
    const file = event.target.files?.[0];

    if (!file) return;

    if (!file.type.startsWith("image/")) {
      alert("Please select an image file.");
      return;
    }

    if (file.size > 5 * 1024 * 1024) {
      alert("Image size must be less than 5 MB.");
      return;
    }

    const imageUrl = URL.createObjectURL(file);
    setPhoto(imageUrl);

    if (onPhotoUpload) {
      onPhotoUpload(file);
    }

    event.target.value = "";
  };

  return (
    <Card
      sx={{
        width: 220,
        borderRadius: 2,
        boxShadow: 1,
      }}
    >
      {/* Profile image */}
      <Box sx={{ position: "relative" }}>
        <CardMedia
          component="img"
          height="200"
          image={photo}
          alt="Admin profile"
          sx={{ objectFit: "cover" }}
        />

        <IconButton
          onClick={() => fileInputRef.current?.click()}
          sx={{
            position: "absolute",
            bottom: 8,
            right: 8,
            backgroundColor: "white",
            boxShadow: 1,
            width: 30,
            height: 30,
            "&:hover": {
              backgroundColor: "#ffda45",
            },
          }}
        >
          <PhotoCameraIcon sx={{ fontSize: 17 }} />
        </IconButton>

        <input
          type="file"
          accept="image/*"
          ref={fileInputRef}
          hidden
          onChange={handlePhotoChange}
        />
      </Box>

      <CardContent sx={{ textAlign: "center", py: 1, px: 1 }}>
        <Typography variant="subtitle2" fontWeight={600}>
          {user.firstName} {user.lastName}
        </Typography>
      </CardContent>

      <Divider />

      {/* Statistics */}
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
              <Typography sx={{ fontSize: "14px", fontWeight: 700 }}>
                {stat.value}
              </Typography>

              <Typography sx={{ fontSize: "10px", color: "text.secondary" }}>
                {stat.label}
              </Typography>
            </Box>
          </React.Fragment>
        ))}
      </Box>
    </Card>
  );
}
