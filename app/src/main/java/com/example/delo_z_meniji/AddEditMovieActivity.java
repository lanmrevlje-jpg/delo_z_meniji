package com.example.delo_z_meniji;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddEditMovieActivity extends AppCompatActivity {

    private EditText etTitle, etCategory, etDescription, etRating, etDuration;
    private long movieId = -1;
    private Movie editingMovie = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_movie);

        etTitle = findViewById(R.id.editTextTitle);
        etCategory = findViewById(R.id.editTextCategory);
        etDescription = findViewById(R.id.editTextDescription);
        etRating = findViewById(R.id.editTextRating);
        etDuration = findViewById(R.id.editTextDuration);
        Button btnSave = findViewById(R.id.buttonSave);

        movieId = getIntent().getLongExtra("MOVIE_ID", -1);
        if (movieId != -1) {
            editingMovie = MovieRepository.getInstance().getMovieById(movieId);
            if (editingMovie != null) {
                setTitle("Uredi film");
                etTitle.setText(editingMovie.getTitle());
                etCategory.setText(editingMovie.getCategory());
                etDescription.setText(editingMovie.getDescription());
                etRating.setText(String.valueOf(editingMovie.getRating()));
                etDuration.setText(String.valueOf(editingMovie.getDurationMinutes()));
            }
        } else {
            setTitle("Dodaj nov film");
        }

        btnSave.setOnClickListener(v -> saveMovie());
    }

    private void saveMovie() {
        String title = etTitle.getText().toString().trim();
        String category = etCategory.getText().toString().trim();
        String desc = etDescription.getText().toString().trim();
        String ratingStr = etRating.getText().toString().trim();
        String durationStr = etDuration.getText().toString().trim();

        if (title.isEmpty() || category.isEmpty() || desc.isEmpty() || ratingStr.isEmpty() || durationStr.isEmpty()) {
            Toast.makeText(this, "Izpolnite vsa polja!", Toast.LENGTH_SHORT).show();
            return;
        }

        double rating = Double.parseDouble(ratingStr);
        int duration = Integer.parseInt(durationStr);

        if (editingMovie != null) {
            editingMovie.setTitle(title);
            editingMovie.setCategory(category);
            editingMovie.setDescription(desc);
            editingMovie.setRating(rating);
            editingMovie.setDurationMinutes(duration);
            MovieRepository.getInstance().updateMovie(editingMovie);
        } else {
            Movie newMovie = new Movie(0, title, category, desc, rating, duration, false, android.R.drawable.ic_menu_camera);
            MovieRepository.getInstance().addMovie(newMovie);
        }

        Toast.makeText(this, R.string.msg_saved, Toast.LENGTH_SHORT).show();
        finish();
    }
}
