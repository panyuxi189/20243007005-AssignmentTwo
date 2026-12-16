package com.example.whackamole;

import java.util.ArrayList;
import java.util.Collections;

public class Leaderboard {

    // The single instance of the leaderboard
    private static Leaderboard leaderboardInstance;

    // Store the top five players
    private ArrayList<Player> leaderboard;

    private static final int MAX_LEADERBOARD_SIZE = 5;

    // Private constructor prevents external object creation
    private Leaderboard() {

        leaderboard = new ArrayList<>();
    }

    // Return the shared leaderboard instance
    public static synchronized Leaderboard getInstance() {

        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }

        return leaderboardInstance;
    }

    // Add a new player and update the rankings
    public void updateLeaderboard(Player newPlayer) {

        leaderboard.add(newPlayer);

        // Sort players by score in descending order
        Collections.sort(leaderboard, (player1, player2) ->
                Integer.compare(
                        player2.getPlayerScore(),
                        player1.getPlayerScore()
                ));

        // Keep only the top five scores
        if (leaderboard.size() > MAX_LEADERBOARD_SIZE) {

            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    // Return a copy of the leaderboard
    public ArrayList<Player> getLeaderboard() {

        return new ArrayList<>(leaderboard);
    }
}