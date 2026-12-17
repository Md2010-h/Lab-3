public class User {



            private String username;
            private String email;
            private Media[] purchaseMediaList = new Media[5];
            private Media[] shoppingCart= new Media[5];

            private int purchaseCount=0;
            private int cartCount=0;




    public void setUsername(String username){
        this.username=username;

    }

    public String getUsername(){
        return username;
    }

    public void setEmail(String email){
        this.email=email;

    }

    public String getEmail(){
        return email;
    }




        public void setPurchaseMediaList(Media[] purchaseMediaList){

            this.purchaseMediaList=purchaseMediaList;


        }

        public Media[] getPurchaseMediaList(){
            return purchaseMediaList;

        }

    public void setShoppingCart(Media[] shoppingCart){

                this.shoppingCart=shoppingCart;


    }

    public Media[] getShoppingCart(){
            return shoppingCart;

    }



        User(String username,String email){
            this.username=username;
            this.email=email;

        }


        public void addToCart(Media media){
        if(cartCount<shoppingCart.length){
            shoppingCart[cartCount]=media;
            cartCount++;

        }else{
            System.out.println("shopping cart is full");
        }
        }








        public void removeFromCart(Media media){


        for(int i=0; i<cartCount;i++){
            if(shoppingCart[i] == media){
                for (int j=i;j<cartCount-1;j++){
                    shoppingCart[j]=shoppingCart[j+1];
                }
                shoppingCart[cartCount-1]=null;
                cartCount--;

                return;
            }
        }
            System.out.println("Media not found");
        }


            //
            //     public void checkout(){
            //// ك
            //     }


            public void checkout() {
                for (int i = 0; i < cartCount; i++) {

                    if (shoppingCart[i] instanceof Book) {

                        Book book = (Book) shoppingCart[i];

                        book.purchase(this);

                    } else {

                        for (int j = 0; j < purchaseMediaList.length; j++) {

                            if (purchaseMediaList[j] == null) {

                                purchaseMediaList[j] = shoppingCart[i];

                                break;
                            }
                        }
                    }

                    shoppingCart[i] = null;
                }

                cartCount = 0;

            }



            }
