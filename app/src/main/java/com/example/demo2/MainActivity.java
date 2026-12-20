package com.example.demo2;

import android.graphics.Color;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private CoordinatorLayout coordinator;
    private ViewPager2 viewPager;
    private TabLayout tabLayout;
    private CollapsingToolbarLayout collapsing;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        drawerLayout = findViewById(R.id.drawerLayout);
        coordinator = findViewById(R.id.coordinator);
        viewPager = findViewById(R.id.viewPager);
        tabLayout = findViewById(R.id.tabLayout);
        collapsing = findViewById(R.id.collapsing);

        Toolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationIcon(R.drawable.ic_menu);
        toolbar.setNavigationOnClickListener(v ->
                drawerLayout.openDrawer(GravityCompat.START));

        collapsing.setTitle(getString(R.string.app_name));
        collapsing.setExpandedTitleColor(Color.WHITE);
        collapsing.setCollapsedTitleTextColor(Color.WHITE);

        viewPager.setAdapter(new MainPagerAdapter(this));
        viewPager.setOffscreenPageLimit(3);

        String[] titles = {
                getString(R.string.tab_persons),
                getString(R.string.tab_text),
                getString(R.string.tab_info)
        };
        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> tab.setText(titles[position])).attach();

        NavigationView navigationView = findViewById(R.id.navigationView);
        navigationView.setNavigationItemSelectedListener(this::onNavItemSelected);

        findViewById(R.id.fab).setOnClickListener(v ->
                Snackbar.make(coordinator, R.string.fab_clicked, Snackbar.LENGTH_INDEFINITE)
                        .setAction(R.string.action_undo, v2 ->
                                Snackbar.make(coordinator, R.string.undo_clicked, Snackbar.LENGTH_SHORT).show())
                        .show());
    }

    private boolean onNavItemSelected(@NonNull MenuItem item) {
        drawerLayout.closeDrawers();

        int id = item.getItemId();
        if (id == R.id.nav_persons) {
            viewPager.setCurrentItem(0, true);
            return true;
        } else if (id == R.id.nav_text) {
            viewPager.setCurrentItem(1, true);
            return true;
        } else if (id == R.id.nav_info) {
            viewPager.setCurrentItem(2, true);
            return true;
        }
        return false;
    }
}