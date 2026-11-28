package org.example.pc.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "rpm_java_warehouses")
public class WarehouseModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_warehouse")
    private Long idWarehouse;

    @NotBlank(message = "Название склада не может быть пустым")
    @Size(min = 2, max = 100, message = "Название должно быть от 2 до 100 символов")
    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @NotBlank(message = "Адрес не может быть пустым")
    @Size(max = 255, message = "Адрес не может превышать 255 символов")
    @Column(nullable = false, length = 255)
    private String address;

    @OneToMany(mappedBy = "warehouse", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<WarehouseStockModel> stocks = new ArrayList<>();

    public WarehouseModel() {}

    public WarehouseModel(Long idWarehouse, String name, String address) {
        this.idWarehouse = idWarehouse;
        this.name = name;
        this.address = address;
    }

    public Long getIdWarehouse() { return idWarehouse; }
    public void setIdWarehouse(Long idWarehouse) { this.idWarehouse = idWarehouse; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public List<WarehouseStockModel> getStocks() { return stocks; }
    public void setStocks(List<WarehouseStockModel> stocks) { this.stocks = stocks; }
}