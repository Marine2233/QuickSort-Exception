package sortExceptions.exception;

public class Student {
    private String name;
    private int age;
    private int mark;

    public Student(int age, String name) {
        if (age > 0) this.age = age;
        else throw new IllegalArgumentException("возраст не может быть отрицательным.");
        this.name = name;
    }

    public Student(String name, int mark) throws InvalidScoreException {
        if (mark < 1 || mark> 5)throw new InvalidScoreException("Некорректная оценка.");
        this.mark = mark;
        this.name = name;

    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + '\n' + age;
    }
}
