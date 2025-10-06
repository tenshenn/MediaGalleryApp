package com.example.mediagalleryapp;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.Random;

public class GalleryFragment extends Fragment {

    private ImageView imageView;
    private ImageView prevBtn, randBtn, nextBtn;
    private int[] images = {R.drawable.p5, R.drawable.p2, R.drawable.p3, R.drawable.p4,
            R.drawable.p1, R.drawable.p6, R.drawable.p7, R.drawable.p8};
    private int currentIndex = 0;
    private Random random = new Random();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_gallery, container, false);

        imageView = view.findViewById(R.id.imageView);
        prevBtn = view.findViewById(R.id.buttonPrev);
        randBtn = view.findViewById(R.id.buttonPlayPause);
        nextBtn = view.findViewById(R.id.buttonNext);

        updateImage();

        prevBtn.setOnClickListener(v -> {
            currentIndex = (currentIndex - 1 + images.length) % images.length;
            updateImage();
        });

        nextBtn.setOnClickListener(v -> {
            currentIndex = (currentIndex + 1) % images.length;
            updateImage();
        });

        randBtn.setOnClickListener(v -> {
            int newIndex;
            do {
                newIndex = random.nextInt(images.length);
            } while (newIndex == currentIndex);
            currentIndex = newIndex;
            updateImage();
        });

        return view;
    }

    private void updateImage() {
        imageView.setImageResource(images[currentIndex]);
    }
}
