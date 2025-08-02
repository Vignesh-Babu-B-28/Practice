class Author{
    private String Authorname;
    private String email;
    private char Gender;
    public Author(String Authorname,String email, char Gender){
        this.Authorname=Authorname;
        this.email=email;
        this.Gender=Gender;
    }
        public void setName(String Authorname){
            this.Authorname=Authorname;
        }
        public void setEmail(String email){
            this.email=email;
        }
        public void setGender(char Gender){
            this.Gender=Gender;
        }
        public String getName(){
            return Authorname;
        }
        public String getEmail(){
            return email;
        }
        public char getGender(){
            return Gender; 
        }
}
class Book {
    private  String Bookname;
    private Author author;

    private int Price;
    private int Quantity;
    
    public Book (String Bookname,Author author,int Price,int Quantity){
        this.Bookname=Bookname;
        this.author=author;
        this.Price=Price;
        this.Quantity=Quantity;
    }
    public void setBookname(String Bookname){
        this.Bookname=Bookname;
    }
    public String getBookname(){
        return Bookname;
    }
    public Author getAuthor(){
        return author;
    }
    public void setPrice(int Price){
        this.Price=Price;
    }
    public int getPrice(){
        return Price;
    }
    public void setQuantity(int Quantity){
        this.Quantity=Quantity;
    }
    public int getQuantity(){
        return Quantity;
    }
} 
public class Main1{
    public static void main(String[]args){
        Author A=new Author("Vicky","vicky@gmail.com",'M');
        Book B=new Book("ABCD",A,600,50);
    
        System.out.println(B.getBookname());
        System.out.println(B.getPrice());
        System.out.println(B.getQuantity());
        System.out.println(B.getAuthor().getName());
        System.out.println(B.getAuthor().getEmail());
        System.out.println(B.getAuthor().getGender());

        B.setBookname("PQRS");
        B.setPrice(7000);
        B.setQuantity(3);
        B.getAuthor().setName("ABI");
        B.getAuthor().setEmail("abi@gmail.com");
        B.getAuthor().setGender('F');

        System.out.println("AFTER CHANGE>>");
        System.out.println(B.getBookname());
        System.out.println(B.getPrice());
        System.out.println(B.getQuantity());
        System.out.println(B.getAuthor().getName());
        System.out.println(B.getAuthor().getEmail());
        System.out.println(B.getAuthor().getGender());
    }
} 
