package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.WarehouseRepo;

@Service
public class WarehouseServiceImpl implements WarehouseService {

    private final WarehouseRepo warehouseRepo;

    public WarehouseServiceImpl(WarehouseRepo warehouseRepo){
        this.warehouseRepo = warehouseRepo;
    }

    @Override
    public Warehouse addWarehouse(Warehouse warehouse) {
        return warehouseRepo.save(warehouse);
    }

    @Override
    public List<Warehouse> getAllWarehouses() {
        return warehouseRepo.findAll();
    }

    @Override
    public Warehouse getWarehouseById(Long id) {
        return warehouseRepo.findById(id).orElse(null);
    }

    @Override
    public Warehouse updateWarehouse(Long id, Warehouse warehouse) {
        Warehouse existing = warehouseRepo.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(warehouse.getName());
            existing.setLocation(warehouse.getLocation());
            return warehouseRepo.save(existing);
        }
        return null;
    }

    @Override
    public List<Warehouse> getWarehousesByLocation(String location) {
        return warehouseRepo.findByLocation(location);
    }

    @Override
    public Warehouse getByLocationAndName(String location, String name) {
        return warehouseRepo.findByLocationAndName(location, name);
    }
}
