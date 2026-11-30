import React from "react";
import Table from "../../../Table/Table.js";
import { useState, useEffect } from "react";
import {
  formatProducts,
  headProductsCells,
  productsTitle,
  productsSearch,
} from "../../../../utils/IConstants.js";

import {
  getAllProducts,
  deleteProductById,
} from "../../../../services/ApiService.js";

const ProductsTable = () => {
  const [products, setProducts] = useState([]);

  const getProducts = async () => {
    try {
      const response = await getAllProducts();

      console.log("API response products:", response.data);

      const products = Array.isArray(response.data)
        ? response.data
        : response.data?.products || [];

      return formatProducts(products);
    } catch (error) {
      console.error("Error fetching products:", error);
      return [];
    }
  };

  useEffect(() => {
    const fetchProducts = async () => {
      const data = await getProducts();

      console.log("Formatted products:", data);

      setProducts(Array.isArray(data) ? data : []);
    };

    fetchProducts();
  }, []);

  const handleDeleteProduct = async (productIds) => {
    try {
      await Promise.all(productIds.map((id) => deleteProductById(id)));

      setProducts((prevProducts) =>
        prevProducts.filter((product) => !productIds.includes(product.id)),
      );
    } catch (error) {
      console.error("Error deleting products:", error);
    }
  };
  return (
    <Table
      tableData={products}
      onDeleteRow={handleDeleteProduct}
      headCells={headProductsCells}
      title={productsTitle}
      searchField={productsSearch}
    />
  );
};

export default ProductsTable;
