import { useMemo, useState, useEffect } from "react";

import { getAllProducts } from "../../../services/ApiService";
import { getLoggedInUserId } from "../../../services/AuthService";

import {
  Box,
  Stack,
  Typography,
  Button,
  TextField,
  Avatar,
  Chip,
  Divider,
  IconButton,
  Dialog,
  DialogTitle,
  DialogContent,
  DialogActions,
  MenuItem,
  InputAdornment,
} from "@mui/material";

import {
  Add,
  Search,
  EditOutlined,
  Delete,
  CloudUpload,
  ImageOutlined,
  VisibilityOutlined,
  Close,
} from "@mui/icons-material";

import "./BeeKeeperProducts.css";

import {
  formatProductsList,
  formatProductData,
  formatNewProductData,
} from "../../../utils/IConstants";
import {
  deleteProductById,
  createProduct,
  updateProduct,
} from "../../../services/ApiService";

import test from "../../../asserts/home/honey3.jpg";

const categories = ["HONEY", "BEESWAX"];
const statuses = ["Active", "Inactive"];

const emptyProduct = {
  name: "",
  description: "",
  category: "",
  price: "",
  stockQuantity: "",
  weightInGrams: "",
  origin: "",
  active: true,
  image: "",
};

export default function BeekeeperProducts() {
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  const [search, setSearch] = useState("");

  const [openDialog, setOpenDialog] = useState(false);

  const [editingProduct, setEditingProduct] = useState(null);

  const [formData, setFormData] = useState(emptyProduct);

  const [imageFile, setImageFile] = useState(null);

  const [imagePreview, setImagePreview] = useState("");

  const [openDetails, setOpenDetails] = useState(false);
  const [selectedProduct, setSelectedProduct] = useState(null);

  // -------------------------
  // GET PRODUCTS
  // -------------------------

  useEffect(() => {
    fetchProducts();
  }, []);

  const fetchProducts = async () => {
    try {
      setLoading(true);

      const response = await getAllProducts();
      const formattedData = formatProductsList(response.data);

      setProducts(formattedData);
      setError("");
    } catch (err) {
      setError("Unable to load products.");
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const handleViewDetails = (product) => {
    setSelectedProduct(product);
    setOpenDetails(true);
  };

  const handleCloseDetails = () => {
    setOpenDetails(false);
    setSelectedProduct(null);
  };

  // -------------------------
  // STATISTICS
  // -------------------------

  const totalProducts = products.length;

  const activeProducts = products.filter((product) => product.active).length;

  const inactiveProducts = totalProducts - activeProducts;

  // -------------------------
  // SEARCH
  // -------------------------

  const filteredProducts = useMemo(() => {
    return products.filter((product) =>
      product.name.toLowerCase().includes(search.toLowerCase()),
    );
  }, [products, search]);

  // -------------------------
  // ADD PRODUCT
  // -------------------------

  const handleAddProduct = () => {
    setEditingProduct(null);
    setFormData({ ...emptyProduct });
    setImageFile(null);
    setImagePreview("");
    setOpenDialog(true);
  };

  // -------------------------
  // EDIT PRODUCT
  // -------------------------

  const handleEditProduct = (product) => {
    setEditingProduct(product);

    setFormData({
      ...emptyProduct,
      ...product,
      category:
        typeof product.category === "object"
          ? (product.category?.name ?? "")
          : (product.category ?? ""),
      active: product.active === true || product.active === "true",
      price: product.price ?? "",
      stockQuantity: product.stockQuantity ?? "",
      weightInGrams: product.weightInGrams ?? "",
    });

    setImageFile(null);
    setImagePreview(getProductImage(product) || "");

    setOpenDialog(true);
  };

  // -------------------------
  // FORM CHANGE
  // -------------------------

  const handleChange = (event) => {
    const { name, value } = event.target;

    setFormData((prev) => ({
      ...prev,
      [name]: value,
    }));
  };

  // -------------------------
  // IMAGE UPLOAD
  // -------------------------

  const handleImageChange = (event) => {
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

    setImageFile(file);

    const previewUrl = URL.createObjectURL(file);

    setImagePreview(previewUrl);
  };

  // -------------------------
  // SAVE PRODUCT
  // -------------------------

  const compactFieldSx = {
    "& .MuiInputBase-root": {
      fontSize: 10,
      borderRadius: "5px",
      height: "auto",
      alignItems: "flex-start",
    },
    "& .MuiInputBase-inputMultiline": {
      fontSize: 10,
      padding: "4px 5px",
      lineHeight: 1.5,
    },
    "& .MuiInputLabel-root": {
      fontSize: 10,
    },
  };

  const handleSaveProduct = async () => {
    if (
      !formData.name?.trim() ||
      !formData.category ||
      formData.price === "" ||
      formData.stockQuantity === "" ||
      !Number.isFinite(Number(formData.price)) ||
      !Number.isFinite(Number(formData.stockQuantity)) ||
      Number(formData.price) < 0 ||
      Number(formData.stockQuantity) < 0
    ) {
      alert("Please complete all required fields.");
      return;
    }

    const productData = {
      ...formData,
      price: Number(formData.price),
      stockQuantity: Number(formData.stockQuantity),
      weightInGrams: Number(formData.weightInGrams) || 0,
      active: Boolean(formData.active),
      beekeeperId: Number(getLoggedInUserId()),
    };
    alert(JSON.stringify(productData, null, 2));

    try {
      if (editingProduct) {
        const formattedProduct = formatProductData({
          ...productData,
          id: editingProduct.id,
        });

        alert(JSON.stringify(formattedProduct, null, 2));

        const response = await updateProduct(formattedProduct);

        const updatedProduct = formatProductsList([response.data])[0];

        setProducts((prev) =>
          prev.map((product) =>
            product.id === editingProduct.id ? updatedProduct : product,
          ),
        );
      } else {
        // CREATE new product - POST

        const formattedProduct = formatNewProductData({
          ...productData,
        });

        alert(JSON.stringify(formattedProduct, null, 2));

        const response = await createProduct(formattedProduct);

        const createdProduct = formatProductsList([response.data])[0];

        setProducts((prev) => [...prev, createdProduct]);
      }

      handleCloseDialog();
    } catch (error) {
      console.error("Product save error:", error.response?.data || error);

      alert(
        error.response?.data?.message ||
          "Failed to save product. Check the backend response.",
      );
    }
  };

  // -------------------------
  // DELETE PRODUCT
  // -------------------------
  const handleDeleteProduct = async (id) => {
    try {
      const confirmed = window.confirm(
        "Are you sure you want to delete this product?",
      );

      if (!confirmed) return;

      await deleteProductById(id);

      setProducts((prevProducts) =>
        prevProducts.filter((product) => product.id !== id),
      );
    } catch (error) {
      console.error("Failed to delete product:", error);
    }
  };

  const getProductImage = (product) => {
    if (!product?.image) return test;

    if (product.image.startsWith("data:")) {
      return product.image;
    }

    return `data:${product.imageType || "image/png"};base64,${product.image}`;
  };

  // -------------------------
  // CLOSE DIALOG
  // -------------------------

  const handleCloseDialog = () => {
    setOpenDialog(false);
    setImageFile(null);
    setImagePreview("");
  };

  return (
    <Box className="beekeeper-products">
      {/* PAGE HEADER */}

      <Stack
        direction="row"
        justifyContent="space-between"
        alignItems="center"
        className="products-header"
      >
        <Box>
          <Typography className="products-title">My Products</Typography>

          <Typography className="products-subtitle">
            Manage your bee products
          </Typography>
        </Box>

        <Button
          variant="contained"
          startIcon={<Add />}
          onClick={handleAddProduct}
          className="add-product-button"
        >
          Add Product
        </Button>
      </Stack>

      {/* STATISTICS */}

      <Box className="products-statistics">
        <Box>
          <Typography className="stat-number">{totalProducts}</Typography>

          <Typography className="stat-label">Products</Typography>
        </Box>

        <Box>
          <Typography className="stat-number active-number">
            {activeProducts}
          </Typography>

          <Typography className="stat-label">Active</Typography>
        </Box>

        <Box>
          <Typography className="stat-number">{inactiveProducts}</Typography>

          <Typography className="stat-label">Inactive</Typography>
        </Box>
      </Box>

      {/* SEARCH */}

      <TextField
        fullWidth
        placeholder=" 🔎︎ Search products..."
        value={search}
        onChange={(event) => setSearch(event.target.value)}
        className="products-search"
        InputProps={{
          startAdornment: (
            <InputAdornment position="start">
              <Search />
            </InputAdornment>
          ),
        }}
      />

      {/* PRODUCT INVENTORY */}

      <Box className="product-inventory">
        <Stack
          direction="row"
          justifyContent="space-between"
          alignItems="center"
          className="inventory-header"
        >
          <Typography className="inventory-title">Product inventory</Typography>

          <Typography className="inventory-count">
            ( {filteredProducts.length} products )
          </Typography>
        </Stack>

        {/* PRODUCT LIST */}

        {filteredProducts.map((product) => (
          <Box key={product.id} className="product-item">
            <Box className="product-item-content">
              {/* PRODUCT IMAGE AND DETAILS */}

              <Stack
                direction="row"
                alignItems="center"
                spacing={2}
                className="product-information"
              >
                <Avatar
                  src={getProductImage(product)}
                  alt={product.name}
                  variant="rounded"
                  className="product-image"
                >
                  <ImageOutlined />
                </Avatar>

                <Box>
                  <Typography className="product-name">
                    {product.name}
                  </Typography>

                  <Typography className="product-description">
                    {product.category} · Stock: {product.stockQuantity}
                  </Typography>
                </Box>
              </Stack>

              {/* PRICE AND ACTIONS */}

              <Stack
                direction="row"
                alignItems="center"
                className="product-actions"
              >
                <Typography className="product-price">
                  €{Number(product.price).toFixed(0)}
                </Typography>

                <Chip
                  label={product.active ? "Active" : "Inactive"}
                  className={
                    product.active
                      ? "product-chip active-chip"
                      : "product-chip inactive-chip"
                  }
                />

                <IconButton
                  onClick={() => handleViewDetails(product)}
                  className="view-product-icon"
                  title="View product details"
                >
                  <VisibilityOutlined />
                </IconButton>

                <IconButton
                  onClick={() => handleEditProduct(product)}
                  className="edit-product-icon"
                  aria-label="Edit product"
                >
                  <EditOutlined />
                </IconButton>

                <IconButton
                  onClick={() => handleDeleteProduct(product.id)}
                  className="delete-product-icon"
                  aria-label="Delete product"
                  sx={{ width: 20, height: 20, gap: 4 }}
                >
                  <Delete />
                </IconButton>
              </Stack>
            </Box>

            <Divider className="product-divider" />
          </Box>
        ))}

        {filteredProducts.length === 0 && (
          <Typography className="no-products">No products found.</Typography>
        )}
      </Box>

      {/* ADD / EDIT PRODUCT DIALOG */}

      <Dialog
        open={openDialog}
        onClose={handleCloseDialog}
        fullWidth
        maxWidth="xs"
        sx={{
          "& .MuiDialog-paper": {
            maxHeight: "90vh",
          },
        }}
      >
        <DialogTitle className="product-dialog-title">
          {editingProduct ? "Edit Product" : "Add New Product"}
        </DialogTitle>

        <DialogContent sx={{ px: 2, py: 1 }}>
          <Stack spacing={1.2} mt={0.5}>
            {/* IMAGE UPLOAD */}

            <Box className="product-upload-area">
              {imagePreview ? (
                <Avatar
                  src={imagePreview}
                  variant="rounded"
                  className="product-upload-preview"
                />
              ) : (
                <ImageOutlined sx={{ fontSize: 25, color: "#999" }} />
              )}

              <Button
                component="label"
                variant="outlined"
                startIcon={<CloudUpload />}
                className="upload-button"
              >
                Upload Product Photo
                <input
                  hidden
                  type="file"
                  accept="image/*"
                  onChange={handleImageChange}
                />
              </Button>

              <Typography
                variant="caption"
                color="text.secondary"
                sx={{ fontSize: 10 }}
              >
                JPG, PNG or WEBP · Maximum 5 MB
              </Typography>
            </Box>

            {/* PRODUCT NAME */}

            <TextField
              fullWidth
              label="Product Name"
              name="name"
              value={formData.name}
              onChange={handleChange}
              required
              size="small"
              sx={compactFieldSx}
            />

            {/* DESCRIPTION */}

            <TextField
              fullWidth
              multiline
              rows={3}
              label="Description"
              name="description"
              value={formData.description}
              onChange={handleChange}
              size="small"
              sx={compactFieldSx}
            />

            {/* CATEGORY */}

            <TextField
              select
              fullWidth
              label="Category"
              name="category"
              value={formData.category}
              onChange={handleChange}
              size="small"
              sx={compactFieldSx}
              slotProps={{
                select: {
                  MenuProps: {
                    sx: {
                      "& .MuiPaper-root": {
                        maxHeight: 120,
                      },
                      "& .MuiList-root": {
                        padding: "2px 0",
                      },
                      "& .MuiMenuItem-root": {
                        minHeight: "unset",
                        height: 24,
                        fontSize: 11,
                        padding: "2px 8px",
                      },
                    },
                  },
                },
              }}
            >
              {categories.map((category) => (
                <MenuItem key={category} value={category}>
                  {category}
                </MenuItem>
              ))}
            </TextField>
            {/* PRICE AND STOCK */}

            <Stack direction="row" spacing={2}>
              <TextField
                fullWidth
                label="Price (€)"
                name="price"
                type="number"
                value={formData.price}
                onChange={handleChange}
                required
                slotProps={{
                  htmlInput: { min: 0, step: "0.01" },
                }}
                size="small"
                sx={compactFieldSx}
              />

              <TextField
                fullWidth
                label="Stock Quantity"
                name="stockQuantity"
                type="number"
                value={formData.stockQuantity}
                onChange={handleChange}
                required
                slotProps={{
                  htmlInput: { min: 0, step: 1 },
                }}
                size="small"
                sx={compactFieldSx}
              />
            </Stack>

            {/* WEIGHT AND ORIGIN */}

            <Stack direction="row" spacing={2}>
              <TextField
                fullWidth
                label="Weight (grams)"
                name="weightInGrams"
                type="number"
                value={formData.weightInGrams}
                onChange={handleChange}
                size="small"
                sx={compactFieldSx}
              />

              <TextField
                fullWidth
                label="Origin"
                name="origin"
                value={formData.origin}
                onChange={handleChange}
                size="small"
                sx={compactFieldSx}
              />

              <TextField
                fullWidth
                label="Brand Name"
                name="brandName"
                value={formData.brandName}
                onChange={handleChange}
                size="small"
                sx={compactFieldSx}
              />
            </Stack>
            {/* STATUS */}

            <TextField
              select
              fullWidth
              label="Status"
              value={formData.active ? "Active" : "Inactive"}
              onChange={(event) =>
                setFormData((prev) => ({
                  ...prev,
                  active: event.target.value === "Active",
                }))
              }
              size="small"
              sx={compactFieldSx}
            >
              {statuses.map((status) => (
                <MenuItem key={status} value={status}>
                  {status}
                </MenuItem>
              ))}
            </TextField>
          </Stack>
        </DialogContent>

        {/* DIALOG ACTIONS */}

        <DialogActions sx={{ p: 2 }}>
          <Button
            variant="contained"
            onClick={handleCloseDialog}
            color="inherit"
            className="cancel-button"
          >
            Cancel
          </Button>

          <Button
            variant="contained"
            onClick={handleSaveProduct}
            className="add-product-button"
          >
            {editingProduct ? "Update Product" : "Save Product"}
          </Button>
        </DialogActions>
      </Dialog>

      {/* PRODUCT DETAILS DIALOG */}

      <Dialog
        open={openDetails}
        onClose={handleCloseDetails}
        fullWidth
        maxWidth="xs"
        className="product-details-dialog"
      >
        {selectedProduct && (
          <>
            <DialogTitle className="details-dialog-header">
              <Typography variant="h8" fontWeight={600}>
                Product Details
              </Typography>

              <IconButton onClick={handleCloseDetails}>
                <Close />
              </IconButton>
            </DialogTitle>

            <DialogContent>
              {/* PRODUCT IMAGE */}

              <Box className="details-image-container">
                <Avatar
                  src={getProductImage(selectedProduct)}
                  variant="rounded"
                  className="details-product-image"
                >
                  <ImageOutlined sx={{ fontSize: 30, color: "#999" }} />
                </Avatar>
              </Box>

              {/* PRODUCT NAME */}

              <Typography className="details-product-name">
                {selectedProduct.name}
              </Typography>

              <Box className="details-status">
                <Chip
                  label={selectedProduct.active ? "Active" : "Inactive"}
                  className={
                    selectedProduct.active ? "active-chip" : "inactive-chip"
                  }
                />
              </Box>

              <Divider sx={{ my: 2 }} />

              {/* DESCRIPTION */}

              <Typography className="details-section-title">
                Description
              </Typography>

              <Typography className="details-description">
                {selectedProduct.description || "No description available"}
              </Typography>

              <Divider sx={{ my: 2 }} />

              {/* PRODUCT INFORMATION */}

              <Typography className="details-section-title">
                Product Information
              </Typography>

              <Box className="details-information">
                <Box className="details-row">
                  <Typography>Category</Typography>
                  <Typography>{selectedProduct.category}</Typography>
                </Box>

                <Box className="details-row">
                  <Typography>Origin</Typography>
                  <Typography>
                    {selectedProduct.origin || "Not specified"}
                  </Typography>
                </Box>

                <Box className="details-row">
                  <Typography>Price</Typography>
                  <Typography>
                    €{Number(selectedProduct.price).toFixed(2)}
                  </Typography>
                </Box>

                <Box className="details-row">
                  <Typography>Stock Quantity</Typography>
                  <Typography>{selectedProduct.stockQuantity} units</Typography>
                </Box>

                <Box className="details-row">
                  <Typography>Weight</Typography>
                  <Typography>
                    {selectedProduct.weightInGrams
                      ? `${selectedProduct.weightInGrams} g`
                      : "Not specified"}
                  </Typography>
                </Box>

                <Box className="details-row">
                  <Typography>Brand</Typography>
                  <Typography>
                    {selectedProduct.brandName || "Not specified"}
                  </Typography>
                </Box>
              </Box>
            </DialogContent>

            <DialogActions sx={{ p: 2 }}>
              <Button
                onClick={handleCloseDetails}
                variant="contained"
                className="details-close-button"
              >
                Close
              </Button>
            </DialogActions>
          </>
        )}
      </Dialog>
    </Box>
  );
}
