class Me{
    private String name;
    public Me(String name){
        this.name=name;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
}
class Testme{
    public static void main(String []args){
        Me m=new Me("VICKYYYYY");
        m.setName("VICKY...");
        System.out.println(m.getName());
    }
}