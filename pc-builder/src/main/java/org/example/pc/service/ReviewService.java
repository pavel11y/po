package org.example.pc.service;
import org.example.pc.model.ReviewModel;
import org.example.pc.model.UserModel;
import org.example.pc.model.ProductModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ReviewService {
    Page<ReviewModel> findAll(Pageable pageable);
    ReviewModel findById(Long id);
    ReviewModel save(ReviewModel review);
    void deleteById(Long id);
    Page<ReviewModel> findByProduct(ProductModel product, Pageable pageable);
    Page<ReviewModel> findByUser(UserModel user, Pageable pageable);
    Page<ReviewModel> findByRating(int rating, Pageable pageable);
    long getTotalCount();
}