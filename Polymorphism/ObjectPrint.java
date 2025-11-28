package Principles.Polymorphism;

public class ObjectPrint {
     int num;

    public ObjectPrint(int num) {
        this.num = num;
    }

   @Override
    public String toString() {
        return "ObjectPrint{" +
                "num=" + num +
                '}';
    }

    public static void main(String[] args) {
        ObjectPrint obj = new ObjectPrint(54);

        System.out.println(obj);  // whenever we try to print obj it will always print classname with hashcode if override is not used
        System.out.println(obj.num);
    }
}
