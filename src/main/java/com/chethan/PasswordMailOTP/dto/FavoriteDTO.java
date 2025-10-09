package com.chethan.PasswordMailOTP.dto;

import com.chethan.PasswordMailOTP.entity.Favorite;
import com.chethan.PasswordMailOTP.entity.Podcast;
import lombok.*;


@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FavoriteDTO {

    private Long id;
    private Podcast podcast;

    public FavoriteDTO(Favorite favorite){
        this.id=favorite.getId();
        this.podcast=favorite.getPodcast();
    }
}
