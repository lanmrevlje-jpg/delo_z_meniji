package com.example.delo_z_meniji;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class DetailActivity extends AppCompatActivity {

    private Movie movie;
    private long movieId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
        }
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        movieId = getIntent().getLongExtra("MOVIE_ID", -1);
        movie = MovieRepository.getInstance().getMovieById(movieId);

        if (movie != null) {
            setTitle(movie.getTitle());
            ImageView imageView = findViewById(R.id.imageViewDetail);
            TextView tvTitle = findViewById(R.id.textViewDetailTitle);
            TextView tvCategory = findViewById(R.id.textViewDetailCategory);
            TextView tvRating = findViewById(R.id.textViewDetailRating);
            TextView tvDuration = findViewById(R.id.textViewDetailDuration);
            TextView tvDescription = findViewById(R.id.textViewDetailDescription);

            imageView.setImageResource(movie.getImageResId());
            tvTitle.setText(movie.getTitle());
            tvCategory.setText("Kategorija: " + movie.getCategory());
            tvRating.setText("★ " + movie.getRating());
            tvDuration.setText("Trajanje: " + movie.getDurationMinutes() + " min");
            tvDescription.setText(movie.getDescription());
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
