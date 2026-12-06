package com.example.delo_z_meniji;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    private List<Movie> movieList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Movie movie);
    }

    public MovieAdapter(List<Movie> movieList, OnItemClickListener listener) {
        this.movieList = movieList;
        this.listener = listener;
    }

    public void updateList(List<Movie> newList) {
        this.movieList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_movie, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movieList.get(position);
        holder.title.setText(movie.getTitle());
        holder.category.setText(movie.getCategory());
        holder.description.setText(movie.getDescription());
        holder.rating.setText("★ " + movie.getRating());
        holder.imageView.setImageResource(movie.getImageResId());
        holder.favoriteBadge.setVisibility(movie.isFavorite() ? View.VISIBLE : View.GONE);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(movie);
            }
        });

        // Register for context menu
        holder.itemView.setOnCreateContextMenuListener((menu, v, menuInfo) -> {
            menu.setHeaderTitle(movie.getTitle());
            menu.add(holder.getAdapterPosition(), 101, 0, R.string.context_edit);
            menu.add(holder.getAdapterPosition(), 102, 1, R.string.context_share);
            menu.add(holder.getAdapterPosition(), 103, 2, R.string.context_delete);
            menu.add(holder.getAdapterPosition(), 104, 3, R.string.context_favorite);
            menu.add(holder.getAdapterPosition(), 105, 4, R.string.context_copy);
        });
    }

    @Override
    public int getItemCount() {
        return movieList.size();
    }

    public Movie getMovieAt(int position) {
        if (position >= 0 && position < movieList.size()) {
            return movieList.get(position);
        }
        return null;
    }

    public static class MovieViewHolder extends RecyclerView.ViewHolder {
        TextView title, category, description, rating, favoriteBadge;
        ImageView imageView;

        public MovieViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.textViewTitle);
            category = itemView.findViewById(R.id.textViewCategory);
            description = itemView.findViewById(R.id.textViewDescription);
            rating = itemView.findViewById(R.id.textViewRating);
            favoriteBadge = itemView.findViewById(R.id.textViewFavorite);
            imageView = itemView.findViewById(R.id.imageViewMovie);
        }
    }
}
