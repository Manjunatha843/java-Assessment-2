package accessModifiers;

public class person {
    //public access modifier can be accessed in different class  and different package
    public int age;
    //private access modifier can be accessed in same class only
    private String name="raju";
    //default access modifier is accessed in different class but not in different package
    int rollno;
    // protected access modifier is accessed in different class and different package but inheritance is compulsory
    protected String adress;

}
