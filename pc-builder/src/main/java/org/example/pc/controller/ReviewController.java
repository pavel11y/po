package org.example.pc.controller;

import org.example.pc.model.ReviewModel;
import org.example.pc.model.UserModel;
import org.example.pc.model.ProductModel;
import org.example.pc.service.ReviewService;
import org.example.pc.service.ProductService;
import org.example.pc.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDate;
import org.springframework.security.access.prepost.PreAuthorize;

@Controller
@PreAuthorize("hasAnyAuthority('ADMIN', 'MANAGER', 'USER')")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @Autowired
    private ProductService productService;

    @Autowired
    private UserService userService;

    @GetMapping("/reviews")
    public String allReviews(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {

        var reviewPage = reviewService.findAll(PageRequest.of(page, size));

        model.addAttribute("reviews", reviewPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        model.addAttribute("totalPages", reviewPage.getTotalPages());
        model.addAttribute("products", productService.findAll(PageRequest.of(0, 100)).getContent());
        model.addAttribute("users", userService.findAll(PageRequest.of(0, 100)).getContent());
        model.addAttribute("review", new ReviewModel());
        return "review";
    }

    @PostMapping("/reviews/add")
    public String addReview(@RequestParam Long userId,
                            @RequestParam Long productId,
                            @RequestParam int rating,
                            @RequestParam String reviewText,
                            @RequestParam boolean status,
                            RedirectAttributes redirectAttributes) {

        UserModel user = userService.findById(userId);
        ProductModel product = productService.findById(productId);

        ReviewModel review = new ReviewModel();
        review.setUser(user);
        review.setProduct(product);
        review.setRating(rating);
        review.setReviewText(reviewText);
        review.setReviewDate(LocalDate.now());
        review.setStatus(status);

        reviewService.save(review);
        redirectAttributes.addFlashAttribute("successMessage", "Отзыв успешно добавлен!");
        return "redirect:/reviews";
    }

    @PostMapping("/reviews/update")
    public String updateReview(@RequestParam Long id,
                               @RequestParam Long userId,
                               @RequestParam Long productId,
                               @RequestParam int rating,
                               @RequestParam String reviewText,
                               @RequestParam boolean status,
                               RedirectAttributes redirectAttributes) {

        UserModel user = userService.findById(userId);
        ProductModel product = productService.findById(productId);

        ReviewModel review = reviewService.findById(id);
        review.setUser(user);
        review.setProduct(product);
        review.setRating(rating);
        review.setReviewText(reviewText);
        review.setStatus(status);

        reviewService.save(review);
        redirectAttributes.addFlashAttribute("successMessage", "Отзыв успешно обновлен!");
        return "redirect:/reviews";
    }

    @PostMapping("/reviews/delete")
    public String deleteReview(@RequestParam Long id, RedirectAttributes redirectAttributes) {
        reviewService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Отзыв успешно удален!");
        return "redirect:/reviews";
    }
}