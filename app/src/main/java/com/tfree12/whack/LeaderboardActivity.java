package com.tfree12.whack;

import android.os.Bundle;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class LeaderboardActivity extends BaseActivity {
    private static final int[][] ROWS = {
        {R.id.row1, R.id.iv_leaderboard_avatar1, R.id.tv_leaderboard_name1, R.id.tv_leaderboard_score1},
        {R.id.row2, R.id.iv_leaderboard_avatar2, R.id.tv_leaderboard_name2, R.id.tv_leaderboard_score2},
        {R.id.row3, R.id.iv_leaderboard_avatar3, R.id.tv_leaderboard_name3, R.id.tv_leaderboard_score3},
        {R.id.row4, R.id.iv_leaderboard_avatar4, R.id.tv_leaderboard_name4, R.id.tv_leaderboard_score4},
        {R.id.row5, R.id.iv_leaderboard_avatar5, R.id.tv_leaderboard_name5, R.id.tv_leaderboard_score5}
    };

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);
        Leaderboard board = Leaderboard.getInstance();
        board.load(this);
        ArrayList<Player> scores = board.getLeaderboard();
        if (!scores.isEmpty()) findViewById(R.id.empty).setVisibility(View.GONE);
        for (int i = 0; i < scores.size(); i++) {
            Player player = scores.get(i);
            int[] ids = ROWS[i];
            findViewById(ids[0]).setVisibility(View.VISIBLE);
            ImageView avatar = findViewById(ids[1]);
            TextView name = findViewById(ids[2]);
            TextView score = findViewById(ids[3]);
            avatar.setImageDrawable(player.getPlayerAvatar());
            name.setText(getString(R.string.scored, player.getPlayerName()));
            score.setText(String.valueOf(player.getPlayerScore()));
        }
    }
}
