package com.example.whackamole;

import android.widget.ImageView;

public class Mole {

    private int index;
    private ImageView imageView;
    private boolean isVisible;

    // Initialise a mole with its position and image view
    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        setVisible(false);
    }

    // Return the position of the mole
    public int getIndex() {
        return index;
    }

    // Return the ImageView associated with the mole
    public ImageView getImageView() {
        return imageView;
    }

    // Check whether the mole is visible
    public boolean isVisible() {
        return isVisible;
    }

    // Update the mole's visibility and image
    public void setVisible(boolean visible) {
        this.isVisible = visible;

        if (visible) {
            imageView.setImageResource(R.drawable.img_with_mole);
        } else {
            imageView.setImageResource(R.drawable.img_without_mole);
        }
    }
}