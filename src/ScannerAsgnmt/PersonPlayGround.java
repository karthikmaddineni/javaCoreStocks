package ScannerAsgnmt;
import java.util.ArrayList;
import java.util.Scanner;
public class PersonPlayGround{
    public static void main(String[] args) {
        ArrayList<Person> persons = new ArrayList<>();
        Scanner sc0= new Scanner(System.in);
        //prompting user to add custom number of persons
        System.out.println("How Many persons do you want to Add :");
        int no_persons= sc0.nextInt();
        for(int i=0;i<no_persons;i++) {
            Person person1 = new Person();
            Scanner sc1 = new Scanner(System.in);
            System.out.println("Enter Id: ");
            person1.setId(sc1.nextInt());
            Scanner sc2 = new Scanner(System.in);
            System.out.println("Enter Name: ");
            person1.setName(sc2.next());
            Scanner sc3 = new Scanner(System.in);
            System.out.println("Enter age: ");
            person1.setAge(sc3.nextInt());
            persons.add(person1);
        }
        //System.out.println(persons);
        Scanner sc4 = new Scanner(System.in);
        System.out.println("Enter Id to search : ");
        int sId = sc4.nextInt();
        for(Person p : persons){
            if (p.getId()==sId){
                System.out.println("Here the searched person :"+p);
            }
        }
        System.out.println(persons);
    }
}
