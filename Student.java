public class Student {
    private String name;
    private int age;
    private double marks;

    public Student(String name,int age,double marks) {
        this.name = name;
        this.age= age;
        this.marks = marks;
    }
    public void displayDetials(){
        System.out.println("Name:" + name + ",Age :" + age + ",Marks" + marks);
    }
}