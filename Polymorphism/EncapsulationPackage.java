package Principles.Polymorphism;

import Principles.Encapsulation.Access.A;

public class EncapsulationPackage extends A{
    public EncapsulationPackage(int num, String name){
        super(num, name);
    }

   
     public static void main(String[] args) {

     // In different packages, protected members must be accessed through inheritance, not by creating an object of the superclass.

    //     A obj = new A(33, "sharma");
    //     System.out.println(obj.num);

        EncapsulationPackage obj = new EncapsulationPackage(55, "jerry");
        System.out.println(obj.num);

        // name is default access (no modifier), so:
        //     Accessible: within the same package
        //     Not accessible: from a different package, even by subclasses.
        // System.out.println(obj.name);
    }
}
