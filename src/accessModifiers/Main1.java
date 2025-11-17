package accessModifiers;

public class Main1 {
    public static void main(String[] args){
        person p=new person();
        //see we are accessing the age roll no and adress in different class
        // we are not accessing name in different class
        //similarly we can access in different package
        p.age=10;
        p.rollno=24;
        p.adress="hyderabad";
        System.out.println(p.adress+":"+p.rollno+":"+p.age);
    }

}
