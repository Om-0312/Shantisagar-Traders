package com.rakmo.shantisagartrader;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {
    BottomNavigationView bnView;
    private FragmentManager fragmentManager;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        sharedPreferences = getSharedPreferences("com.rakmo.shantisagartrader.SplashActivity.AppSettings", MODE_PRIVATE);
        boolean isDarkMode = sharedPreferences.getBoolean("DarkMode", false);

        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }

        setContentView(R.layout.activity_main);

        bnView = findViewById(R.id.bnView);
        fragmentManager = getSupportFragmentManager();

        // Set the initial fragment (Home)
        loadFragment(new HomeFragment(), false);
        bnView.setSelectedItemId(R.id.home);

        bnView.setOnItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.home) {
                    loadFragment(new HomeFragment(), false);
                    return true;
                } else if (itemId == R.id.search) {
                    loadFragment(new SearchFragment(), true);
                    return true;
                } else if (itemId == R.id.cart) {
                    loadFragment(new CartFragment(), true);
                    return true;
                } else if (itemId == R.id.menu) {
                    loadFragment(new MenuFragment(), true);
                    return true;
                } else if (itemId == R.id.profile) {
                    loadFragment(new My_ProfileFragment(), true);
                    return true;
                }
                return false;
            }
        });
    }

    @Override
    public void onBackPressed() {
        if (fragmentManager.getBackStackEntryCount() > 0) {
            fragmentManager.popBackStackImmediate();
            updateBottomNavigationSelection();
        } else {
            Fragment currentFragment = fragmentManager.findFragmentById(R.id.container);
            if (currentFragment instanceof HomeFragment) {
                finish();
            } else {
                loadFragment(new HomeFragment(), false);
                bnView.setSelectedItemId(R.id.home);
            }
        }
    }

    private void loadFragment(Fragment fragment, boolean addToBackStack) {
        String tag = fragment.getClass().getSimpleName();
        boolean fragmentPopped = fragmentManager.popBackStackImmediate(tag, 0);

        if (!fragmentPopped && fragmentManager.findFragmentByTag(tag) == null) {
            FragmentTransaction transaction = fragmentManager.beginTransaction();
            transaction.replace(R.id.container, fragment, tag);

            if (addToBackStack) {
                transaction.addToBackStack(tag);
            }

            transaction.commit();
        }
    }

    private void updateBottomNavigationSelection() {
        Fragment currentFragment = fragmentManager.findFragmentById(R.id.container);
        if (currentFragment instanceof HomeFragment) {
            bnView.setSelectedItemId(R.id.home);
        } else if (currentFragment instanceof SearchFragment) {
            bnView.setSelectedItemId(R.id.search);
        } else if (currentFragment instanceof CartFragment) {
            bnView.setSelectedItemId(R.id.cart);
        } else if (currentFragment instanceof MenuFragment) {
            bnView.setSelectedItemId(R.id.menu);
        } else if (currentFragment instanceof My_ProfileFragment) {
            bnView.setSelectedItemId(R.id.profile);
        }
    }
}
