package com.example.whackamole;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_leaderboard);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        ArrayList<Player> players = Leaderboard.getInstance().getLeaderboard();
        findViewById(R.id.empty_scores).setVisibility(players.isEmpty() ? View.VISIBLE : View.GONE);

        // Each row contains its container, avatar, name and score IDs.
        int[][] rows = {
                {R.id.row_1, R.id.iv_leaderboard_avatar1,
                        R.id.tv_leaderboard_name1, R.id.tv_leaderboard_score1},
                {R.id.row_2, R.id.iv_leaderboard_avatar2,
                        R.id.tv_leaderboard_name2, R.id.tv_leaderboard_score2},
                {R.id.row_3, R.id.iv_leaderboard_avatar3,
                        R.id.tv_leaderboard_name3, R.id.tv_leaderboard_score3},
                {R.id.row_4, R.id.iv_leaderboard_avatar4,
                        R.id.tv_leaderboard_name4, R.id.tv_leaderboard_score4},
                {R.id.row_5, R.id.iv_leaderboard_avatar5,
                        R.id.tv_leaderboard_name5, R.id.tv_leaderboard_score5}
        };

        for (int i = 0; i < rows.length; i++) {
            int[] row = rows[i];
            if (i >= players.size()) {
                findViewById(row[0]).setVisibility(View.GONE);
                continue;
            }

            Player player = players.get(i);
            ImageView avatar = findViewById(row[1]);
            TextView name = findViewById(row[2]);
            TextView score = findViewById(row[3]);
            avatar.setImageDrawable(player.getPlayerAvatar());
            name.setText(player.getPlayerName() + " scored:");
            score.setText(String.valueOf(player.getPlayerScore()));
        }
    }
}
