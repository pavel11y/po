package org.example.pc.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "rpm_java_order_items")
public class OrderItemModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_order_item")
    private Long idOrderItem;

    @Column(name = "order_id")
    private Long orderId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", referencedColumnName = "id_product")
    private ProductModel product;

    @Positive(message = "Количество должно быть положительным")
    @Column(nullable = false)
    private int quantity;

    @PositiveOrZero(message = "Цена покупки не может быть отрицательной")
    @Column(name = "purchase_price")
    private double purchasePrice;

    @DecimalMin(value = "0", message = "Скидка не может быть отрицательной")
    @DecimalMax(value = "100", message = "Скидка не может превышать 100%")
    @Column(name = "discount_percent")
    private double discountPercent;

    @NotBlank(message = "Статус не может быть пустым")
    @Pattern(regexp = "^(Новый|В обработке|Доставлен|Отменен)$", message = "Некорректный статус")
    @Column(length = 50)
    private String status;

    @Transient
    private String productName;

    public OrderItemModel() {}

    public OrderItemModel(Long idOrderItem, Long orderId, ProductModel product, int quantity,
                          double purchasePrice, double discountPercent, String status) {
        this.idOrderItem = idOrderItem;
        this.orderId = orderId;
        this.product = product;
        this.quantity = quantity;
        this.purchasePrice = purchasePrice;
        this.discountPercent = discountPercent;
        this.status = status;
    }

    public Long getIdOrderItem() { return idOrderItem; }
    public void setIdOrderItem(Long idOrderItem) { this.idOrderItem = idOrderItem; }
    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    public ProductModel getProduct() { return product; }
    public void setProduct(ProductModel product) { this.product = product; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getPurchasePrice() { return purchasePrice; }
    public void setPurchasePrice(double purchasePrice) { this.purchasePrice = purchasePrice; }
    public double getDiscountPercent() { return discountPercent; }
    public void setDiscountPercent(double discountPercent) { this.discountPercent = discountPercent; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getProductName() {
        if (product != null) return product.getName();
        return productName;
    }
    public void setProductName(String productName) { this.productName = productName; }
}