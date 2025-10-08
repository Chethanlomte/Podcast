package com.chethan.PasswordMailOTP.controller;

import com.chethan.PasswordMailOTP.entity.Playlist;
import com.chethan.PasswordMailOTP.service.PlaylistService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/playlist")
public class PlaylistController {

    @Autowired
    private PlaylistService playlistService;

    @PostMapping("/create/{userId}")
    public ResponseEntity<Playlist> createPlaylist(@PathVariable Long user_id, @RequestBody Map<String, String> body){
        return ResponseEntity.ok(playlistService.createPlaylist(user_id, body.get("name")));
    }

    @PostMapping("/add/{playlistId}/{podcastId}")
    public ResponseEntity<Playlist> addToPlaylist(@PathVariable Long playlist_id, @PathVariable Long podcast_id){
        return ResponseEntity.ok(playlistService.addToPlaylist(playlist_id, podcast_id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getPlaylistByUser(@PathVariable Long user_id){
        return ResponseEntity.ok(playlistService.getPlaylistByUser(user_id));
    }

}
