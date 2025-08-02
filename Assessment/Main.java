class Animal{
    void eat(String n){
        System.out.println(n);
    }
    void sleep(){
        System.out.println("SLEEPING>>");
    }
}
class Bird extends Animal{
    void fly(){
        System.out.println("FLYING>>");
    }
}
class Main{
    public static void main(String[]args){
        Animal o=new Animal();
        o.eat("EATING");
        o.sleep();
        Bird o1=new Bird();
        o1.eat("EEEE");
        o1.sleep();
        o1.fly();
    }
}