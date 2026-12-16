package com.example.whackamole;

import android.os.Bundle;
import android.view.View;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.content.res.AppCompatResources;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PlayerActivity extends AppCompatActivity {

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private Leaderboard leaderboardInstance;
    private int finalScore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_player);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);
        leaderboardInstance = Leaderboard.getInstance();
        finalScore = getIntent().getIntExtra("FINAL_SCORE", 0);
        tv_playerscore.setText("Score: " + finalScore);
    }

    // Called by the Submit button in activity_player.xml.
    public void onclickSubmit(View view) {
        String name = et_playername.getText().toString().trim();
        if (name.isEmpty()) {
            et_playername.setError("Please enter your name");
            et_playername.requestFocus();
            return;
        }

        int selected = rg_avatar.getCheckedRadioButtonId();
        int image;
        if (selected == R.id.rb_grey) image = R.drawable.img_grey_mole;
        else if (selected == R.id.rb_blue) image = R.drawable.img_blue_mole;
        else if (selected == R.id.rb_orange) image = R.drawable.img_orange_mole;
        else if (selected == R.id.rb_green) image = R.drawable.img_green_mole;
        else if (selected == R.id.rb_purple) image = R.drawable.img_purple_mole;
        else if (selected == R.id.rb_pink) image = R.drawable.img_pink_mole;
        else {
            Toast.makeText(this, "Please select an avatar colour", Toast.LENGTH_SHORT).show();
            return;
        }

        // Prevent repeated taps from submitting the same round twice.
        view.setEnabled(false);
        Drawable avatar = AppCompatResources.getDrawable(getApplicationContext(), image);
        leaderboardInstance.updateLeaderboard(new Player(name, avatar, finalScore));
        startActivity(new Intent(this, LeaderboardActivity.class));
        finish();
    }
}