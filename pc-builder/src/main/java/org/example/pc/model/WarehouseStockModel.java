package org.example.pc.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "rpm_java_warehouse_stocks")
public class WarehouseStockModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_warehouse_stock")
    private Long idWarehouseStock;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_id", referencedColumnName = "id_warehouse")
    private WarehouseModel warehouse;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", referencedColumnName = "id_product")
    private ProductModel product;

    @PositiveOrZero(message = "Количество не может быть отрицательным")
    @Column(nullable = false)
    private int quantity;

    @Transient
    private String warehouseName;

    @Transient
    private String productName;

    public WarehouseStockModel() {}

    public WarehouseStockModel(Long idWarehouseStock, WarehouseModel warehouse,
                               ProductModel product, int quantity) {
        this.idWarehouseStock = idWarehouseStock;
        this.warehouse = warehouse;
        this.product = product;
        this.quantity = quantity;
    }

    public Long getIdWarehouseStock() { return idWarehouseStock; }
    public void setIdWarehouseStock(Long idWarehouseStock) { this.idWarehouseStock = idWarehouseStock; }
    public WarehouseModel getWarehouse() { return warehouse; }
    public void setWarehouse(WarehouseModel warehouse) { this.warehouse = warehouse; }
    public ProductModel getProduct() { return product; }
    public void setProduct(ProductModel product) { this.product = product; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getWarehouseName() {
        if (warehouse != null) return warehouse.getName();
        return warehouseName;
    }
    public void setWarehouseName(String warehouseName) { this.warehouseName = warehouseName; }
    public String getProductName() {
        if (product != null) return product.getName();
        return productName;
    }
    public void setProductName(String productName) { this.productName = productName; }
}