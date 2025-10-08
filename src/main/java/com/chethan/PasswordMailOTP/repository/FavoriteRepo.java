package com.chethan.PasswordMailOTP.repository;

import com.chethan.PasswordMailOTP.entity.Favorite;
import com.chethan.PasswordMailOTP.entity.Podcast;
import com.chethan.PasswordMailOTP.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FavoriteRepo extends JpaRepository<Favorite, Long> {
    List<Favorite> findByUser(User user);
    boolean existByUserAndPodcast(User user, Podcast podcast);
    void deleteByUserAndPodcast(User user, Podcast podcast);
}
