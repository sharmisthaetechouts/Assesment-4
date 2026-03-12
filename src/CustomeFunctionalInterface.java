
//functional interface makes sure that it should have only one abstract method

interface Calculator{
    int add(int a,int b);
}
public class CustomeFunctionalInterface {

    public static void main(String[] args) {
        Calculator obj1=(a,b)->a+b;
        System.out.println(obj1.add(3,9));

    }
}
