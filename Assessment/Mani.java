class Author {
    private String Authorname;
    private String email;
    private char Gender;

    public Author(String Authorname, String email, char Gender) {
        this.Authorname = Authorname;
        this.email = email;
        this.Gender = Gender;
    }

    public void setName(String Authorname) {
        this.Authorname = Authorname;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setGender(char Gender) {
        this.Gender = Gender;
    }

    public String getName() {
        return Authorname;
    }

    public String getEmail() {
        return email;
    }

    public char getGender() {
        return Gender;
    }
}

class Book {
    private String Bookname;
    private Author author;

    public Book(String Bookname, Author author) {
        this.Bookname = Bookname;
        this.author = author;
    }

    public void setBookname(String Bookname) {
        this.Bookname = Bookname;
    }

    public String getBookname() {
        return Bookname;
    }

    public Author getAuthor() {
        return author;
    }
}

public class Main1 {
    public static void main(String[] args) {
        Author A = new Author("Vicky", "vicky@gmail.com", 'M');
        Book B = new Book("ABCD", A);

        System.out.println(B.getBookname());
        System.out.println(B.getAuthor().getName());
    }
}
