class Calculator{
    static int powerInt(int num1,int num2){
        int power=(int)Math.pow(num1,num2);
        return power;
    }
    static double powerDouble(double num1,double num2){
        double power=Math.pow(num1,num2);
        return power;
    }
    public static void main(String[]args){
        Calculator c=new Calculator();
        // int result=c.powerInt(2,3);
        // double result2=c.powerDouble(2.0,3.0);
        // int intResult = Calculator.powerInt(2, 3);
        // double doubleResult = Calculator.powerDouble(2.5, 3.5);
        c.powerInt(2,3);
        System.out.println(c.powerInt(2,3));
        System.out.println(c.powerDouble(2.0,3.0));
    }
}