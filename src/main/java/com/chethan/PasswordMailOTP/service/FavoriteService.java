package com.chethan.PasswordMailOTP.service;

import com.chethan.PasswordMailOTP.entity.Favorite;
import com.chethan.PasswordMailOTP.entity.Podcast;
import com.chethan.PasswordMailOTP.entity.User;
import com.chethan.PasswordMailOTP.repository.FavoriteRepo;
import com.chethan.PasswordMailOTP.repository.PodcastRepo;
import com.chethan.PasswordMailOTP.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FavoriteService {

    @Autowired
    private UserRepo userRepo;
    private PodcastRepo podcastRepo;
    private FavoriteRepo favoriteRepo;

    public String toggleFavorite(Long userId, Long podcastId) {

        User user = userRepo.findById(userId).
                orElseThrow(()-> new RuntimeException("User Not Foun"));

        Podcast podcast = podcastRepo.findById(podcastId).
                orElseThrow(()-> new RuntimeException("Podcast Not Found"));

        if(favoriteRepo.existByUserAndPodcast(user, podcast)){
            favoriteRepo.deleteByUserAndPodcast(user, podcast);
            return "Removed from Favorites";
        }else{
            favoriteRepo.save(Favorite.builder().user(user).podcast(podcast).build());
            return "Added to Favorites";
        }
    }

    public List<Favorite> getFavorite(Long userId) {
        User user = userRepo.findById(userId).
                orElseThrow(() -> new RuntimeException("User Not found"));
        return favoriteRepo.findByUser(user);
    }
}
