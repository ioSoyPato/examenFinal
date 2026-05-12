import java.util.LinkedList;

public class MoviePlaylist {
    private LinkedList<String> playlist = new LinkedList<>();
    private String owner;

    public MoviePlaylist(String owner){
        this.owner = owner;
    }

    public LinkedList<String> getPlaylist() {
        return playlist;
    }

    public String getOwner() {
        return owner;
    }

    public void addMovieToStart(String title){
        playlist.addFirst(title);
    }

    public void addMovieToEnd(String title){
        playlist.addLast(title);
    }

    public boolean removeMovie(String title){
        return playlist.remove(title);
    }

    public String getFirstMovie(){
        return this.getPlaylist().getFirst();
    }

    public String getLastMovie(){
        return this.getPlaylist().getLast();
    }

    public int getTotalMovies(){
        return this.getPlaylist().size();
    }

    @Override
    public String toString() {
        return String.format("Playlist de %s: ", this.owner) +
                getPlaylist();
    }
}
