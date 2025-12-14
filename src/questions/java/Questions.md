- What are the concepts of OOP ? 

- Through what are they represented in Java ? 

- What's the difference between an `Interface` and an class marked as `Abstract` ? 

- What are the implication of using the key word `final`, where and the effect ? 

- Do we have multiple inheritance ? explain you point

- What do we mean by `Immutability` ? How can we define immutable objects, where do they comme handy ? 

- Is there any difference between the operator `==` and the `equals()` ? 

- When objects have the same value returned by `hashCode()` does that mean they are equal ?

- Code A: 
```java

    import java.util.*;

    public class Main {
        public static void main(String[] args) {
            List<String> names = new ArrayList<>();
            names.add("Alice");
            names.add("Bob");
            names.add("Alice");

            Set<String> collection = new HashSet<>(names);

            Map<String, Integer> map = new HashMap<>();
            for (String name : names) {
                map.put(name, map.getOrDefault(name, 0) + 1);
            }

            System.out.println(collection);
            System.out.println(map);
        }   
    }
```

- Code B: 
```java
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);

        numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n);
    }
}
```

- Code C: 
```java
import java.util.*;
class Employee {
    String name;
    String department;
    double salary;

    Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    double getSalary() {
        return salary;
    }

    String getDepartment() {
        return department;
    }
}


public class Main {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("A", "IT", 60000),
                new Employee("B", "HR", 40000),
                new Employee("C", "IT", 80000)
        );

        double avgSalary = employees.stream()
                .filter(e -> e.getDepartment().equals("IT"))
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0);

        System.out.println(avgSalary);
    }
}
```

- Code D : 
```java
class Animal {
    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.sound();
    }
}
```
- Code E : 
```java
class Parent {
    Parent() {
        System.out.println("Parent constructor");
    }
}

class Child extends Parent {
    Child() {
        System.out.println("Child constructor");
    }
}

public class Test {
    public static void main(String[] args) {
        new Child();
    }
}
```
- Code F:
```java
import java.util.*;

class User {
    int id;
    String name;

    User(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class TestUser {
    public static void main(String[] args) {
        Set<User> users = new HashSet<>();
        users.add(new User(1, "Alice"));
        users.add(new User(1, "Alice"));

        System.out.println(users.size());
    }
}
```
- Code G
```java
class Counter {
    int count = 0;

    void increment() {
        count++;
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println(counter.count);
    }
}
```