public class Store {

        private User [] user = new User[5];
        private Media [] media = new Media[5];

        private int userCount = 0;
        private int mediaCount = 0;


//
//    public void setMedia(Media[] media) {
//        this.media = media;
//    }



    public void addUser(User user){

        if(userCount<this.user.length){
            this.user[userCount] = user;
            userCount++;

        }else{
            System.out.println("User list is full");
        }

    }

    public void addMedia(Media media){

        if(mediaCount<this.media.length){
            this.media[mediaCount] = media;
            mediaCount++;

        }else{
            System.out.println("Media list is full");
        }

    }




                public User[] displayUsers(){
        for (int i=0;i<userCount;i++){
            System.out.println(user[i].getUsername());
            System.out.println(user[i].getEmail());
        }
        return user;
                }
    public Media[] displayMedias(){
        for (int i=0;i<mediaCount;i++){
            System.out.println(media[i].toString());
        }
        return media;
    }

    // اضافة ميثود سيرش بوك مكانها هنا فقط


    public Book searchBook(String title){


        for(int i = 0; i < mediaCount; i++){

            if(media[i] instanceof Book){

                if(media[i].getTitle().equalsIgnoreCase(title)){

                    return (Book) media[i];

                }
            }
        }

        return null;

    }





}
