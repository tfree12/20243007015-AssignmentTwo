package com.tfree12.whack;

import android.content.Intent;
import android.os.Bundle;

import android.widget.ImageView;
import java.util.ArrayList;

public class GameActivity extends BaseActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);
        int[] ids = {R.id.iv_without_mole_01, R.id.iv_without_mole_02, R.id.iv_without_mole_03,
                R.id.iv_without_mole_04, R.id.iv_without_mole_05, R.id.iv_without_mole_06,
                R.id.iv_without_mole_07, R.id.iv_without_mole_08, R.id.iv_without_mole_09};
        ArrayList<ImageView> views = new ArrayList<>();
        for (int id : ids) views.add(findViewById(id));
        gameLogic = new GameLogic(this, views, findViewById(R.id.tv_score_text),
                findViewById(R.id.tv_timer_text));
        gameLogic.restore(savedInstanceState);
    }

    private GameLogic gameLogic;

    @Override
    protected void onResume() {
        super.onResume();
        gameLogic.startGame();
    }

    @Override
    protected void onPause() {
        gameLogic.pause();
        super.onPause();
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        gameLogic.save(state);
        super.onSaveInstanceState(state);
    }

    void finishRound(int score) {
        startActivity(new Intent(this, PlayerActivity.class).putExtra("score", score));
        finish();
    }
}
