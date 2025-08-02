class Author{
    Author(String name,String email,char gender){
        System.out.println(name+" "+email+" "+gender);
    }
    public static void main(String[]args){
        Author a=new Author("Vicky","vignesh@gmail.com",'M');
    }
}