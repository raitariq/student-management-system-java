package model;

public class Student extends Person{
    private int id;
    private String course;
    private double fee;

    public Student(){

    }
    public Student(int id,String name, int age, String course, double fee){
        super(name,age);
        this.id=id;
        this.course=course;
        this.fee=fee;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    @Override
    public String toString(){
        return "Student{"+
                "id="+id+
                ", name='"+getName()+'\''+
                ", age="+getAge()+
                ", course='"+course+'\''+
                ", fee="+fee+'}';
    }
}
