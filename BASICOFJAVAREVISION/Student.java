public class Student {
    int age;
    int roll_no;
    String name;
    public static void main(String[] args) {
        Student s=new Student();
        s.age=20;
        s.name="rohit";
        s.roll_no=40;
        System.out.println(s.name);
        System.out.println(s.age);
        System.out.println(s.roll_no);
    }
}
