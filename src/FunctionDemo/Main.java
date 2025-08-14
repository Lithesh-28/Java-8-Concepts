package FunctionDemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class Main {
    public static void main(String[] args) {

        Function<String,Integer> function1 = x -> x.length();
        Function<String,String> function2 = s -> s.substring(0,3);
        Function<List<Student>, List<Student>> StudentsWithLit = li ->{
            List<Student> result = new ArrayList<>();
            for(Student S : li){
                if(function2.apply(S.getName()).equalsIgnoreCase("lit")){
                    result.add(S);
                }
            }
            return result;
        };

        Student s1 = new Student(1,"lithesh");
        Student s2 = new Student(2,"litin");
        Student s3 = new Student(3,"pavan");
        Student s4 = new Student(4,"chiru");

        List<Student> students = Arrays.asList(s1, s2, s3, s4);
        List<Student> filteredStudents = StudentsWithLit.apply(students);
        System.out.println(filteredStudents);

    }

    private static class Student{

        private int id;
        private String name;

        public Student(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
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
}
