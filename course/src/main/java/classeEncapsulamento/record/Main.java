package classeEncapsulamento.record;

public class Main {
    public static void main(String[] args) {
        var person = new Person("João");

        System.out.println(person.getInfo());
        System.out.println(person.name());


/*        var newPerson = new Person(person.name(), 23);
        System.out.println(newPerson.age());*/



    }
}
