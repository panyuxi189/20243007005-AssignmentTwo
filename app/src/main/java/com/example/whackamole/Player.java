package com.example.whackamole;

import android.graphics.drawable.Drawable;

public class Player {

    private String playerName;
    private Drawable playerAvatar;
    private int playerScore;

    // Create a player with a name, avatar and score
    public Player(String name, Drawable avatar, int score) {

        this.playerName = name;
        this.playerAvatar = avatar;
        this.playerScore = score;
    }

    // Return the player's name
    public String getPlayerName() {
        return playerName;
    }

    // Return the player's avatar
    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    // Return the player's score
    public int getPlayerScore() {
        return playerScore;
    }
}