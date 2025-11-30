class Student {
    String name;
    int age;
    Student(String n, int a) {
        name = n;
        age = a;
    }
    void display() {
        System.out.println("Name:"+name+",Age:"+age);
    }
}
public class Constructorgirish{
    public class girish{
    public static void main(String[] args){
    Student s1 = new Student();
    s1.name = "GIRISH";
    s1.age = 19;
    s1.display();
    }
}