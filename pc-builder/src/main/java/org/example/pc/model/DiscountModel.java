package org.example.pc.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "rpm_java_discounts")
public class DiscountModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_discount")
    private Long idDiscount;

    @NotBlank(message = "Название скидки не может быть пустым")
    @Size(min = 2, max = 100, message = "Название должно быть от 2 до 100 символов")
    @Column(nullable = false, length = 100)
    private String name;

    @NotBlank(message = "Тип скидки не может быть пустым")
    @Pattern(regexp = "^(Процент|Фиксированная)$", message = "Тип должен быть 'Процент' или 'Фиксированная'")
    @Column(length = 20)
    private String type;

    @Positive(message = "Сумма скидки должна быть положительной")
    @Column(nullable = false)
    private double amount;

    @NotNull(message = "Дата начала обязательна")
    @Column(name = "start_date")
    private LocalDate startDate;

    @NotNull(message = "Дата окончания обязательна")
    @Future(message = "Дата окончания должна быть в будущем")
    @Column(name = "end_date")
    private LocalDate endDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", referencedColumnName = "id_product")
    private ProductModel product;

    @Transient
    private String productName;

    public DiscountModel() {}

    public DiscountModel(Long idDiscount, String name, String type, double amount,
                         LocalDate startDate, LocalDate endDate, ProductModel product) {
        this.idDiscount = idDiscount;
        this.name = name;
        this.type = type;
        this.amount = amount;
        this.startDate = startDate;
        this.endDate = endDate;
        this.product = product;
    }

    public Long getIdDiscount() { return idDiscount; }
    public void setIdDiscount(Long idDiscount) { this.idDiscount = idDiscount; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public ProductModel getProduct() { return product; }
    public void setProduct(ProductModel product) { this.product = product; }
    public String getProductName() {
        if (product != null) return product.getName();
        return productName;
    }
    public void setProductName(String productName) { this.productName = productName; }
}