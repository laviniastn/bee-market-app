import Card from "@mui/material/Card";
import CardContent from "@mui/material/CardContent";
import Typography from "@mui/material/Typography";
import Divider from "@mui/material/Divider";
import CardHeader from "@mui/material/CardHeader";
import Button from "@mui/material/Button";
import EditIcon from "@mui/icons-material/Edit";

export default function ProfileDetailsCard({ user, onEdit }) {
  return (
    <Card sx={{ maxWidth: 435, height: 290, borderRadius: 2 }}>
      <CardHeader
        title="Personal Information"
        action={
          <Button
            size="small"
            variant="outlined"
            startIcon={<EditIcon />}
            onClick={onEdit}
            sx={{
              textTransform: "none",
              fontSize: "11px",
              color: "#efcc00",
              borderColor: "#e5b900",
              "&:hover": {
                backgroundColor: "#fff8dc",
                borderColor: "#efcc00",
              },
            }}
          >
            Edit
          </Button>
        }
        sx={{
          "& .MuiCardHeader-title": {
            fontSize: "15px",
            fontWeight: 600,
            textAlign: "left",
          },
          padding: 2,
        }}
      />

      <Divider />

      <CardContent sx={{ textAlign: "left", padding: 2 }}>
        <Typography variant="body2" sx={{ fontSize: "12px", mb: 2 }}>
          <b>First Name:</b> {user.firstName}
        </Typography>

        <Divider sx={{ mb: 1.5 }} />

        <Typography variant="body2" sx={{ fontSize: "12px", mb: 2 }}>
          <b>Last Name:</b> {user.lastName}
        </Typography>

        <Divider sx={{ mb: 1.5 }} />

        <Typography variant="body2" sx={{ fontSize: "12px", mb: 2 }}>
          <b>Email:</b> {user.userEmail}
        </Typography>

        <Divider sx={{ mb: 1.5 }} />

        <Typography variant="body2" sx={{ fontSize: "12px" }}>
          <b>Role:</b> {user.roleName}
        </Typography>
      </CardContent>
    </Card>
  );
}
