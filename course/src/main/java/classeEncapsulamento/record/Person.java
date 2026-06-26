package classeEncapsulamento.record;

public record Person(String name, int age) {

    /*//construtor para validação de dados
    public Person{
        if (age<20) {
            System.out.println("Número menor que 20");
        }
    }*/

    //constutor estruturado para o record
    public String getInfo(){
        return "Name: " + name + ", Age: " + age;
    }

    public Person(String name){
        this(name, 20);
    }
}
