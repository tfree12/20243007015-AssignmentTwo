package com.tfree12.whack;

import android.graphics.drawable.Drawable;

public class Player {
    private final String playerName;
    private final Drawable playerAvatar;
    private final int playerScore;
    private final int colourIndex;

    public Player(String name, Drawable avatar, int score) {
        this(name, avatar, score, 0);
    }

    Player(String name, Drawable avatar, int score, int colourIndex) {
        playerName = name;
        playerAvatar = avatar;
        playerScore = score;
        this.colourIndex = colourIndex;
    }

    public String getPlayerName() { return playerName; }
    public Drawable getPlayerAvatar() { return playerAvatar; }
    public int getPlayerScore() { return playerScore; }
    int getColourIndex() { return colourIndex; }
}
