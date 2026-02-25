package org.apache.airavata.admin_api_server.controller;

import org.apache.airavata.admin_api_server.entity.ComputeResource;
import org.apache.airavata.admin_api_server.repository.ComputeResourceRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/compute-resources")
public class ComputeResourceController {

    private final ComputeResourceRepository repository;

    public ComputeResourceController(ComputeResourceRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<List<ComputeResource>> getAll() {
        List<ComputeResource> list = repository.findAll();
        return ResponseEntity.ok(list);
    }

    //  Get compute resource by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Optional<ComputeResource> resource = repository.findById(id);

        if (resource.isPresent()) {
            return ResponseEntity.ok(resource.get());
        } else {
            return ResponseEntity
                    .status(404)
                    .body("Compute Resource not found with id: " + id);
        }
    }

    //  Create new compute resource
    @PostMapping
    public ResponseEntity<ComputeResource> create(
            @RequestBody ComputeResource computeResource) {

        ComputeResource saved = repository.save(computeResource);
        return ResponseEntity.status(201).body(saved);
    }

    //  Update compute resource
    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestBody ComputeResource updatedResource) {

        Optional<ComputeResource> existing = repository.findById(id);

        if (existing.isPresent()) {

            ComputeResource resource = existing.get();

            resource.setName(updatedResource.getName());
            resource.setHost(updatedResource.getHost());

            ComputeResource saved = repository.save(resource);

            return ResponseEntity.ok(saved);

        } else {
            return ResponseEntity
                    .status(404)
                    .body("Compute Resource not found with id: " + id);
        }
    }

    //  Delete compute resource
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {

        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.ok("Deleted successfully");
        } else {
            return ResponseEntity
                    .status(404)
                    .body("Compute Resource not found with id: " + id);
        }
    }
}