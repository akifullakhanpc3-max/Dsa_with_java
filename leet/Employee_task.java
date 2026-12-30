package leet;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Employee {
    private String name;
    private int age;
    private String id;
    private double sal;
    private String location;

    public Employee(String name, int age, int id, double sal, String location) {
        this.name = name;
        this.age = age;
        this.sal = sal;
        this.location = location;

        if (name.length() > 2) {
            this.id = name.substring(0, 3) + id;

            
        } else {
            this.id = name + id;
        }
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getId() {
        return id;
    }

    public double getSal() {
        return sal;
    }

    public String getLocation() {
        return location;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setSal(double sal) {
        this.sal = sal;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    @Override
    public String toString() {
        return "Employee [name=" + name + ", age=" + age + ", id=" + id + ", sal=" + sal + ", location=" + location
                + "]\n";
    }

    static int get_id(ArrayList<Employee> list) {
        int id;
        if (list.isEmpty()) {
            return 100;
        } else {
            // String ed;
            String last_id = list.get(list.size() - 1).getId();
            id = Integer.valueOf(last_id.replaceAll("[^0-9]", ""));
        }
        System.out.println(id);

        return id+1;
    }

}

public class Employee_task {
    // static int id;
    public static void main(String[] args) {
        // Comparator<Employee> com = (e1,e2)->return (e1.getAge>e2.getAge)?1:-1;

        Comparator<Employee> com = (e1, e2) -> e1.getAge() > e2.getAge() ? 1 : -1;

        // int id;
        ArrayList<Employee> list = new ArrayList<>();

        list.add(new Employee("akif", 21, Employee.get_id(list), 40000, "bengaluru"));
        list.add(new Employee("rahul", 22, Employee.get_id(list), 50000, "mysore"));
        list.add(new Employee("ra", 22, Employee.get_id(list), 50000, "mysore"));
        list.add(new Employee("rahul", 22, Employee.get_id(list), 50000, "mysore"));
        
        Collections.sort(list,com);
        System.out.println(list);

    }
}
