package com.example.mediagalleryapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.fragment.app.Fragment;
import android.view.MenuItem;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        loadFragment(new GalleryFragment());

        bottomNav.setOnItemSelectedListener(this::onNavSelected);
    }

    private boolean onNavSelected(MenuItem item) {
        Fragment selectedFragment = null;
        if (item.getItemId() == R.id.nav_gallery) {
            selectedFragment = new GalleryFragment();
        } else if (item.getItemId() == R.id.nav_player) {
            selectedFragment = new PlayerFragment();
        }
        return loadFragment(selectedFragment);
    }

    private boolean loadFragment(Fragment fragment) {
        if (fragment != null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .commit();
            return true;
        }
        return false;
    }
}

