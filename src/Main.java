//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.ArrayList;
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.


            Media m1 = new Media("programming","Tuwaiq academy","333",580);
            System.out.println(m1.toString());
            m1.setPrice(590);
            System.out.println(m1.toString());
            System.out.println(m1.getMediaType());

// book
    Book b1 = new Book(10,"Java","Ahmed","123",50);



            Review r1 = new Review("mohammed",5,"good content");
            System.out.println(r1);
            b1.addReview(r1);
            System.out.println(r1.toString());

            Review r2 = new Review("ahmed",4,"good book");
            b1.addReview(r2);



            System.out.println(b1.getAverageRating());
            System.out.println(b1.isBestseller());
            System.out.println(b1.getMediaType());

                b1.setStock(10);
                b1.restock(5);
                System.out.println(b1.getStock());


            Novel n1 = new Novel("Action",5,"Story","Ali","111",40);
            System.out.println(n1.toString());
            System.out.println(n1.getMediaType());

                    AcademicBook a1 = new AcademicBook("IT",5,"OOP","Ahmed","222",80);
                    System.out.println(a1.toString());
                    System.out.println(a1.getMediaType());


            Movie movie1 = new Movie(150,"Inception","malek","444",30);
            System.out.println(movie1.toString());
            System.out.println(movie1.getMediaType());




            Music music1 = new Music("saeed","Hello","saeed","555",15);
            System.out.println(music1.toString());
            System.out.println(music1.getMediaType());



            // user
            User u1 = new User("Mohammed","m@gmail.com");

            b1.purchase(u1);
            System.out.println(b1.getStock());

            movie1.watch(u1);
            music1.listen(u1);

            u1.addToCart(b1);
            u1.addToCart(movie1);
            u1.removeFromCart(movie1);



            //store
            Store s1 = new Store();

            s1.addUser(u1);
            s1.addMedia(b1);
            s1.addMedia(n1);
            s1.addMedia(a1);
            s1.addMedia(movie1);
            s1.addMedia(music1);

                s1.displayUsers();
                s1.displayMedias();


    ArrayList<Movie> movies = new ArrayList<>();
    movies.add(movie1);

    System.out.println(movie1.recommendSimilarMovies(movies));


    ArrayList<Music> music = new ArrayList<>();
    music.add(music1);

    System.out.println(music1.generatePlaylist(music));

}



