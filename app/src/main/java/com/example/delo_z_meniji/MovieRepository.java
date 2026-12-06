package com.example.delo_z_meniji;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MovieRepository {
    private static MovieRepository instance;
    private List<Movie> movies;

    private MovieRepository() {
        movies = new ArrayList<>();
        loadInitialData();
    }

    public static synchronized MovieRepository getInstance() {
        if (instance == null) {
            instance = new MovieRepository();
        }
        return instance;
    }

    private void loadInitialData() {
        // Akcija (Action)
        movies.add(new Movie(1, "Mad Max: Fury Road", "Akcija", "Napet akcijski spektakel v puščavi z neustavljivimi zasledovanji.", 8.1, 120, false, android.R.drawable.ic_menu_camera));
        movies.add(new Movie(2, "John Wick", "Akcija", "Upokojeni morilec se poda na maščevalni pohod za svojega psa.", 7.4, 101, true, android.R.drawable.ic_menu_camera));
        movies.add(new Movie(3, "Gladiator", "Akcija", "Zgodba o rimskem generalu, ki išče maščevanje skorumpiranemu cesarju.", 8.5, 155, false, android.R.drawable.ic_menu_camera));
        movies.add(new Movie(4, "The Dark Knight", "Akcija", "Batman se bori proti psihopatskemu zločincu Jokerju v Gotham Cityju.", 9.0, 152, true, android.R.drawable.ic_menu_camera));
        movies.add(new Movie(5, "Inception", "Akcija", "Tat, ki krade skrivnosti z vstopanjem v sanje, dobi nalogo vnosa ideje.", 8.8, 148, false, android.R.drawable.ic_menu_camera));

        // Drama
        movies.add(new Movie(6, "The Shawshank Redemption", "Drama", "Zgodba o upanju in prijateljstvu dveh zapornikov v strogi zaporniški celici.", 9.3, 142, true, android.R.drawable.ic_menu_camera));
        movies.add(new Movie(7, "Forrest Gump", "Drama", "Življenjska pot prijaznega in preprostega človeka iz Alabame skozi zgodovinske dogodke.", 8.8, 142, false, android.R.drawable.ic_menu_camera));
        movies.add(new Movie(8, "Fight Club", "Drama", "Nezadovoljni pisarniški delavec in karizmatični izdelovalec mil ustanovita klub.", 8.8, 139, false, android.R.drawable.ic_menu_camera));
        movies.add(new Movie(9, "The Godfather", "Drama", "Veličastna saga o vzponu in padcu mafijske družine Corleone.", 9.2, 175, true, android.R.drawable.ic_menu_camera));
        movies.add(new Movie(10, "Schindler's List", "Drama", "Resnična zgodba o nemškem industrialcu, ki je rešil več kot tisoč Judov.", 9.0, 195, false, android.R.drawable.ic_menu_camera));

        // Sci-Fi
        movies.add(new Movie(11, "Interstellar", "Sci-Fi", "Skupina astronavtov potuje skozi črvino v vesolju, da bi našla nov dom za človeštvo.", 8.7, 169, true, android.R.drawable.ic_menu_camera));
        movies.add(new Movie(12, "Blade Runner 2049", "Sci-Fi", "Mladi policist odkrije dolgo varovano skrivnost, ki lahko povzroči kaos.", 8.0, 164, false, android.R.drawable.ic_menu_camera));
        movies.add(new Movie(13, "The Matrix", "Sci-Fi", "Haker odkrije, da je svet, v katerem živi, simulacija, ki jo vodijo stroji.", 8.7, 136, true, android.R.drawable.ic_menu_camera));
        movies.add(new Movie(14, "Arrival", "Sci-Fi", "Lingvistikinja poskuša komunicirati z nezemljani, ki so pristali na Zemlji.", 7.9, 116, false, android.R.drawable.ic_menu_camera));
        movies.add(new Movie(15, "Dune: Part Two", "Sci-Fi", "Paul Atreides se združi s prebivalci puščavskega planeta Arrakis.", 8.6, 166, false, android.R.drawable.ic_menu_camera));
    }

    public List<Movie> getAllMovies() {
        return movies;
    }

    public List<Movie> getMoviesByCategory(String category) {
        List<Movie> filtered = new ArrayList<>();
        for (Movie m : movies) {
            if (m.getCategory().equalsIgnoreCase(category)) {
                filtered.add(m);
            }
        }
        return filtered;
    }

    public List<Movie> getFavoriteMovies() {
        List<Movie> favorites = new ArrayList<>();
        for (Movie m : movies) {
            if (m.isFavorite()) {
                favorites.add(m);
            }
        }
        return favorites;
    }

    public List<Movie> searchMovies(String query, String category) {
        List<Movie> result = new ArrayList<>();
        String q = query == null ? "" : query.toLowerCase();
        for (Movie m : movies) {
            boolean matchesCategory = (category == null || category.isEmpty() || category.equalsIgnoreCase("All") || m.getCategory().equalsIgnoreCase(category));
            boolean matchesQuery = (m.getTitle().toLowerCase().contains(q) || m.getDescription().toLowerCase().contains(q));
            if (matchesCategory && matchesQuery) {
                result.add(m);
            }
        }
        return result;
    }

    public void addMovie(Movie movie) {
        long maxId = 0;
        for (Movie m : movies) {
            if (m.getId() > maxId) maxId = m.getId();
        }
        movie.setId(maxId + 1);
        movies.add(movie);
    }

    public void updateMovie(Movie updated) {
        for (int i = 0; i < movies.size(); i++) {
            if (movies.get(i).getId() == updated.getId()) {
                movies.set(i, updated);
                break;
            }
        }
    }

    public void deleteMovie(long id) {
        movies.removeIf(m -> m.getId() == id);
    }

    public Movie getMovieById(long id) {
        for (Movie m : movies) {
            if (m.getId() == id) return m;
        }
        return null;
    }

    public void sortMovies(List<Movie> list, String sortBy) {
        if (sortBy.equals("TitleAsc")) {
            list.sort(Comparator.comparing(Movie::getTitle));
        } else if (sortBy.equals("TitleDesc")) {
            list.sort((m1, m2) -> m2.getTitle().compareTo(m1.getTitle()));
        } else if (sortBy.equals("RatingDesc")) {
            list.sort((m1, m2) -> Double.compare(m2.getRating(), m1.getRating()));
        }
    }
}
