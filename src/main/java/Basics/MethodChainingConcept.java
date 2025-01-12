package Basics;

public class MethodChainingConcept {


    public MethodChainingConcept printName(String name)
    {
        System.out.println("The Name is " +name);
        return this;
    }

    public MethodChainingConcept printAge(int Age)
    {
        System.out.println("The Age is " +Age);
        return this;
    }

    public static void main(String[] args) {

        MethodChainingConcept mcc= new MethodChainingConcept();

        mcc.printAge(29).printName("Mayur");
    }
}
