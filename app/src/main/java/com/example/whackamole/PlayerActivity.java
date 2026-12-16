package com.example.whackamole;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PlayerActivity extends AppCompatActivity {

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;

    private int finalScore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_player);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom);

                    return insets;
                });

        // Find the user interface components
        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);

        // Receive the final score from the game
        finalScore = getIntent().getIntExtra("FINAL_SCORE", 0);

        // Display the player's final score
        tv_playerscore.setText("Score: " + finalScore);
    }

    // Handle the Submit button click
    public void onclickSubmit(View view) {

        String playerName =
                et_playername.getText().toString().trim();

        // Check whether the player has entered a name
        if (playerName.isEmpty()) {

            et_playername.setError("Please enter your name");
            et_playername.requestFocus();
            return;
        }

        // Get the selected avatar colour
        int selectedId = rg_avatar.getCheckedRadioButtonId();

        // Check whether an avatar has been selected
        if (selectedId == -1) {

            Toast.makeText(this,
                    "Please select an avatar colour",
                    Toast.LENGTH_SHORT).show();

            return;
        }

        RadioButton selectedButton =
                findViewById(selectedId);

        String avatarColour =
                selectedButton.getText().toString();

        // Display the player information for testing
        Toast.makeText(this,
                playerName + " - " + avatarColour
                        + " - Score: " + finalScore,
                Toast.LENGTH_LONG).show();
    }
}