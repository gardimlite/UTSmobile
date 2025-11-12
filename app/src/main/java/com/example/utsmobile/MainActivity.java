package com.example.utsmobile;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private Toolbar toolbar; // Declare Toolbar

    // Define the listener once
    private final BottomNavigationView.OnItemSelectedListener navListener =
            item -> {
                Fragment selectedFragment = null;
                String title = getString(R.string.app_name); // Default title
                int itemId = item.getItemId();

                if (itemId == R.id.nav_biodata) {
                    selectedFragment = new BiodataFragment();
                    title = "Biodata";
                } else if (itemId == R.id.nav_kontak) {
                    selectedFragment = new KontakFragment();
                    title = "Kontak";
                } else if (itemId == R.id.nav_kalkulator) {
                    selectedFragment = new KalkulatorFragment();
                    title = "Kalkulator";
                } else if (itemId == R.id.nav_cuaca) {
                    selectedFragment = new CuacaFragment();
                    title = "Cuaca";
                } else if (itemId == R.id.nav_berita) {
                    selectedFragment = new BeritaFragment();
                    title = "Berita";
                }

                if (selectedFragment != null) {
                    getSupportFragmentManager().beginTransaction()
                            .setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out) // Transition animation
                            .replace(R.id.fragment_container, selectedFragment)
                            .commit();
                    if (getSupportActionBar() != null) {
                        getSupportActionBar().setTitle(title); // Update toolbar title
                    }
                }
                return true;
            };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Toolbar and set it as the action bar
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Initialize BottomNavigationView and set the listener
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnItemSelectedListener(navListener);

        // Load the initial fragment and set the initial title only when the app first starts
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container,
                    new BiodataFragment()).commit();
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Biodata"); // Initial title
            }
        }
    }
}
