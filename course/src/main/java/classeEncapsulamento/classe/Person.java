package classeEncapsulamento.classe;

import java.time.OffsetDateTime;

public class Person {

    private final String name;

    private int age;

    private int lastYearAgeInc = OffsetDateTime.now().getYear() - 100;

    public Person(String name){
        this.name = name;
        this.age = 1;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public void incAge(){
        if (this.lastYearAgeInc == OffsetDateTime.now().getYear()){
            return;
        }
        else{

            this.age += 30;
            this.lastYearAgeInc = OffsetDateTime.now().getYear();

        }
    }

// 28h32
}
