import java.util.ArrayList;
import java.util.List;

public class Music extends Media{


            private String artist;



            Music(){

            }


    public Music(String artist, String title, String auteur, String ISBN, double price) {

        super(title, auteur, ISBN, price);
        this.artist = artist;

    }

            public void setArtist(String artist){
                this.artist=artist;

            }

            public String getArtist(){
                return artist;
            }


        public void listen(User user){
            System.out.println(user.getUsername() + " is listening to " + getTitle());


        }



    public String getMediaType(){

                if(getPrice()>=10){
                    return "Premium Music";
                }else {
                    return "Music";
                }
    }

    public String toString() {
        return super.toString() + "artist " + artist;
    }


    // comment
    public List<Music> generatePlaylist(List<Music> musicCatalog){

        ArrayList<Music> similarMusic = new ArrayList<>();

        for (int i = 0; i < musicCatalog.size(); i++) {
            if (musicCatalog.get(i).getAuteur().equals(getAuteur())) {
                similarMusic.add(musicCatalog.get(i));

            }

        }
        return similarMusic;
    }





}
