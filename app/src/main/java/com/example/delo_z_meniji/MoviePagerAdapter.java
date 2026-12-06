package com.example.delo_z_meniji;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class MoviePagerAdapter extends FragmentStateAdapter {

    private final String[] categories = {"Akcija", "Drama", "Sci-Fi", "Priljubljeno"};

    public MoviePagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return MovieFragment.newInstance(categories[position]);
    }

    @Override
    public int getItemCount() {
        return categories.length;
    }

    public String getCategoryTitle(int position) {
        return categories[position];
    }
}
