
public class Book extends Media{


            private int stock;
            private Review  [] review = new Review[5] ;
            private int reviewCount;



            public Book(){

            }

            // Review review
            public Book(int stock, String title,String auteur,String ISBN,double price) {

                super(title,auteur,ISBN,price);

                this.stock=stock;

            }



    public void setStock(int stock){

        this.stock=stock;



    }

    public int getStock(){
        return stock;

    }

        // comment
    //    public void setReview(Review[] review){
    //
    //// ك
    //
    //    }
    //
        public void setReview(Review[] review) {
            reviewCount = 0;
            this.review = new Review[5];

            for (int i = 0; i < review.length; i++) {

                if (review[i] != null && reviewCount < 5) {

                    this.review[reviewCount] = review[i];
                    reviewCount++;

                }
            }
        }




    public Review[] getReview(){
        return review;

    }

    public void addReview(Review r) {

                if(reviewCount<review.length){
                review[reviewCount]=r;
                reviewCount++;
                }else{
                    System.out.println("sorry there is no space to add review");
                }

    }


            public double getAverageRating(){

                double sumRating=0;
                if(reviewCount==0) {
                    return 0;
                }
                    for (int i = 0; i < reviewCount; i++) {
                        sumRating = review[i].getRating() + sumRating;
                    }

                return sumRating/reviewCount;
            }



                public boolean isBestseller(){
                        boolean bestSeller=true;
                if(getAverageRating()>= 4.5){
                    bestSeller=true;
                }else{
                    bestSeller=false;
                }
                    return bestSeller;
                    }

        // comment




    public void restock(int quantity){

                stock = stock + quantity;
        System.out.println("restock successful");
    }







    public void purchase(User user) {

        if(stock > 0){

        Media[] purchased = user.getPurchaseMediaList();

    for(int i = 0; i < purchased.length; i++){
                        if(purchased[i] == null){
                purchased[i] = this;
                     stock = stock - 1;

                      return;
                        }
                    }
       System.out.println("Purchase list is full");

                }else{
                    System.out.println("out of stock");
                }


            }




                    public String getMediaType() {

                        if(isBestseller()==true){
                            return "Bestselling Book";
                        }else{
                            return "Book";
                        }


                    }


                public String toString() {

                    return super.toString() + "the stock: "+stock ;

                }






}
