public abstract  class Abstraction {
    public void sum(){
        System.out.println("you can print sum");
    }
}
class Employee extends Abstraction{
    // no need to implement because there is no abstract methods
}
class Newmain{
    public static void main(String[] args){
        Employee e= new Employee();
        e.sum();
    }
}