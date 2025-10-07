package qlsv;

public class Student {
    private int id;
    private String name;
    private int age;
    private String className;

    public Student(int id, String name, int age, String className) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.className = className;
    }

    public Student(String name, int age, String className) {
        this.name = name;
        this.age = age;
        this.className = className;
    }

    // getter - setter
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getClassName() { return className; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setClassName(String className) { this.className = className; }
}
