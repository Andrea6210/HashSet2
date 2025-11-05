import java.util.HashSet;


public class Main {

    public static HashSet<Integer> sommaInt() {
        HashSet<Integer> number = new HashSet<Integer>();
        number.add(1);
        number.add(2);
        number.add(3);
        number.add(4);
        return number;
    }



    public static void main(String[] args) {
        HashSet<Integer> number = new HashSet<Integer>();
        number=sommaInt();
        Integer x= 3; //numero da cercare
        boolean find = number.contains(x);
        if (find == true){
            System.out.println("si trova nel set");
        }else  {
            System.out.println("non si trova nel set");
        }
        for (Integer i : number){
            System.out.println(i);
        }
        System.out.println("Grandezza: "+ number.size());

    }
}