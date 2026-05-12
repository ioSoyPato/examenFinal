public class TestMoviePlaylist {
    static void main(String[] args) {
        MoviePlaylist listaPeliculas = new MoviePlaylist("Guillermo del Toro");
        listaPeliculas.addMovieToStart("Frankenstein");
        listaPeliculas.addMovieToStart("Chronos");
        listaPeliculas.addMovieToStart("La cumbre escarlata");

        String first = listaPeliculas.getFirstMovie();

        System.out.println("Primera película para ver: " + first);

        System.out.println(listaPeliculas.removeMovie("Chronos"));
        System.out.println(listaPeliculas);
    }
}
