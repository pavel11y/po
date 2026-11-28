package org.example.pc.service;

import org.example.pc.model.ReviewModel;
import org.example.pc.model.UserModel;
import org.example.pc.model.ProductModel;
import org.example.pc.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;

@Service
@Transactional
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Override
    public Page<ReviewModel> findAll(Pageable pageable) {
        return reviewRepository.findAll(pageable);
    }

    @Override
    public ReviewModel findById(Long id) {
        return reviewRepository.findById(id).orElse(null);
    }

    @Override
    public ReviewModel save(ReviewModel review) {
        if (review.getReviewDate() == null) {
            review.setReviewDate(LocalDate.now());
        }
        return reviewRepository.save(review);
    }

    @Override
    public void deleteById(Long id) {
        reviewRepository.deleteById(id);
    }

    @Override
    public Page<ReviewModel> findByProduct(ProductModel product, Pageable pageable) {
        return reviewRepository.findByProduct(product, pageable);
    }

    @Override
    public Page<ReviewModel> findByUser(UserModel user, Pageable pageable) {
        return reviewRepository.findByUser(user, pageable);
    }

    @Override
    public Page<ReviewModel> findByRating(int rating, Pageable pageable) {
        return reviewRepository.findByRating(rating, pageable);
    }

    @Override
    public long getTotalCount() {
        return reviewRepository.count();
    }
}