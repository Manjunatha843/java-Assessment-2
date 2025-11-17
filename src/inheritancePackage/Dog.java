package inheritancePackage;

public class Dog extends Animal{
    public Dog(){
        //here super is internally calling the parent class constructor
        super();
        System.out.println("subclass calling dog to bark");
    }
}

