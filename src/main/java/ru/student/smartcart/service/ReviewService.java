package ru.student.smartcart.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.student.smartcart.dto.ReviewRequest;
import ru.student.smartcart.entity.Review;
import ru.student.smartcart.exception.NotFoundException;
import ru.student.smartcart.repository.ReviewRepository;
import ru.student.smartcart.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final ProductService productService;

    public List<Review> findByProduct(Long productId) {
        return reviewRepository.findByProductId(productId);
    }

    public Review create(String username, ReviewRequest request) {
        Review review = new Review();
        review.setUser(userRepository.findByUsername(username).orElseThrow(() -> new NotFoundException("User not found")));
        review.setProduct(productService.findById(request.productId()));
        review.setRating(request.rating());
        review.setText(request.text());
        return reviewRepository.save(review);
    }

    public Review update(Long id, ReviewRequest request) {
        Review review = reviewRepository.findById(id).orElseThrow(() -> new NotFoundException("Review not found"));
        review.setRating(request.rating());
        review.setText(request.text());
        return reviewRepository.save(review);
    }

    public void delete(Long id) {
        reviewRepository.deleteById(id);
    }
}
