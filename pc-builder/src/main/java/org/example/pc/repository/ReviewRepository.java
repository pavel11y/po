package org.example.pc.repository;

import org.example.pc.model.ReviewModel;
import org.example.pc.model.UserModel;
import org.example.pc.model.ProductModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReviewRepository extends JpaRepository<ReviewModel, Long> {
    Page<ReviewModel> findByProduct(ProductModel product, Pageable pageable);
    Page<ReviewModel> findByUser(UserModel user, Pageable pageable);
    Page<ReviewModel> findByRating(int rating, Pageable pageable);
}