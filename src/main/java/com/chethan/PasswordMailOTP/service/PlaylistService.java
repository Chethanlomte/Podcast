package com.chethan.PasswordMailOTP.service;

import com.chethan.PasswordMailOTP.entity.Playlist;
import com.chethan.PasswordMailOTP.entity.Podcast;
import com.chethan.PasswordMailOTP.entity.User;
import com.chethan.PasswordMailOTP.repository.PlaylistRepo;
import com.chethan.PasswordMailOTP.repository.PodcastRepo;
import com.chethan.PasswordMailOTP.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PlaylistService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PodcastRepo podcastRepo;

    @Autowired
    private PlaylistRepo playlistRepo;

    public Playlist createPlaylist(Long userId, String name) {
        User user = userRepo.findById(userId).
                orElseThrow(()-> new RuntimeException("User Not Found"));
        Playlist playlist = Playlist.builder()
                .user(user)
                .name(name)
                .build();
        return playlistRepo.save(playlist);


    }

    public Playlist addToPlaylist(Long playlistId, Long podcastId) {
        Playlist playlist = playlistRepo.findById(playlistId)
                .orElseThrow(()-> new RuntimeException("Playlist Not Found"));
        Podcast podcast = podcastRepo.findById(podcastId)
                .orElseThrow(()-> new RuntimeException("Podcast Not Found"));

        playlist.getPodcasts().add(podcast);
        return playlistRepo.save(playlist);
    }

//    Get all playlists created by a user
    public Object getPlaylistByUser(Long userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(()-> new RuntimeException("User Not Found"));
        return playlistRepo.findByUser(user);
    }
}
