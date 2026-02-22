package com.OrderManagementSystem;

public interface WarehouseSelectionStrategy {
    Warehouse getWarehouse(List<Warehouse> warehouseList);
}
