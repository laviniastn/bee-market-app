import * as React from "react";
import Box from "@mui/material/Box";
import Drawer from "@mui/material/Drawer";
import Button from "@mui/material/Button";
import List from "@mui/material/List";
import Divider from "@mui/material/Divider";
import ListItem from "@mui/material/ListItem";
import ListItemButton from "@mui/material/ListItemButton";
import ListItemIcon from "@mui/material/ListItemIcon";
import ListItemText from "@mui/material/ListItemText";
import AccountCircleIcon from "@mui/icons-material/AccountCircle";
import PeopleAltIcon from "@mui/icons-material/PeopleAlt";
import EmojiNatureIcon from "@mui/icons-material/EmojiNature";
import TrendingUpIcon from "@mui/icons-material/TrendingUp";
import LocalMallIcon from "@mui/icons-material/LocalMall";
import GradeIcon from "@mui/icons-material/Grade";
import LogoutIcon from "@mui/icons-material/Logout";
import ShoppingCartIcon from "@mui/icons-material/ShoppingCart";
import Link from "@mui/material/Link";

export default function BeeSidebar({
  entries,
  isOpen,
  onClose,
  handleLogout,
  setSide,
  toPath,
}) {
  const getIcon = (text) => {
    let icon = null;
    switch (text) {
      case "Profile":
        icon = <AccountCircleIcon />;
        break;
      case "Users":
        icon = <PeopleAltIcon />;
        break;
      case "Products":
        icon = <EmojiNatureIcon />;
        break;
      case "Orders":
        icon = <LocalMallIcon />;
        break;
      case "Reviews":
        icon = <GradeIcon />;
        break;
      case "Rating":
        icon = <TrendingUpIcon />;
        break;
      case "ShoppingCart":
        icon = <ShoppingCartIcon />;
        break;
      case "Logout":
        icon = <LogoutIcon />;
        break;
      default:
        icon = <div>"Not found!"</div>;
    }

    return icon;
  };

  const handleMenuClick = (text) => {
    switch (text) {
      case "Users":
        setSide("users");
        break;
      case "Profile":
        setSide("profile");
        break;
      case "Products":
        setSide("products");
        break;
      case "Orders":
        setSide("orders");
        break;
      case "Logout":
        handleLogout();
        break;
      default:
        break;
    }
  };

  const DrawerList = (
    <Box sx={{ width: 200 }} role="presentation" onClick={onClose}>
      <List>
        {[[...entries][0]].map((text, index) => (
          <ListItem key={text} disablePadding>
            <ListItemButton component={Link} to={toPath}>
              <ListItemIcon>{getIcon(text)}</ListItemIcon>
              <ListItemText
                primary={text}
                slotProps={{
                  primary: {
                    sx: {
                      fontSize: "0.7rem",
                      fontWeight: 200,
                      color: "#efcc00",
                    },
                  },
                }}
              />
            </ListItemButton>
          </ListItem>
        ))}
      </List>
      <Divider />
      <List>
        {[...entries].slice(1).map((text, index) => (
          <ListItem key={text} disablePadding>
            <ListItemButton onClick={() => handleMenuClick(text)}>
              <ListItemIcon>{getIcon(text)}</ListItemIcon>
              <ListItemText
                primary={text}
                slotProps={{
                  primary: {
                    sx: {
                      fontSize: "0.7rem",
                      fontWeight: 200,
                      color: "#efcc00",
                    },
                  },
                }}
              />
            </ListItemButton>
          </ListItem>
        ))}
      </List>
    </Box>
  );

  return (
    <div>
      <Drawer open={isOpen} onClose={onClose}>
        {DrawerList}
      </Drawer>
    </div>
  );
}
