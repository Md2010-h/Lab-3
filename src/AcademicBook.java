public class AcademicBook extends Book{

            private String subject;


    AcademicBook(){

    }
    public AcademicBook(String subject,int stock, String title,String auteur,String ISBN,double price){
        super(stock, title,auteur, ISBN, price);

        this.subject=subject;
    }

    public void setSubject(String subject){

        this.subject=subject;


    }

    public String getSubject(){
        return subject;

    }

        public String getMediaType(){

        if(isBestseller()==true){
            return "Bestselling AcademicBook";
        }else{
            return "AcademicBook";
        }


        }

    @Override
    public String toString() {
        return super.toString() + " subject "+subject;
    }
}
