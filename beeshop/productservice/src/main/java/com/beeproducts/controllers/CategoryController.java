package com.beeproducts.controllers;

import com.beeproducts.exceptions.types.DataNotFoundException;
import com.beeproducts.exceptions.types.InvalidParamException;
import com.beeproducts.model.jpa.Category;
import com.beeproducts.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.apache.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping(value = "/categories")
public class CategoryController {

    private static final Logger logger = Logger.getLogger(CategoryController.class);

    private CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    /**
     * CREATE Category
     * @param category
     * @return
     */
    @PostMapping(value = "/create")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE
            ))
    @Operation(
            summary="Create Category", // heading for the API METHOD
            description = "This  API is used to create a new category."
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
    public ResponseEntity<Category> createCategory(@RequestBody Category category) {
        logger.debug("CategoryController.createCategory(): {}");
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(categoryService.createCategory(category));
        }catch (Exception ex){
            logger.error("CategoryController.createCategory(): {}, "+ ex.getMessage());
            throw ex;
        }
    }

    /**
     * READ: Get all categories
     *
     * @return
     */
    @GetMapping(value = "/all")
    @Operation(
            summary="Get all categories", // heading for the API METHOD
            description = "This  API is used to get all categories"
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
    public ResponseEntity<Iterable<Category>> getAllCategories() {
        logger.debug("CategoryController.getAllCategories(): {}");
        try {
            return ResponseEntity.status(HttpStatus.OK).body(categoryService.findAll());
        }catch (Exception ex){
            logger.error("CategoryController.getAllCategories(): {}, "+ ex.getMessage());
            throw ex;
        }
    }

    /**
     * READ: Get by id
     * @param name
     * @return
     */
    @GetMapping
    @Operation(
            summary="Get Category by Name", // heading for the API METHOD
            description = "This  API is used to get category by name"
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
    public ResponseEntity<Category> getCategoryByName(@RequestParam(name="name") Optional<String> name) throws DataNotFoundException {
        logger.debug("CategoryController.getCategoryByName(): {}");
        try {
            if (!name.isPresent()) {
                throw new InvalidParamException("name", null);
            }
            return ResponseEntity.status(HttpStatus.OK).body(categoryService.findByName(name.get()));
        }catch (Exception ex){
            logger.error("CategoryController.getCategoryByName(): {}, "+ ex.getMessage());
            throw ex;
        }
    }


    /**
     * UPDATE Category
     * @param updatedCategory
     * @return
     */
    @PutMapping(value = "/update")
    @Operation(
            summary="Update Category", // heading for the API METHOD
            description = "This  API is used to update category"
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
    public ResponseEntity<Category> updateCategory(@RequestBody Category updatedCategory) throws DataNotFoundException {
        logger.debug("CategoryController.updateCategory(): {}");
        try {
            return ResponseEntity.status(HttpStatus.OK).body(categoryService.updateCategory(updatedCategory));
        }catch (Exception ex){
            logger.error("CategoryController.updateCategory(): {}, "+ ex.getMessage());
            throw ex;
        }
    }

    /**
     * DELETE Category by Id
     * @param id
     * @return
     */
    @DeleteMapping(value = "/delete")
    @Operation(
            summary="Delete Category", // heading for the API METHOD
            description = "This  API is used to delete a category"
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
    public ResponseEntity<String> deleteCategory(@RequestParam(name="id") Optional<Integer> id) throws DataNotFoundException {
        logger.debug("CategoryController.deleteCategory(): {}");
        try {
            if (!id.isPresent()) {
                throw new InvalidParamException("id", null);
            }
            categoryService.deleteCategoryById(id.get());
            return ResponseEntity.status(HttpStatus.OK).body("Category deleted successfully!");
        }catch (Exception ex){
            logger.error("CategoryController.deleteCategory(): {}, "+ ex.getMessage());
            throw ex;
        }
    }

    @DeleteMapping(value = "/delete-category")
    @Operation(
            summary="Delete Category by Name", // heading for the API METHOD
            description = "This  API is used to delete a category by name"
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
    public ResponseEntity<String> deleteCategoryByName(@RequestParam(name="name") Optional<String> name) throws DataNotFoundException {
        logger.debug("CategoryController.deleteCategoryByName(): {}");
        try {
            if (!name.isPresent()) {
                throw new InvalidParamException("name", null);
            }
            categoryService.deleteCategoryByName(name.get());
            return ResponseEntity.status(HttpStatus.OK).body("Category deleted successfully!");
        }catch (Exception ex){
            logger.error("CategoryController.deleteCategoryByName(): {}, "+ ex.getMessage());
            throw ex;
        }
    }

}

