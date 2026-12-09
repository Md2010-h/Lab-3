import java.util.ArrayList;
import java.util.List;

public class Movie extends Media {


    private int duration;


    Movie() {


    }


    public Movie(int duration, String title, String auteur, String ISBN, double price) {

        super(title, auteur, ISBN, price);
        this.duration = duration;

    }


    public void setDuration(int duration) {

        this.duration = duration;


    }

    public int getDuration() {
        return duration;

    }


    public


    @Override
     String toString() {
        return super.toString() + "duration " + duration;
    }


    @Override
    public String getMediaType() {

        if (duration >= 120) {
            return "Long Movie";

        } else {
            return "Movie";
        }
    }

    public List<Movie> recommendSimilarMovies(List<Movie> movieCatalog) {

        ArrayList<Movie> similarMovies = new ArrayList<>();

        for (int i = 0; i < movieCatalog.size(); i++) {
            if (movieCatalog.get(i).getAuteur().equals(getAuteur())) {
                similarMovies.add(movieCatalog.get(i));

            }

        }


        return similarMovies;


    }



    public void watch(User user){

    Media[] purchased = user.getPurchaseMediaList();

     for(int i = 0; i < purchased.length; i++){

       if(purchased[i] == null){

        purchased[i] = this;

             return;
            }
    }

        System.out.println("Purchase list is full");




    }



}
