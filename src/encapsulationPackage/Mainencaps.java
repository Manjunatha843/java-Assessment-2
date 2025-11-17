package encapsulationPackage;

public class Mainencaps {
    public static void main(String[] args){
        Student s=new Student();
        //setting the values
        s.setName("manju");
        s.setAge(26);
        s.setRoll_no(527);
        //getting the values
       System.out.println("the name is:"+s.getName());
        System.out.println("the age is:"+s.getAge());
        System.out.println("the roll no is:"+s.getRoll_no());

    }

}
