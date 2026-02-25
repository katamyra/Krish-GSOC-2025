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

    // ✅ Get all compute resources
    @GetMapping
    public ResponseEntity<List<ComputeResource>> getAll() {
        return ResponseEntity.ok(repository.findAll());
    }

    // ✅ Get compute resource by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Optional<ComputeResource> resource = repository.findById(id);

        if (resource.isPresent()) {
            return ResponseEntity.ok(resource.get());
        } else {
            return ResponseEntity.status(404)
                    .body("Compute Resource not found with id: " + id);
        }
    }

    // ✅ Create new compute resource
    @PostMapping
    public ResponseEntity<ComputeResource> create(
            @RequestBody ComputeResource computeResource) {

        ComputeResource saved = repository.save(computeResource);
        return ResponseEntity.status(201).body(saved);
    }

    // ✅ Update compute resource
    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestBody ComputeResource updatedResource) {

        Optional<ComputeResource> optional = repository.findById(id);

        if (optional.isPresent()) {

            ComputeResource existing = optional.get();

            existing.setName(updatedResource.getName());
            existing.setCompute(updatedResource.getCompute());
            existing.setComputeType(updatedResource.getComputeType());
            existing.setStatus(updatedResource.getStatus());
            existing.setDescription(updatedResource.getDescription());
            existing.setSchedulerType(updatedResource.getSchedulerType());
            existing.setDataMovementProtocol(updatedResource.getDataMovementProtocol());
            existing.setQueues(updatedResource.getQueues());

            ComputeResource saved = repository.save(existing);

            return ResponseEntity.ok(saved);

        } else {
            return ResponseEntity.status(404)
                    .body("Compute Resource not found with id: " + id);
        }
    }

    // ✅ Delete compute resource
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {

        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.ok("Deleted successfully");
        } else {
            return ResponseEntity.status(404)
                    .body("Compute Resource not found with id: " + id);
        }
    }
}