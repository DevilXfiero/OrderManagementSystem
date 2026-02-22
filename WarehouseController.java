package com.OrderManagementSystem;

import java.util.List;

public class WarehouseController {

    List<Warehouse> warehouseList;
    WarehouseSelectionStrategy warehouseSelectionStrategy;

    public WarehouseController(List<Warehouse> warehouseList) {
        this.warehouseList = warehouseList;
        this.warehouseSelectionStrategy = new NearestWarehouseSelectStrategy();
    }

    public void addWarehouse(Warehouse warehouse) { 
        warehouseList.add(warehouse);
    }


    public void deleteWarehouse(Warehouse warehouse) {
        warehouseList.remove(warehouse);
    }

    public Warehouse selectWarehouse() {
       return warehouseSelectionStrategy.getWarehouse(warehouseList);
    }



    
    
}
