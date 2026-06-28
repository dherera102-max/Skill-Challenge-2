//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Hola mundo, este será un conteo del 1 al 10");

        for (int i = 1; i<=10; i++ ){
            System.out.println(i);
        }

        System.out.println("Números pares dentro del conteo anterior");

        for (int i = 1; i<=10; i++ ){

        if(i % 2 == 0){
            System.out.println(i);
            }
        }


    }
}