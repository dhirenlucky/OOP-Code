package Principles.Encapsulation.Access;

public class SubClass extends A{
     public SubClass(int num, String name) {
        super(num, name);
    }

    public static void main(String[] args) {
        SubClass obj = new SubClass(45, "Kunal Kushwaha");
        int n = obj.num;
        System.out.println(n);
        System.out.println(obj.num);
        System.out.println(obj instanceof A);
        System.out.println(obj instanceof Object);
        System.out.println(obj instanceof SubClass);
    }
  
}
