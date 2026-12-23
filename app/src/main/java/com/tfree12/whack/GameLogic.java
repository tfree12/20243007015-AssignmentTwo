package com.tfree12.whack;

import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Random;

public class GameLogic {
    private static final long MOLE_DISPLAY_TIME = 1000L;
    private static final long GAME_DURATION = 30000L;
    private final Context context;
    private final ArrayList<Mole> moles = new ArrayList<>();
    private final TextView scoreTextView;
    private final TextView timerTextView;
    private final Random random = new Random();
    private final Handler moleHandler = new Handler(Looper.getMainLooper());
    private CountDownTimer gameTimer;
    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex = -1;
    private boolean isGameRunning;
    private long remainingMs = GAME_DURATION;
    private long deadline;

    private final Runnable moleRunnable = new Runnable() {
        @Override
        public void run() {
            if (!isGameRunning || SystemClock.elapsedRealtime() >= deadline) return;
            hideMole();
            showMole(random.nextInt(moles.size()));
            moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
        }
    };

    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        scoreTextView = scoreText;
        timerTextView = timerText;
        for (ImageView view : moleViews) {
            Mole mole = new Mole(moles.size(), view);
            moles.add(mole);
            view.setOnClickListener(v -> hit(mole));
        }
    }

    private void hit(Mole mole) {
        if (!isGameRunning || !mole.isVisible() || SystemClock.elapsedRealtime() >= deadline) return;
        hideMole(); // Consume this appearance before accepting another tap.
        currentScore++;
        updateScoreText();
    }

    public void startGame() {
        if (isGameRunning) return;
        isGameRunning = true;
        updateScoreText();
        startTimer();
        if (isGameRunning) startMoleLoop();
    }

    private void updateScoreText() {
        scoreTextView.setText(context.getString(R.string.score, currentScore));
    }

    public void startTimer() {
        deadline = SystemClock.elapsedRealtime() + remainingMs;
        gameTimer = new CountDownTimer(remainingMs, 1000) {
            @Override
            public void onTick(long ms) {
                timeRemaining = (int) ((ms + 999) / 1000);
                timerTextView.setText(context.getString(R.string.time, timeRemaining));
            }

            @Override
            public void onFinish() {
                if (!isGameRunning) return;
                isGameRunning = false;
                stopMoleLoop();
                ((GameActivity) context).finishRound(currentScore);
            }
        };
        gameTimer.start();
    }

    private void startMoleLoop() {
        moleHandler.post(moleRunnable);
    }

    private void stopMoleLoop() {
        moleHandler.removeCallbacks(moleRunnable);
        hideMole();
    }

    private void showMole(int index) {
        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    private void hideMole() {
        if (currentMoleIndex >= 0) moles.get(currentMoleIndex).setVisible(false);
        currentMoleIndex = -1;
    }

    void pause() {
        if (!isGameRunning) return;
        remainingMs = Math.max(0, deadline - SystemClock.elapsedRealtime());
        isGameRunning = false;
        gameTimer.cancel();
        stopMoleLoop();
    }

    void save(Bundle state) {
        state.putInt("score", currentScore);
        state.putLong("remaining", remainingMs);
    }

    void restore(Bundle state) {
        if (state == null) return;
        currentScore = state.getInt("score");
        remainingMs = state.getLong("remaining", GAME_DURATION);
    }
}
