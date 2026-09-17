package com.usermanagement.controller;

import com.usermanagement.model.jpa.Role;
import com.usermanagement.service.RoleService;
import com.usermanagement.exceptions.types.DataNotFoundException;
import com.usermanagement.exceptions.types.InvalidParamException;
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
@RequestMapping(value = "/roles")
public class RoleController {

    private static final Logger logger = Logger.getLogger(RoleController.class);

    private RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    /**
     * CREATE Role
     * @param role
     * @return
     */
    @PostMapping(value = "/create")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE
            ))
    @Operation(
            summary="Create Role", // heading for the API METHOD
            description = "This  API is used to create a new role."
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
    public ResponseEntity<Role> createRole(@RequestBody Role role) {
        logger.debug("RoleController.createRole(): {}");
        try {
        return ResponseEntity.status(HttpStatus.CREATED).body(roleService.createRole(role));
        }catch (Exception ex){
            logger.error("RoleController.createRole(): {}, "+ ex.getMessage());
            throw ex;
        }
    }

    /**
     * READ: Get all roles
     *
     * @return
     */
    @GetMapping(value = "/all")
    @Operation(
            summary="Get all role", // heading for the API METHOD
            description = "This  API is used to get all roles"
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
    public ResponseEntity<Iterable<Role>> getAllRoles() {
        logger.debug("RoleController.getAllRoles(): {}");
        try {
        return ResponseEntity.status(HttpStatus.OK).body(roleService.findAll());
        }catch (Exception ex){
            logger.error("RoleController.getAllRoles(): {}, "+ ex.getMessage());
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
            summary="Get Role by Name", // heading for the API METHOD
            description = "This  API is used to get role by name"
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
    public ResponseEntity<Role> getRoleByName(@RequestParam(name="name") Optional<String> name) throws DataNotFoundException {
        logger.debug("RoleController.getRoleByName(): {}");
        try {
            if (!name.isPresent()) {
                throw new InvalidParamException("name", null);
            }
        return ResponseEntity.status(HttpStatus.OK).body(roleService.findByName(name.get()));
        }catch (Exception ex){
            logger.error("RoleController.getRoleByName(): {}, "+ ex.getMessage());
            throw ex;
        }
    }


    /**
     * UPDATE Role
     * @param updatedRole
     * @return
     */
    @PutMapping(value = "/update")
    @Operation(
            summary="Update Role", // heading for the API METHOD
            description = "This  API is used to update role"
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
    public ResponseEntity<Role> updateRole(@RequestBody Role updatedRole) throws DataNotFoundException {
        logger.debug("RoleController.updateRole(): {}");
        try {
        return ResponseEntity.status(HttpStatus.OK).body(roleService.updateRole(updatedRole));
        }catch (Exception ex){
            logger.error("RoleController.updateRole(): {}, "+ ex.getMessage());
            throw ex;
        }
        }

    /**
     * DELETE Role by Id
     * @param id
     * @return
     */
    @DeleteMapping(value = "/delete")
    @Operation(
            summary="Delete Role", // heading for the API METHOD
            description = "This  API is used to delete a role"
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
    public ResponseEntity<String> deleteRole(@RequestParam(name="id") Optional<Integer> id) throws DataNotFoundException {
        logger.debug("RoleController.deleteRole(): {}");
        try {
            if (!id.isPresent()) {
                throw new InvalidParamException("id", null);
            }
        roleService.deleteRoleById(id.get());
        return ResponseEntity.status(HttpStatus.OK).body("Role deleted successfully!");
        }catch (Exception ex){
            logger.error("RoleController.deleteRole(): {}, "+ ex.getMessage());
            throw ex;
        }
    }

    @DeleteMapping(value = "/delete-role")
    @Operation(
            summary="Delete Role by Name", // heading for the API METHOD
            description = "This  API is used to delete a role by name"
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
    public ResponseEntity<String> deleteRoleByName(@RequestParam(name="name") Optional<String> name) throws DataNotFoundException {
        logger.debug("RoleController.deleteRoleByName(): {}");
        try {
            if (!name.isPresent()) {
                throw new InvalidParamException("name", null);
            }
            roleService.deleteRoleByName(name.get());
            return ResponseEntity.status(HttpStatus.OK).body("Role deleted successfully!");
        }catch (Exception ex){
            logger.error("RoleController.deleteRoleByName(): {}, "+ ex.getMessage());
            throw ex;
        }
    }

}
