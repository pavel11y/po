package org.example.pc.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "rpm_java_cart")
public class CartModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cart")
    private Long idCart;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "id_user")
    private UserModel user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", referencedColumnName = "id_product")
    private ProductModel product;

    @Positive(message = "Количество должно быть положительным")
    @Column(nullable = false)
    private int quantity;

    @PastOrPresent(message = "Дата добавления не может быть в будущем")
    @Column(name = "added_at")
    private LocalDate addedAt;

    @Transient
    private String userName;

    @Transient
    private String productName;

    public CartModel() {}

    public CartModel(Long idCart, UserModel user, ProductModel product, int quantity, LocalDate addedAt) {
        this.idCart = idCart;
        this.user = user;
        this.product = product;
        this.quantity = quantity;
        this.addedAt = addedAt;
    }

    public Long getIdCart() { return idCart; }
    public void setIdCart(Long idCart) { this.idCart = idCart; }
    public UserModel getUser() { return user; }
    public void setUser(UserModel user) { this.user = user; }
    public ProductModel getProduct() { return product; }
    public void setProduct(ProductModel product) { this.product = product; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public LocalDate getAddedAt() { return addedAt; }
    public void setAddedAt(LocalDate addedAt) { this.addedAt = addedAt; }
    public String getUserName() {
        if (user != null) return user.getUsername();
        return userName;
    }
    public void setUserName(String userName) { this.userName = userName; }
    public String getProductName() {
        if (product != null) return product.getName();
        return productName;
    }
    public void setProductName(String productName) { this.productName = productName; }
}