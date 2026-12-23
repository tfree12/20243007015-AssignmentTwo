package com.tfree12.whack;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // Keep controls clear of system bars on edge-to-edge Android versions.
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(android.R.id.content), (view, insets) -> {
                    androidx.core.graphics.Insets bars = insets.getInsets(
                            androidx.core.view.WindowInsetsCompat.Type.systemBars()
                            | androidx.core.view.WindowInsetsCompat.Type.displayCutout());
                    view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
                    return insets;
                });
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
