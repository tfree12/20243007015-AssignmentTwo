package com.tfree12.whack;

import android.content.Intent;
import android.os.Bundle;


public class MainActivity extends BaseActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        findViewById(R.id.play).setOnClickListener(v -> onClickPlay());
        findViewById(R.id.leaderboard).setOnClickListener(v -> onClickLeaderboard());
    }

    public void onClickPlay() {
        startActivity(new Intent(this, GameActivity.class));
    }

    public void onClickLeaderboard() {
        startActivity(new Intent(this, LeaderboardActivity.class));
    }
}

