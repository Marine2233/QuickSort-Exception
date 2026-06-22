package sortExceptions.exception;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //int num = scanner.nextInt();
        //int num2 = scanner.nextInt();
        int[] numbers = {1,2,3};


        try {
            //System.out.println(num + "/" + num2 + " = " + Divide.divide(num, num2));
            //System.out.println(createStudent(0, "zero"));
            //System.out.println(createStudent(19, "positive"));
            //System.out.println(numbers[5]);
            //System.out.println(create(0,"zero"));
            //System.out.println(createSignUpUser("",""));
            System.out.println(createStudentMarc("",0));

            } catch (ArithmeticException e) {
                System.out.println("Деление на ноль невозможно.");
            }catch (IllegalArgumentException | InvalidScoreException e){
                System.out.println(e.getMessage());
            }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Такого индекса не существует");
        }
    }

    public static SignUpUser createSignUpUser(String p, String l){
        return new SignUpUser(l,p);
    }

    public static Product create(double cost, String name){
        return new Product(cost,name);
    }

    public static Student createStudent(int age, String name)throws IllegalArgumentException{
        return new Student(age,name);
    }

    public static Student createStudentMarc(String name,int mark)throws InvalidScoreException{
        return new Student(name,mark);
    }
}