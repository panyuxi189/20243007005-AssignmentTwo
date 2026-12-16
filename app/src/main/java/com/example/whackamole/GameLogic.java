package com.example.whackamole;

import android.content.Context;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;
import android.app.Activity;
import android.content.Intent;

import java.util.ArrayList;
import java.util.Random;


public class GameLogic {

    // Game settings
    private static final long MOLE_DISPLAY_TIME = 1000;
    private static final long GAME_DURATION = 30000;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex = -1;

    private Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;

    private Random random;
    private ArrayList<Mole> moles;

    private TextView scoreTextView;
    private TextView timerTextView;

    private boolean isGameRunning;
    private Context context;

    // Initialise the game and create nine mole objects
    public GameLogic(Context context,
                     ArrayList<ImageView> moleViews,
                     TextView scoreTextView,
                     TextView timerTextView) {

        this.context = context;
        this.scoreTextView = scoreTextView;
        this.timerTextView = timerTextView;

        random = new Random();
        moles = new ArrayList<>();
        moleHandler = new Handler(Looper.getMainLooper());

        for (int i = 0; i < moleViews.size(); i++) {

            Mole mole = new Mole(i, moleViews.get(i));
            moles.add(mole);

            // Handle clicks on each mole
            mole.getImageView().setOnClickListener(v -> {

                if (isGameRunning && mole.isVisible()) {

                    currentScore++;
                    updateScoreText();
                    hideMole();
                }
            });
        }
    }

    // Start a new game
    public void startGame() {

        stopGame();

        currentScore = 0;
        timeRemaining = (int) (GAME_DURATION / 1000);
        currentMoleIndex = -1;
        isGameRunning = true;

        updateScoreText();
        timerTextView.setText("Time: " + timeRemaining);

        startTimer();
        startMoleLoop();
    }

    // Start the 30-second countdown
    public void startTimer() {

        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {

            @Override
            public void onTick(long millisUntilFinished) {

                timeRemaining =
                        (int) ((millisUntilFinished + 999) / 1000);

                timerTextView.setText("Time: " + timeRemaining);
            }

            @Override
            public void onFinish() {

                timeRemaining = 0;
                timerTextView.setText("Time: 0");

                stopGame();

                // Open the player information screen
                Intent intent = new Intent(
                        context, PlayerActivity.class);

                // Pass the final score to PlayerActivity
                intent.putExtra("FINAL_SCORE", currentScore);

                context.startActivity(intent);

                // Remove GameActivity from the back stack
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                }
            }

        }.start();
    }

    // Display a random mole every second
    private void startMoleLoop() {

        moleRunnable = new Runnable() {

            @Override
            public void run() {

                if (!isGameRunning) {
                    return;
                }

                hideMole();

                // Choose a different hole from the previous one
                int newIndex;

                do {
                    newIndex = random.nextInt(moles.size());
                } while (newIndex == currentMoleIndex
                        && moles.size() > 1);

                showMole(newIndex);

                moleHandler.postDelayed(
                        this, MOLE_DISPLAY_TIME);
            }
        };

        moleHandler.post(moleRunnable);
    }

    // Stop the repeating mole task
    private void stopMoleLoop() {

        if (moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }
    }

    // Show a mole at the selected position
    private void showMole(int index) {

        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    // Hide the current mole
    private void hideMole() {

        if (currentMoleIndex >= 0
                && currentMoleIndex < moles.size()) {

            moles.get(currentMoleIndex).setVisible(false);
        }
    }

    // Refresh the score display
    private void updateScoreText() {

        scoreTextView.setText("Score: " + currentScore);
    }

    // Stop all game activities
    public void stopGame() {

        isGameRunning = false;

        stopMoleLoop();
        hideMole();

        if (gameTimer != null) {
            gameTimer.cancel();
        }
    }
}