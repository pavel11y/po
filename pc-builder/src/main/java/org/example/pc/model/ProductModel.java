package org.example.pc.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "rpm_java_products")
public class ProductModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_product")
    private Long idProduct;

    @NotBlank(message = "Название товара не может быть пустым")
    @Size(min = 2, max = 200, message = "Название должно быть от 2 до 200 символов")
    @Column(nullable = false, length = 200)
    private String name;

    @Size(max = 1000, message = "Описание не может превышать 1000 символов")
    @Column(length = 1000)
    private String description;

    @Positive(message = "Цена должна быть положительной")
    @DecimalMin(value = "0.01", message = "Минимальная цена 0.01")
    @Column(nullable = false)
    private double price;

    @Pattern(regexp = "^(http|https)://.*$|^$", message = "Некорректный URL изображения")
    @Column(name = "image_url", length = 500)
    private String imageUrl;

    @Enumerated(EnumType.STRING)
    @Column(name = "component_type")
    private ComponentType componentType;

    private String socket;

    @Column(name = "ram_type")
    private String ramType;

    @Column(name = "form_factor")
    private String formFactor;

    private Integer tdp;

    private Integer wattage;

    @Column(name = "supported_form_factors", length = 200)
    private String supportedFormFactors;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", referencedColumnName = "id_category")
    private CategoryModel category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supplier_id", referencedColumnName = "id_suppliers")
    private SupplierModel supplier;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ReviewModel> reviews = new ArrayList<>();

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<CartModel> cartItems = new ArrayList<>();

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<DiscountModel> discounts = new ArrayList<>();

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<OrderItemModel> orderItems = new ArrayList<>();

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<WarehouseStockModel> warehouseStocks = new ArrayList<>();

    @Transient
    private String categoryName;

    @Transient
    private String supplierName;

    public ProductModel() {}

    public ProductModel(Long idProduct, String name, String description, double price,
                        String imageUrl, CategoryModel category, SupplierModel supplier) {
        this.idProduct = idProduct;
        this.name = name;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.category = category;
        this.supplier = supplier;
    }

    public Long getIdProduct() { return idProduct; }
    public void setIdProduct(Long idProduct) { this.idProduct = idProduct; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public ComponentType getComponentType() { return componentType; }
    public void setComponentType(ComponentType componentType) { this.componentType = componentType; }
    public String getSocket() { return socket; }
    public void setSocket(String socket) { this.socket = socket; }
    public String getRamType() { return ramType; }
    public void setRamType(String ramType) { this.ramType = ramType; }
    public String getFormFactor() { return formFactor; }
    public void setFormFactor(String formFactor) { this.formFactor = formFactor; }
    public Integer getTdp() { return tdp; }
    public void setTdp(Integer tdp) { this.tdp = tdp; }
    public Integer getWattage() { return wattage; }
    public void setWattage(Integer wattage) { this.wattage = wattage; }
    public String getSupportedFormFactors() { return supportedFormFactors; }
    public void setSupportedFormFactors(String supportedFormFactors) { this.supportedFormFactors = supportedFormFactors; }

    public CategoryModel getCategory() { return category; }
    public void setCategory(CategoryModel category) { this.category = category; }
    public SupplierModel getSupplier() { return supplier; }
    public void setSupplier(SupplierModel supplier) { this.supplier = supplier; }
    public List<ReviewModel> getReviews() { return reviews; }
    public void setReviews(List<ReviewModel> reviews) { this.reviews = reviews; }
    public List<CartModel> getCartItems() { return cartItems; }
    public void setCartItems(List<CartModel> cartItems) { this.cartItems = cartItems; }
    public List<DiscountModel> getDiscounts() { return discounts; }
    public void setDiscounts(List<DiscountModel> discounts) { this.discounts = discounts; }
    public List<OrderItemModel> getOrderItems() { return orderItems; }
    public void setOrderItems(List<OrderItemModel> orderItems) { this.orderItems = orderItems; }
    public List<WarehouseStockModel> getWarehouseStocks() { return warehouseStocks; }
    public void setWarehouseStocks(List<WarehouseStockModel> warehouseStocks) { this.warehouseStocks = warehouseStocks; }

    public String getCategoryName() {
        if (category != null) return category.getName();
        return categoryName;
    }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
    public String getSupplierName() {
        if (supplier != null) return supplier.getName();
        return supplierName;
    }
    public void setSupplierName(String supplierName) { this.supplierName = supplierName; }
}