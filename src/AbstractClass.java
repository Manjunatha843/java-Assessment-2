//this is aabstract class having abstract method
public  abstract class AbstractClass {
    public abstract void sum();
}
//this class provide the implementation for the abstract method by extending the base class
class Adding extends AbstractClass{
    public void sum(){
        System.out.println("perform sum operation");
    }
}
//this class print the sum method output
//overall this is about abstraction
class main{
    public static void main(String[] args){
        Adding a=new Adding();
        a.sum();
    }
}
