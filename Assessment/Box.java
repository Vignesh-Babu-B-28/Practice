class Box{
    int height;
    int width;
    int depth;
    Box(int height,int width,int depth){
        this.height=height;
        this.width=width;
        this.depth=depth;
    }
    int volume(){
        int v=height*width*depth;
        return v;
    }
    public static void main(String[]args){
        Box o=new Box(5,12,23);
        System.out.println ("Volume: "+o.volume());
    }
}