package com.bbu.bbu_payment_api.Controller;

import com.bbu.bbu_payment_api.Configure.ApiResponse;
import com.bbu.bbu_payment_api.Entity.Degrees;
import com.bbu.bbu_payment_api.Service.DegreeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("api/bbu/app-pay/v1/degree")
@Tag(name = "Degrees Controller", description = "Degrees API endpoints")
@SecurityRequirement(name = "bearerAuth")
public class DegreeController {
    private final DegreeService service;

    public DegreeController(DegreeService service) {
        this.service = service;
    }

    @GetMapping()
    @Operation(summary = "Get all degree", description = "Returns a list of degree")
    public ResponseEntity<?> getAll() {
        Object data = service.getAllDegrees();
        return ResponseEntity.ok(new ApiResponse(
                data,
                "200",
                "Succeeded"
        ));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get all degree", description = "Returns a list of degree")
    public ResponseEntity<?> getById(@PathVariable int id) {
        Object data = service.getDegree(id);
        if (data == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse(
                    null,
                    "404",
                    "Not Found"
            ));
        }
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse(
                data,
                "200",
                "Succeeded"
        ));
    }

    @PostMapping
    @Operation(summary = "Save degrees", description = "Creates a new degrees")
    public ResponseEntity<?> saveDegree(@RequestBody Degrees degrees) {
        if (degrees.getDegreeName() == null || degrees.getDegreeName().isBlank()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(
                    null,
                    "400",
                    "Degrees name required"
            ));
        }

        Object data = service.saveDegree(degrees);
        return ResponseEntity.ok(new ApiResponse(
                data,
                "200",
                "Succeeded"
        ));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Partial update degrees", description = "Updates all fields of a degrees")
    public ResponseEntity<?> UpdateDegree(@PathVariable int id, @RequestBody Degrees degrees) {
        Optional<Degrees> existingOpt = service.getDegree(id);
        if (existingOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse(
                    null,
                    "404",
                    "Not Found"
            ));
        }
        degrees.setDegreeId(id);
        Degrees updated = service.saveDegree(degrees);
        return ResponseEntity.ok(new ApiResponse(
                updated,
                "200",
                "Succeeded"
        ));
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Partial update degrees", description = "Updates specific fields of a degrees")
    public ResponseEntity<?> partialUpdateDegree(@PathVariable int id, @RequestBody Degrees degrees) {
        Optional<Degrees> existingOpt = service.getDegree(id);
        if (existingOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse(
                    null,
                    "404",
                    "Not Found"
            ));
        }

        Degrees existing = existingOpt.get();

        // Example: only update name if provided
        if (degrees.getDegreeName() != null && !degrees.getDegreeName().isBlank()) {
            existing.setDegreeName(degrees.getDegreeName());
        }

        Degrees updated = service.saveDegree(existing);
        return ResponseEntity.ok(new ApiResponse(
                updated,
                "200",
                "Succeeded"
        ));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete degree", description = "Deletes an existing degree by ID")
    public ResponseEntity<?> deleteDegree(@PathVariable int id) {
        Optional<Degrees> existing = service.getDegree(id);

        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse(
                    null,
                    "404",
                    "Not Found"
            ));
        }
        service.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse(
                null,
                "200",
                "Succeeded"
        ));
    }
}
