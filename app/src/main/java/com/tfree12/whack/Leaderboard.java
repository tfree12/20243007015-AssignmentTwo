package com.tfree12.whack;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;

public class Leaderboard {
    private static final Leaderboard leaderboardInstance = new Leaderboard();
    private static final int MAX_LEADERBOARD_SIZE = 5;
    private static final int[] AVATARS = {R.drawable.img_grey_mole, R.drawable.img_blue_mole,
            R.drawable.img_orange_mole, R.drawable.img_green_mole,
            R.drawable.img_purple_mole, R.drawable.img_pink_mole};
    private final ArrayList<Player> leaderboard = new ArrayList<>();
    private SharedPreferences storage;

    private Leaderboard() {}

    public static Leaderboard getInstance() {
        return leaderboardInstance;
    }

    // Persist the colour position because resource IDs can change between builds.
    Player player(Context context, String name, int colour, int score) {
        return new Player(name, context.getApplicationContext().getDrawable(AVATARS[colour]),
                score, colour);
    }

    void load(Context context) {
        if (storage != null) return;
        storage = context.getApplicationContext().getSharedPreferences("scores", Context.MODE_PRIVATE);
        for (int i = 0; i < storage.getInt("count", 0); i++) {
            leaderboard.add(player(context, storage.getString("name" + i, ""),
                    storage.getInt("colour" + i, 0), storage.getInt("score" + i, 0)));
        }
    }

    public void updateLeaderboard(Player newPlayer) {
        // A tie leaves earlier submissions ahead of later ones.
        int rank = 0;
        while (rank < leaderboard.size()
                && leaderboard.get(rank).getPlayerScore() >= newPlayer.getPlayerScore()) {
            rank++;
        }
        if (rank >= MAX_LEADERBOARD_SIZE) return;
        leaderboard.add(rank, newPlayer);
        if (leaderboard.size() > MAX_LEADERBOARD_SIZE) leaderboard.remove(MAX_LEADERBOARD_SIZE);
        if (storage == null) return;
        SharedPreferences.Editor editor = storage.edit().putInt("count", leaderboard.size());
        for (int i = 0; i < leaderboard.size(); i++) {
            Player p = leaderboard.get(i);
            editor.putString("name" + i, p.getPlayerName());
            editor.putInt("colour" + i, p.getColourIndex());
            editor.putInt("score" + i, p.getPlayerScore());
        }
        editor.apply();
    }

    public ArrayList<Player> getLeaderboard() {
        return new ArrayList<>(leaderboard);
    }
}
