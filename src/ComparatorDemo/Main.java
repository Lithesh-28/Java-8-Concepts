package ComparatorDemo;

import java.util.*;

public class Main {
    public static void main(String[] args) {
//        List<Integer> ll = new ArrayList<>();
//        ll.add(10);
//        ll.add(30);
//        ll.add(50);
//        ll.add(5);
//        ll.add(2);
//
//        Collections.sort(ll, (a,b)-> b - a);
//        System.out.println(ll);
//
//        Set<Integer> s = new TreeSet<>();
//        s.add(22);
//        s.add(1);
//        s.add(5);
//        System.out.println("Before sorting "+s);
//        Set<Integer> ss = new TreeSet<>((a,b) -> b- a);
//        ss.add(22);
//        ss.add(1);
//        ss.add(5);
//        System.out.println("After sorting "+ss);

    Student s1 = new Student(2,"lithesh");
    Student s2 = new Student(10,"pavan");
    Student s3 = new Student(22,"chiru");
    Student s4 = new Student(1,"kiru");

    List<Student> a = new ArrayList<Student>();
    a.add(s1);
    a.add(s2);
    a.add(s3);
    a.add(s4);

    Collections.sort(a,(a1,b) -> b.id - a1.id);
        System.out.println(a);

    }
}

class Student{
    int id;
    String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student[" +
                "id=" + id +
                ", name='" + name + '\'' +
                ']';
    }
}
