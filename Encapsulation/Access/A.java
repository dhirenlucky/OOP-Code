package Principles.Encapsulation.Access;

public class A {
    protected int num;
    private String name;
    int[] arr;

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public A(int num, String name) {
        this.num = num;
        this.name = name;
        this.arr = new int[num];
    }

    public static void main(String[] args) {

        A ran = new A(3, "hsh");
        System.out.println(ran.arr[2]);
        System.out.println(ran.num);
        System.out.println(ran.name);
    }
}
