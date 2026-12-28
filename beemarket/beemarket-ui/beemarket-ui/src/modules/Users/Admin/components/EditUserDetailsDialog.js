import React, { useEffect, useState } from "react";

import {
  Dialog,
  DialogTitle,
  DialogContent,
  DialogActions,
  TextField,
  Button,
  Box,
  Divider,
  Grid,
  Typography,
  FormControl,
  InputLabel,
  Select,
  MenuItem,
} from "@mui/material";

import SaveIcon from "@mui/icons-material/Save";
import CloseIcon from "@mui/icons-material/Close";
import AccountCircleIcon from "@mui/icons-material/AccountCircle";

const roles = [
  { value: "ROLE_ADMIN", label: "Admin" },
  { value: "ROLE_CUSTOMER", label: "Customer" },
  { value: "ROLE_BEEKEEPER", label: "Beekeeper" },
];

const menuItemStyle = {
  fontSize: "13px",
  minHeight: "24px",
  py: 0.3,
};

export default function EditUserDetailsDialog({ open, user, onClose, onSave }) {
  const [formData, setFormData] = useState({
    firstName: "",
    lastName: "",
    userEmail: "",
    roleName: "",
  });

  useEffect(() => {
    if (user) {
      setFormData({
        firstName: user.firstName || "",
        lastName: user.lastName || "",
        userEmail: user.userEmail || "",
        roleName: user.roleName || "",
      });
    }
  }, [user, open]);

  const handleChange = (e) => {
    setFormData((prev) => ({
      ...prev,
      [e.target.name]: e.target.value,
    }));
  };

  const handleSave = () => {
    onSave({
      ...user,
      ...formData,
    });
  };

  const textFieldSx = {
    "& .MuiOutlinedInput-root": {
      borderRadius: 2,
      backgroundColor: "#fff",
    },
    "& .MuiInputLabel-root": {
      fontSize: "13px",
    },
    "& .MuiInputBase-input": {
      fontSize: "13px",
    },
  };

  return (
    <Dialog
      open={open}
      onClose={onClose}
      fullWidth
      maxWidth="xs"
      PaperProps={{
        sx: {
          borderRadius: 3,
          p: 0.5,
          mx: 2,
        },
      }}
    >
      <DialogTitle
        sx={{
          fontWeight: 600,
          fontSize: "17px",
          px: 2.5,
          py: 2,
        }}
      >
        <AccountCircleIcon
          sx={{
            color: "#d6ad00",
            fontSize: 25,
            marginRight: 2,
          }}
        />
        Edit Personal Information
      </DialogTitle>
      <Divider />
      <DialogContent sx={{ px: 2.5, py: 2 }}>
        <Box display="flex" flexDirection="column" gap={3}>
          <Box>
            <Typography
              sx={{
                fontSize: "13px",
                fontWeight: 600,
                color: "#555",
                mb: 2,
              }}
            >
              Personal Details
            </Typography>

            <Grid container spacing={2}>
              <Grid item xs={12} sm={6}>
                <TextField
                  label="First Name"
                  name="firstName"
                  value={formData.firstName}
                  onChange={handleChange}
                  fullWidth
                  size="small"
                  sx={textFieldSx}
                />
              </Grid>

              <Grid item xs={12} sm={6}>
                <TextField
                  label="Last Name"
                  name="lastName"
                  value={formData.lastName}
                  onChange={handleChange}
                  fullWidth
                  size="small"
                  sx={textFieldSx}
                />
              </Grid>

              <Grid item xs={12}>
                <TextField
                  label="Email Address"
                  name="userEmail"
                  type="email"
                  value={formData.userEmail}
                  onChange={handleChange}
                  fullWidth
                  size="small"
                  sx={textFieldSx}
                />
              </Grid>
            </Grid>
          </Box>

          <Divider sx={{ my: 2.5 }} />

          <Box>
            <Typography
              sx={{
                fontSize: "13px",
                fontWeight: 600,
                color: "#555",
                mb: 2,
              }}
            >
              Account Information
            </Typography>

            <Grid container spacing={2}>
              <Grid item xs={12}>
                <FormControl fullWidth size="small" sx={{ width: "180px" }}>
                  <InputLabel id="role-label">Role</InputLabel>

                  <Select
                    labelId="role-label"
                    name="roleName"
                    value={formData.roleName}
                    label="Role"
                    onChange={handleChange}
                    sx={{
                      borderRadius: 2,
                      fontSize: "13px",
                      "& .MuiSelect-select": {
                        padding: "8px 10px",
                        fontSize: "13px",
                      },
                    }}
                    MenuProps={{
                      PaperProps: {
                        sx: { width: "150px", fontSize: "13px" },
                      },
                    }}
                  >
                    {roles.map((role) => (
                      <MenuItem
                        key={role.value}
                        value={role.value}
                        sx={menuItemStyle}
                      >
                        {role.label}
                      </MenuItem>
                    ))}
                  </Select>
                </FormControl>
              </Grid>
            </Grid>
          </Box>
        </Box>
      </DialogContent>
      <Divider />
      <DialogActions
        sx={{
          px: 3,
          py: 2,
          gap: 1.5,
        }}
      >
        <Button
          onClick={onClose}
          startIcon={<CloseIcon />}
          sx={{
            textTransform: "none",
            color: "text.secondary",
            fontSize: "11px",
            px: 1.5,
            py: 0.3,
          }}
        >
          Cancel
        </Button>

        <Button
          variant="contained"
          onClick={handleSave}
          startIcon={<SaveIcon />}
          sx={{
            textTransform: "none",
            fontSize: "11px",
            fontWeight: 500,
            backgroundColor: "#efcc00",
            color: "#222",
            borderRadius: 2,
            px: 1.5,
            py: 0.3,
            boxShadow: "none",
            "&:hover": {
              backgroundColor: "#dcb900",
              boxShadow: "none",
            },
          }}
        >
          Save Changes
        </Button>
      </DialogActions>
    </Dialog>
  );
}
