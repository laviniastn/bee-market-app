package com.beemarket.controllers;


import com.beemarket.exceptions.types.DataNotFoundException;
import com.beemarket.exceptions.types.InvalidParamException;
import com.beemarket.model.jpa.Product;
import com.beemarket.model.jpa.ProductRequest;
import com.beemarket.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping(value = "/products")
public class ProductController {

    private static final Logger logger = Logger.getLogger(ProductController.class);

    private ProductService productService;

    public ProductController(ProductService productService) {
        logger.setLevel(Level.DEBUG);
        this.productService = productService;
    }

    /**
     * CREATE Product endpoint
     * @param productRequest
     * @return
     * @throws NoSuchAlgorithmException
     */
    @PostMapping(value = "/create")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE
            ))
    @Operation(
            summary="Create Product", // heading for the API METHOD
            description = "This  API is used to create a new product"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ok",
                    content = { @Content(mediaType = "application/json" )}),
            @ApiResponse(responseCode = "400", description = "Bad request",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "401", description = "Not authorized",
                    content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "404", description = "Not found",
                    content = { @Content(mediaType = "application/json")})
    })
    public ResponseEntity<Product> createProduct(@RequestBody ProductRequest productRequest) throws NoSuchAlgorithmException {
        logger.debug("ProductController.createProduct(): {}");
        try {

            return ResponseEntity.status(HttpStatus.CREATED).body(productService.createProductRequest(productRequest));
        }catch (Exception ex){
            logger.error("ProductController.createProduct(): {}, "+ ex.getMessage());
            throw ex;
        }
    }

    /**
     * READ: GET all products
     * @return
     */
    @GetMapping(value = "/all")
    @Operation(
            summary="Get all products", // heading for the API METHOD
            description = "This  API is used to get all products"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ok",
                    content = { @Content(mediaType = "application/json" )}),
            @ApiResponse(responseCode = "400", description = "Bad request",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "401", description = "Not authorized",
                    content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "404", description = "Not found",
                    content = { @Content(mediaType = "application/json")})
    })
    public ResponseEntity<List<Product>> getAllProducts() {
        logger.debug("ProductController.getAllProducts(): {}");
        try {
            return ResponseEntity.status(HttpStatus.OK).body(productService.findAll());
        }catch (Exception ex){
            logger.error("ProductController.getAllProducts(): {}, "+ ex.getMessage());
            throw ex;
        }
    }

    /**
     * READ: Get product by id
     * @param id
     * @return
     */
    @GetMapping
    @Operation(
            summary="Get product by id", // heading for the API METHOD
            description = "This  API is used to get product by id"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ok",
                    content = { @Content(mediaType = "application/json" )}),
            @ApiResponse(responseCode = "400", description = "Bad request",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "401", description = "Not authorized",
                    content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "404", description = "Not found",
                    content = { @Content(mediaType = "application/json")})
    })
    public ResponseEntity<Product> getProductById(@RequestParam(name="id",required = true) Optional<Integer> id) throws DataNotFoundException {
        logger.debug("ProductController.getProductById(): {}");
        try {

            if (!id.isPresent()) {
                throw new InvalidParamException("id", null);
            }
            return ResponseEntity.status(HttpStatus.OK).body(productService.findById(id.get()));
        }catch (Exception ex){
            logger.error("ProductController.getProductById(): {}, "+ ex.getMessage());
            throw ex;
        }
    }

    /**
     * UPDATE Product
     * @param updatedProduct
     * @return
     */
    @PutMapping(value = "/update")
    @Operation(
            summary="Update Product", // heading for the API METHOD
            description = "This  API is used to update a product"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ok",
                    content = { @Content(mediaType = "application/json" )}),
            @ApiResponse(responseCode = "400", description = "Bad request",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "401", description = "Not authorized",
                    content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "404", description = "Not found",
                    content = { @Content(mediaType = "application/json")})
    })
    public ResponseEntity<Product> updateProduct(@RequestBody ProductRequest updatedProduct) throws DataNotFoundException {
        logger.debug("ProductController.updateProduct(): {}");
        try {
            return ResponseEntity.status(HttpStatus.OK).body(productService.updateProductRequest( updatedProduct));
        }catch (Exception ex){
            logger.error("ProductController.updateProduct(): {}, "+ ex.getMessage());
            throw ex;
        }
    }

    /**
     * DELETE Product by Id
     * @param id
     * @return
     */
    @DeleteMapping(value = "/delete")
    @Operation(
            summary="Delete Product by Id", // heading for the API METHOD
            description = "This  API is used to delete Product by"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ok",
                    content = { @Content(mediaType = "application/json" )}),
            @ApiResponse(responseCode = "400", description = "Bad request",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "401", description = "Not authorized",
                    content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "404", description = "Not found",
                    content = { @Content(mediaType = "application/json")})
    })
    public ResponseEntity<String> deleteProduct(@RequestParam("id") Optional<Integer> id) throws DataNotFoundException {
        logger.debug("ProductController.deleteProduct(): {}");
        try {
            if (!id.isPresent()) {
                throw new InvalidParamException("id", null);
            }
            productService.deleteProductById(id.get());
            return ResponseEntity.status(HttpStatus.OK).body(null);
        }catch (Exception ex){
            logger.error("ProductController.deleteProduct(): {}, "+ ex.getMessage());
            throw ex;
        }
    }

    @DeleteMapping(value = "/delete-product")
    @Operation(
            summary="Delete Product by name", // heading for the API METHOD
            description = "This  API is used to delete product by name."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ok",
                    content = { @Content(mediaType = "application/json" )}),
            @ApiResponse(responseCode = "400", description = "Bad request",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "401", description = "Not authorized",
                    content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden",
                    content = { @Content(mediaType = "application/json")}),
            @ApiResponse(responseCode = "404", description = "Not found",
                    content = { @Content(mediaType = "application/json")})
    })
    public ResponseEntity<String> deleteProductByName(@RequestParam("name") Optional<String> name) throws DataNotFoundException {
        logger.debug("ProductController.deleteProductByName(): {}");
        try {
            if (!name.isPresent()) {
                throw new InvalidParamException("name", null);
            }
            productService.deleteProductByName(name.get());
            return ResponseEntity.status(HttpStatus.OK).body("Product deleted successfully!");
        }catch (Exception ex){
            logger.error("ProductController.deleteProductByEmail(): {}, "+ ex.getMessage());
            throw ex;
        }
    }

}

