public class Novel extends Book{


        private String genre;



        Novel(){

        }
        Novel(String genre,int stock, String title, String auteur, String ISBN, double price){
                super(stock, title,auteur, ISBN, price);

                this.genre=genre;





        }

        public void setGenre(String genre){

                this.genre=genre;


        }

        public String getGenre(){
                return genre;

        }


        public String getMediaType(){

                if(isBestseller() == true){
                        return "Bestselling Novel";
                }else{
                        return "Novel";
                }

        }

        @Override
        public String toString() {
                return super.toString() + "the Novel "+ genre;
        }
}
