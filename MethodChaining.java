public class MethodChaining {
    static int a = 20;
    static int b = 30;
    public static int sum(){
        int c = a+b;
        System.out.println("prints the sum :" + c);
        return c;
    }
    public static int  average() {
        int d = sum();
        System.out.println("prints the average :" + d/2);
        return d;

    } 
    public static void main(String[] args) {
        average();
    }
}