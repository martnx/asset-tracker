package com.example.asset_tracker;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/assets")
@CrossOrigin(origins = "*")
public class AssetController {

    private final AssetRepository repository;

    public AssetController(AssetRepository repository) {
        this.repository = repository;
    }

    // 1. GET all assets
    @GetMapping
    public List<Asset> getAllAssets(@RequestParam(required = false) String search) {
        if (search != null && !search.isEmpty()) {

            return repository.findByNameContainingIgnoreCase(search);
        }
        return repository.findAll();
    }

    // 2. POST (Create) a new asset
    @PostMapping
    public Asset createAsset(@RequestBody Asset asset) {
        if (asset.getStatus() == null || asset.getStatus().isEmpty()) {
            asset.setStatus("AVAILABLE");
        }
        return repository.save(asset);
    }

    // 3. DELETE an asset by ID
    @DeleteMapping("/{id}")
    public void deleteAsset(@PathVariable Long id) {
        repository.deleteById(id);
    }

    // 4. PUT (Update) asset status
    @PutMapping("/{id}/status")
    public Asset updateStatus(@PathVariable Long id, @RequestParam String status) {
        Asset asset = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asset not found"));
        asset.setStatus(status);
        return repository.save(asset);
    }
}