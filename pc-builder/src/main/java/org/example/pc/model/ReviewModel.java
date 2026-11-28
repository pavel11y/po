package org.example.pc.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "rpm_java_reviews")
public class ReviewModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_review")
    private Long idReview;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "id_user")
    private UserModel user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", referencedColumnName = "id_product")
    private ProductModel product;

    @Min(value = 1, message = "Оценка должна быть от 1 до 5")
    @Max(value = 5, message = "Оценка должна быть от 1 до 5")
    @Column(nullable = false)
    private int rating;

    @Size(max = 2000, message = "Текст отзыва не может превышать 2000 символов")
    @Column(name = "review_text", length = 2000)
    private String reviewText;

    @PastOrPresent(message = "Дата отзыва не может быть в будущем")
    @Column(name = "review_date")
    private LocalDate reviewDate;

    @Column(nullable = false)
    private boolean status;

    @Transient
    private String userName;

    @Transient
    private String productName;

    public ReviewModel() {}

    public Long getIdReview() { return idReview; }
    public void setIdReview(Long idReview) { this.idReview = idReview; }
    public UserModel getUser() { return user; }
    public void setUser(UserModel user) { this.user = user; }
    public ProductModel getProduct() { return product; }
    public void setProduct(ProductModel product) { this.product = product; }
    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
    public String getReviewText() { return reviewText; }
    public void setReviewText(String reviewText) { this.reviewText = reviewText; }
    public LocalDate getReviewDate() { return reviewDate; }
    public void setReviewDate(LocalDate reviewDate) { this.reviewDate = reviewDate; }
    public boolean isStatus() { return status; }
    public void setStatus(boolean status) { this.status = status; }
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