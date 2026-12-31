import React, { useEffect, useMemo, useState } from "react";

import {
  Box,
  Container,
  Typography,
  TextField,
  InputAdornment,
  Grid,
  Card,
  CardContent,
  CardMedia,
  Button,
  Chip,
  Select,
  MenuItem,
  FormControl,
  Stack,
  Pagination,
  Slider,
  IconButton,
  CircularProgress,
} from "@mui/material";

import SearchIcon from "@mui/icons-material/Search";
import ShoppingBagOutlinedIcon from "@mui/icons-material/ShoppingBagOutlined";
import FavoriteBorderIcon from "@mui/icons-material/FavoriteBorder";
import FavoriteIcon from "@mui/icons-material/Favorite";
import ArrowForwardIcon from "@mui/icons-material/ArrowForward";
import RestartAltIcon from "@mui/icons-material/RestartAlt";
import LocalFloristOutlinedIcon from "@mui/icons-material/LocalFloristOutlined";
import ShoppingCartOutlinedIcon from "@mui/icons-material/ShoppingCartOutlined";

import { getAllProducts } from "../../../services/ApiService";
import honey from "../../../asserts/home/product2.jpg";

const GOLD = "#efcc00";
const DARK = "#292a22";
const CREAM = "#faf8f2";

export default function ProductsList({ onAddToCart, onViewProduct }) {
  const [products, setProducts] = useState([]);
  const [search, setSearch] = useState("");
  const [category, setCategory] = useState("ALL");
  const [sortBy, setSortBy] = useState("name");
  const [priceRange, setPriceRange] = useState([0, 500]);
  const [page, setPage] = useState(1);
  const [favorites, setFavorites] = useState([]);
  const [loading, setLoading] = useState(true);

  const rowsPerPage = 12;

  useEffect(() => {
    const loadProducts = async () => {
      try {
        const response = await getAllProducts();
        setProducts(response.data || []);
      } catch (error) {
        console.error("Could not load products:", error);
      } finally {
        setLoading(false);
      }
    };

    loadProducts();
  }, []);

  const categories = useMemo(() => {
    return [
      ...new Set(
        products.map((product) => product.category?.name).filter(Boolean),
      ),
    ];
  }, [products]);

  const filteredProducts = useMemo(() => {
    return products
      .filter((product) => {
        const value = search.toLowerCase();

        const matchesSearch =
          product.name?.toLowerCase().includes(value) ||
          product.brandName?.toLowerCase().includes(value);

        const matchesCategory =
          category === "ALL" || product.category?.name === category;

        const matchesPrice =
          Number(product.price) >= priceRange[0] &&
          Number(product.price) <= priceRange[1];

        const available =
          product.active === true && Number(product.stockQuantity) > 0;

        return matchesSearch && matchesCategory && matchesPrice && available;
      })
      .sort((a, b) => {
        if (sortBy === "priceAsc") {
          return Number(a.price) - Number(b.price);
        }

        if (sortBy === "priceDesc") {
          return Number(b.price) - Number(a.price);
        }

        return (a.name || "").localeCompare(b.name || "");
      });
  }, [products, search, category, priceRange, sortBy]);

  const paginatedProducts = filteredProducts.slice(
    (page - 1) * rowsPerPage,
    page * rowsPerPage,
  );

  const resetFilters = () => {
    setSearch("");
    setCategory("ALL");
    setSortBy("name");
    setPriceRange([0, 500]);
    setPage(1);
  };

  const getProductImage = (product) => {
    const image = product.productImage || product.image;

    if (!image) return honey;

    // Already formatted as a data URL
    if (image.startsWith("data:")) return image;

    const imageType =
      product.productImageType || product.imageType || "image/png";

    return `data:${imageType};base64,${image}`;
  };

  const toggleFavorite = (id) => {
    setFavorites((prev) =>
      prev.includes(id) ? prev.filter((item) => item !== id) : [...prev, id],
    );
  };

  const handleAddToCart = (product) => {
    if (onAddToCart) onAddToCart(product);
  };

  const handleViewProduct = (product) => {
    if (onViewProduct) onViewProduct(product);
  };

  return (
    <Box sx={{ bgcolor: "#fff", minHeight: "100vh", pb: 4 }}>
      <Container maxWidth="xl" sx={{ pt: 2 }}>
        {/* COMPACT HERO */}
        <Box
          sx={{
            position: "relative",
            overflow: "hidden",
            borderRadius: 2.5,
            bgcolor: CREAM,
            px: { xs: 2.5, md: 4 },
            py: { xs: 2.5, md: 3 },
            mb: 3,
          }}
        >
          <Grid container alignItems="center" spacing={1}>
            <Grid item xs={12} md={9}>
              <Stack direction="row" spacing={0.8} alignItems="center" mb={1}>
                <LocalFloristOutlinedIcon sx={{ color: GOLD, fontSize: 18 }} />
                <Typography
                  fontSize={10}
                  fontWeight={700}
                  letterSpacing={1.5}
                  color={GOLD}
                >
                  NATURAL • LOCAL • AUTHENTIC
                </Typography>
              </Stack>

              <Typography
                sx={{
                  fontSize: { xs: 25, md: 32 },
                  fontWeight: 800,
                  color: DARK,
                  lineHeight: 1.15,
                  mb: 1,
                }}
              >
                Discover the goodness of nature.
              </Typography>

              <Typography
                sx={{
                  color: "#77776d",
                  fontSize: 12,
                  mb: 1.5,
                }}
              >
                Explore authentic honey and natural bee products from local
                beekeepers.
              </Typography>

              <Button
                size="small"
                variant="contained"
                endIcon={<ArrowForwardIcon sx={{ fontSize: 15 }} />}
                onClick={() =>
                  document
                    .getElementById("marketplace-products")
                    ?.scrollIntoView({ behavior: "smooth" })
                }
                sx={{
                  bgcolor: GOLD,
                  color: "#fff",
                  px: 2,
                  py: 0.6,
                  borderRadius: 1.5,
                  fontSize: 11,
                  textTransform: "none",
                  fontWeight: 700,
                  boxShadow: "none",
                  "&:hover": { bgcolor: "#bca003" },
                }}
              >
                Explore products
              </Button>
            </Grid>

            <Grid item xs={12} md={3}>
              <Box
                sx={{
                  display: { xs: "none", md: "flex" },
                  justifyContent: "center",
                  alignItems: "center",
                }}
              >
                <Typography sx={{ fontSize: 75 }}>🍯</Typography>
              </Box>
            </Grid>
          </Grid>
        </Box>

        {/* SECTION TITLE */}
        <Box id="marketplace-products" mb={2}>
          <Stack
            direction="row"
            justifyContent="space-between"
            alignItems="center"
          >
            <Box>
              <Typography
                sx={{
                  color: GOLD,
                  fontSize: 9,
                  fontWeight: 800,
                  letterSpacing: 1.5,
                }}
              >
                OUR COLLECTION
              </Typography>

              <Typography
                sx={{
                  fontSize: 22,
                  fontWeight: 800,
                  color: DARK,
                }}
              >
                Explore our products
              </Typography>

              <Typography color="text.secondary" fontSize={11}>
                Find your favourite natural products.
              </Typography>
            </Box>

            <Chip
              size="small"
              icon={<ShoppingBagOutlinedIcon sx={{ fontSize: 14 }} />}
              label={`${filteredProducts.length} products`}
              sx={{
                height: 25,
                bgcolor: "#f5f2e9",
                color: DARK,
                fontSize: 10,
                fontWeight: 600,
              }}
            />
          </Stack>
        </Box>

        {/* COMPACT FILTERS */}
        <Box
          sx={{
            bgcolor: "#fff",
            border: "1px solid #eeeae1",
            borderRadius: 2,
            p: 1.5,
            mb: 2.5,
          }}
        >
          <Grid container spacing={1.5} alignItems="center">
            <Grid item xs={12} sm={6} md={4}>
              <TextField
                fullWidth
                size="small"
                placeholder="Search products..."
                value={search}
                onChange={(e) => {
                  setSearch(e.target.value);
                  setPage(1);
                }}
                sx={{
                  "& .MuiOutlinedInput-root": {
                    borderRadius: 1.5,
                    bgcolor: "#fafafa",
                    fontSize: 11,
                    height: 36,
                  },
                }}
                InputProps={{
                  startAdornment: (
                    <InputAdornment position="start">
                      <SearchIcon sx={{ color: GOLD, fontSize: 17 }} />
                    </InputAdornment>
                  ),
                }}
              />
            </Grid>

            <Grid item xs={6} sm={3} md={2.5}>
              <FormControl fullWidth size="small">
                <Select
                  value={category}
                  onChange={(e) => {
                    setCategory(e.target.value);
                    setPage(1);
                  }}
                  sx={{
                    borderRadius: 1.5,
                    fontSize: 11,
                    height: 36,
                  }}
                >
                  <MenuItem value="ALL">All categories</MenuItem>
                  {categories.map((item) => (
                    <MenuItem key={item} value={item}>
                      {item}
                    </MenuItem>
                  ))}
                </Select>
              </FormControl>
            </Grid>

            <Grid item xs={6} sm={3} md={2.5}>
              <FormControl fullWidth size="small">
                <Select
                  value={sortBy}
                  onChange={(e) => setSortBy(e.target.value)}
                  sx={{
                    borderRadius: 1.5,
                    fontSize: 11,
                    height: 36,
                  }}
                >
                  <MenuItem value="name">Name</MenuItem>
                  <MenuItem value="priceAsc">Price: Low to High</MenuItem>
                  <MenuItem value="priceDesc">Price: High to Low</MenuItem>
                </Select>
              </FormControl>
            </Grid>

            <Grid item xs={8} sm={8} md={2}>
              <Typography fontSize={10} fontWeight={700} color={DARK}>
                Price: {priceRange[0]} – {priceRange[1]} RON
              </Typography>

              <Slider
                size="small"
                value={priceRange}
                onChange={(_, value) => {
                  setPriceRange(value);
                  setPage(1);
                }}
                min={0}
                max={500}
                step={5}
                sx={{ color: GOLD, py: 0, mt: 0.3 }}
              />
            </Grid>

            <Grid item xs={4} sm={4} md={1}>
              <Button
                fullWidth
                size="small"
                startIcon={<RestartAltIcon sx={{ fontSize: 14 }} />}
                onClick={resetFilters}
                sx={{
                  color: GOLD,
                  textTransform: "none",
                  fontSize: 10,
                  minWidth: 0,
                }}
              >
                Reset
              </Button>
            </Grid>
          </Grid>
        </Box>

        {/* PRODUCTS */}
        {loading ? (
          <Box display="flex" justifyContent="center" py={6}>
            <CircularProgress size={28} sx={{ color: GOLD }} />
          </Box>
        ) : (
          <>
            {paginatedProducts.length === 0 ? (
              <Box
                textAlign="center"
                py={5}
                sx={{ bgcolor: CREAM, borderRadius: 2 }}
              >
                <Typography fontSize={32}>🍯</Typography>
                <Typography fontSize={16} fontWeight={700} color={DARK}>
                  No products found
                </Typography>
                <Typography color="text.secondary" fontSize={11}>
                  Try changing your search or filters.
                </Typography>
                <Button
                  size="small"
                  onClick={resetFilters}
                  sx={{ mt: 1, color: GOLD, fontSize: 11 }}
                >
                  Clear filters
                </Button>
              </Box>
            ) : (
              <Grid container spacing={1.5}>
                {paginatedProducts.map((product) => (
                  <Grid item xs={6} sm={4} md={3} lg={2} key={product.id}>
                    <Card
                      sx={{
                        height: "100%",
                        borderRadius: 2,
                        overflow: "hidden",
                        bgcolor: "#fff",
                        border: "1px solid #f0eee8",
                        boxShadow: "0 2px 8px rgba(40,40,30,0.04)",
                        transition: "all 0.2s ease",
                        "&:hover": {
                          transform: "translateY(-3px)",
                          boxShadow: "0 6px 16px rgba(40,40,30,0.10)",
                        },
                      }}
                    >
                      {/* IMAGE */}
                      <Box sx={{ position: "relative", overflow: "hidden" }}>
                        <CardMedia
                          component="img"
                          image={getProductImage(product)}
                          alt={product.name}
                          onClick={() => handleViewProduct(product)}
                          onError={(event) => {
                            event.currentTarget.onerror = null;
                            event.currentTarget.src = honey;
                          }}
                          sx={{
                            height: { xs: 105, sm: 120, md: 130 },
                            width: "100%",
                            objectFit: "cover",
                            cursor: "pointer",
                          }}
                        />

                        <Chip
                          label={product.category?.name || "Natural product"}
                          size="small"
                          sx={{
                            position: "absolute",
                            top: 6,
                            left: 6,
                            height: 18,
                            bgcolor: GOLD,
                            color: "black",
                            fontWeight: 700,
                            fontSize: 8,
                            "& .MuiChip-label": { px: 0.8 },
                          }}
                        />

                        <IconButton
                          size="small"
                          onClick={() => toggleFavorite(product.id)}
                          sx={{
                            position: "absolute",
                            top: 5,
                            right: 5,
                            width: 25,
                            height: 25,
                            bgcolor: "#ffffffed",
                            "&:hover": { bgcolor: "#fff" },
                          }}
                        >
                          {favorites.includes(product.id) ? (
                            <FavoriteIcon
                              sx={{ color: "#c45a55", fontSize: 15 }}
                            />
                          ) : (
                            <FavoriteBorderIcon
                              sx={{ color: DARK, fontSize: 15 }}
                            />
                          )}
                        </IconButton>
                      </Box>

                      {/* DETAILS */}
                      <CardContent
                        sx={{
                          p: 1.2,
                          "&:last-child": { pb: 1.2 },
                        }}
                      >
                        <Box
                          sx={{
                            display: "flex",
                            flexDirection: "column",
                            gap: 0.35,
                          }}
                        >
                          {/* Brand */}
                          <Typography
                            noWrap
                            sx={{
                              fontFamily: "'Playfair Display', Georgia, serif",
                              fontSize: 11,
                              fontWeight: 600,
                              fontStyle: "italic",
                              color: "#858585",
                              letterSpacing: 0.25,
                              lineHeight: 1.4,
                            }}
                          >
                            {product.brandName || "BeeMarket"}
                          </Typography>

                          {/* Product name */}
                          <Typography
                            onClick={() => handleViewProduct(product)}
                            sx={{
                              fontSize: 13,
                              fontWeight: 700,
                              color: "#292929",
                              cursor: "pointer",
                              minHeight: 30,
                              lineHeight: 1.3,
                              display: "-webkit-box",
                              WebkitLineClamp: 2,
                              WebkitBoxOrient: "vertical",
                              overflow: "hidden",
                              transition: "color 0.2s ease",
                              "&:hover": { color: GOLD },
                            }}
                          >
                            {product.name}
                          </Typography>

                          {/* Origin and weight */}
                          <Typography
                            noWrap
                            sx={{
                              fontSize: 10,
                              fontWeight: 400,
                              color: "#858585",
                              letterSpacing: 0.25,
                              lineHeight: 1.4,
                            }}
                          >
                            {product.origin || "Romania"}
                            {product.weightInGrams
                              ? `  ·  ${product.weightInGrams} g`
                              : ""}
                          </Typography>
                        </Box>

                        <Box
                          sx={{
                            borderTop: "1px solid #f0eee8",
                            mt: 1,
                            pt: 0.8,
                          }}
                        >
                          <Stack
                            direction="row"
                            justifyContent="space-between"
                            alignItems="center"
                            mb={0.8}
                          >
                            <Typography
                              fontSize={15}
                              fontWeight={800}
                              color={GOLD}
                            >
                              {Number(product.price).toFixed(2)} RON
                            </Typography>

                            <Chip
                              size="small"
                              label="In stock"
                              sx={{
                                height: 17,
                                bgcolor: "#edf3e9",
                                color: "#62794f",
                                fontSize: 8,
                                fontWeight: 700,
                                "& .MuiChip-label": { px: 0.6 },
                              }}
                            />
                          </Stack>

                          <Button
                            fullWidth
                            size="small"
                            variant="contained"
                            startIcon={
                              <ShoppingCartOutlinedIcon
                                sx={{ fontSize: "13px !important" }}
                              />
                            }
                            onClick={() => handleAddToCart(product)}
                            sx={{
                              bgcolor: DARK,
                              color: "#fff",
                              borderRadius: 1.2,
                              py: 0.5,
                              fontSize: 10,
                              textTransform: "none",
                              fontWeight: 650,
                              boxShadow: "none",
                              "&:hover": {
                                bgcolor: GOLD,
                                boxShadow: "none",
                              },
                            }}
                          >
                            Add to cart
                          </Button>

                          <Button
                            fullWidth
                            size="small"
                            onClick={() => handleViewProduct(product)}
                            sx={{
                              mt: 0.2,
                              py: 0.2,
                              color: GOLD,
                              textTransform: "none",
                              fontSize: 10,
                              minHeight: 24,
                              fontWeight: 650,
                            }}
                          >
                            View details
                          </Button>
                        </Box>
                      </CardContent>
                    </Card>
                  </Grid>
                ))}
              </Grid>
            )}
          </>
        )}

        {/* PAGINATION */}
        {!loading && filteredProducts.length > rowsPerPage && (
          <Stack alignItems="center" mt={3}>
            <Pagination
              count={Math.ceil(filteredProducts.length / rowsPerPage)}
              page={page}
              onChange={(_, value) => setPage(value)}
              size="small"
              sx={{
                "& .MuiPaginationItem-root.Mui-selected": {
                  bgcolor: GOLD,
                  color: "#fff",
                  "&:hover": { bgcolor: "#a87519" },
                },
              }}
            />
          </Stack>
        )}
      </Container>
    </Box>
  );
}
