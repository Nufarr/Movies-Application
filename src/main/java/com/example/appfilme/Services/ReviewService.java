/** Clasa pentru Service de Review
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Services;

import com.example.appfilme.Entities.Review;
import com.example.appfilme.Entities.ReviewPK;
import com.example.appfilme.Repositories.ReviewRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReviewService {
    private final ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }
    public List<Review> getAllReviews() {
        return reviewRepository.findAllReviews();
    }

    public Review getReviewById(Integer filmId, Integer userId) {
        return reviewRepository.findReviewById(filmId, userId);
    }
    public List<Review> getReviewByFilmId(int id) {
        return reviewRepository.findReviewsByFilmId(id);
    }
    public List<String> getNameOfReviewer(int id) {
        return reviewRepository.findNameOfReviewer(id);
    }
    public void saveReview(Integer filmId, Integer userId, double score, String description) {
        reviewRepository.saveReview(filmId, userId, score, description);
    }
    @Transactional
    public void deleteReview(Integer filmId, Integer userId) {
        reviewRepository.deleteReviewById(filmId, userId);
    }

    @Transactional
    public void updateReview(Integer idFilm, Integer idUser, double score, String description) {
        reviewRepository.updateReviewById(idFilm, idUser, score, description);
    }


}
