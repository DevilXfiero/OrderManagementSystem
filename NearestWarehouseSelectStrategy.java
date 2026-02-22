package com.OrderManagementSystem;

import java.util.List;

public class NearestWarehouseSelectStrategy implements WarehouseSelectionStrategy {

    @Override
    public Warehouse getWarehouse(List<Warehouse> warehouseList) {
       return warehouseList.get(0);
    }

    

    

}
