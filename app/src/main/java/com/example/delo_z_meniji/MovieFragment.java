package com.example.delo_z_meniji;

import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MovieFragment extends Fragment {

    private static final String ARG_CATEGORY = "category";
    private String category;
    private RecyclerView recyclerView;
    private MovieAdapter adapter;
    private List<Movie> movies;
    private boolean isGrid = false;

    public static MovieFragment newInstance(String category) {
        MovieFragment fragment = new MovieFragment();
        Bundle args = new Bundle();
        args.putString(ARG_CATEGORY, category);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            category = getArguments().getString(ARG_CATEGORY);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_movie, container, false);
        recyclerView = view.findViewById(R.id.recyclerViewMovies);

        loadMovies();

        adapter = new MovieAdapter(movies, movie -> {
            Intent intent = new Intent(getActivity(), DetailActivity.class);
            intent.putExtra("MOVIE_ID", movie.getId());
            startActivity(intent);
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        return view;
    }

    public void loadMovies() {
        MovieRepository repo = MovieRepository.getInstance();
        if ("Priljubljeno".equals(category)) {
            movies = repo.getFavoriteMovies();
        } else if ("All".equals(category) || category == null) {
            movies = repo.getAllMovies();
        } else {
            movies = repo.getMoviesByCategory(category);
        }
        if (adapter != null) {
            adapter.updateList(movies);
        }
    }

    public void toggleLayoutManager() {
        isGrid = !isGrid;
        if (isGrid) {
            recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        } else {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
    }

    public void filter(String query) {
        MovieRepository repo = MovieRepository.getInstance();
        if ("Priljubljeno".equals(category)) {
            movies = repo.getFavoriteMovies();
            // apply search filter
            if (query != null && !query.isEmpty()) {
                movies.removeIf(m -> !m.getTitle().toLowerCase().contains(query.toLowerCase()));
            }
        } else {
            movies = repo.searchMovies(query, category);
        }
        if (adapter != null) {
            adapter.updateList(movies);
        }
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        // Handle context menu actions
        int position = item.getGroupId();
        Movie movie = adapter != null ? adapter.getMovieAt(position) : null;
        if (movie == null) return super.onContextItemSelected(item);

        switch (item.getItemId()) {
            case 101: // Edit
                Intent editIntent = new Intent(getActivity(), AddEditMovieActivity.class);
                editIntent.putExtra("MOVIE_ID", movie.getId());
                startActivity(editIntent);
                return true;
            case 102: // Share
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_SUBJECT, movie.getTitle());
                shareIntent.putExtra(Intent.EXTRA_TEXT, "Priporočam film: " + movie.getTitle() + " - " + movie.getDescription());
                startActivity(Intent.createChooser(shareIntent, "Deli film"));
                return true;
            case 103: // Delete
                new AlertDialog.Builder(getContext())
                    .setTitle(R.string.dialog_delete_title)
                    .setMessage(R.string.dialog_delete_message)
                    .setPositiveButton(R.string.dialog_delete_confirm, (dialog, which) -> {
                        MovieRepository.getInstance().deleteMovie(movie.getId());
                        loadMovies();
                        Toast.makeText(getContext(), R.string.msg_deleted, Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton(R.string.dialog_delete_cancel, null)
                    .show();
                return true;
            case 104: // Favorite
                movie.setFavorite(!movie.isFavorite());
                MovieRepository.getInstance().updateMovie(movie);
                loadMovies();
                return true;
            case 105: // Copy
                ClipboardManager clipboard = (ClipboardManager) requireContext().getSystemService(Context.CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("Movie Title", movie.getTitle() + ": " + movie.getDescription());
                clipboard.setPrimaryClip(clip);
                Toast.makeText(getContext(), R.string.msg_copied, Toast.LENGTH_SHORT).show();
                return true;
            default:
                return super.onContextItemSelected(item);
        }
    }
}
