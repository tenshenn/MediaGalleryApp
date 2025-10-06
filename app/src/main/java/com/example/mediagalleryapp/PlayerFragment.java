package com.example.mediagalleryapp;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.concurrent.TimeUnit;

public class PlayerFragment extends Fragment {

    private MediaPlayer mediaPlayer;
    private SeekBar seekBar;
    private TextView textCurrentTime, textTotalTime;
    private ImageView buttonPlayPause, buttonPrev, buttonNext;

    private Handler handler = new Handler(Looper.getMainLooper());
    private boolean isPlaying = false;

    private int[] tracks = {
            R.raw.feelgoodinc,
            R.raw.norolemodelz,
            R.raw.showme
    };
    private int currentTrackIndex = 0;

    private final Runnable updateSeekBar = new Runnable() {
        @Override
        public void run() {
            if (mediaPlayer != null) {
                seekBar.setProgress(mediaPlayer.getCurrentPosition());
                textCurrentTime.setText(formatTime(mediaPlayer.getCurrentPosition()));
                handler.postDelayed(this, 500);
            }
        }
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_player, container, false);

        seekBar = view.findViewById(R.id.seekBar);
        textCurrentTime = view.findViewById(R.id.textCurrentTime);
        textTotalTime = view.findViewById(R.id.textTotalTime);

        buttonPlayPause = view.findViewById(R.id.buttonPlayPause);
        buttonPrev = view.findViewById(R.id.buttonPrev);
        buttonNext = view.findViewById(R.id.buttonNext);

        loadTrack(currentTrackIndex);

        handler.post(updateSeekBar);

        buttonPlayPause.setOnClickListener(v -> {
            if (mediaPlayer != null) {
                if (isPlaying) {
                    mediaPlayer.pause();
                    buttonPlayPause.setImageResource(R.drawable.play);
                    isPlaying = false;
                } else {
                    mediaPlayer.start();
                    buttonPlayPause.setImageResource(R.drawable.pause);
                    isPlaying = true;
                }
            }
        });

        // Прошлый трек
        buttonPrev.setOnClickListener(v -> {
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                mediaPlayer.release();
                currentTrackIndex--;
                if (currentTrackIndex < 0) currentTrackIndex = tracks.length - 1;
                loadTrack(currentTrackIndex);
                mediaPlayer.start();
                buttonPlayPause.setImageResource(R.drawable.pause);
                isPlaying = true;
            }
        });

        // Следующий трек
        buttonNext.setOnClickListener(v -> {
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                mediaPlayer.release();
                currentTrackIndex++;
                if (currentTrackIndex >= tracks.length) currentTrackIndex = 0;
                loadTrack(currentTrackIndex);
                mediaPlayer.start();
                buttonPlayPause.setImageResource(R.drawable.pause);
                isPlaying = true;
            }
        });

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser && mediaPlayer != null) {
                    mediaPlayer.seekTo(progress);
                    textCurrentTime.setText(formatTime(progress));
                }
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        return view;
    }

    // Загрузка трека
    private void loadTrack(int index) {
        mediaPlayer = MediaPlayer.create(getContext(), tracks[index]);
        seekBar.setMax(mediaPlayer.getDuration());
        textTotalTime.setText(formatTime(mediaPlayer.getDuration()));
        seekBar.setProgress(0);
        textCurrentTime.setText("0:00");
    }

    // Формат времени
    private String formatTime(int milliseconds) {
        long minutes = TimeUnit.MILLISECONDS.toMinutes(milliseconds);
        long seconds = TimeUnit.MILLISECONDS.toSeconds(milliseconds) % 60;
        return String.format("%d:%02d", minutes, seconds);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        handler.removeCallbacks(updateSeekBar);
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
