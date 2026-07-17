import java.util.LinkedList;
import java.util.Scanner;

class Node {
    int key;
    String value;

    Node(int key, String value){
        this.key = key;
        this.value = value;
    }
}
public class App {

    private final static int size = 10;
    private static LinkedList<Node>[] table;

    private static int hash(int key){
       return Math.floorMod(key, size);
    }
    public static void HashTable(){
        table = new LinkedList[size];

        for(int a = 0; a < size; a++){
            table[a] = new LinkedList<>();
        }
    }

    public static void main(String[] args) throws Exception {
        HashTable();
        // System.out.println("Hello, World!");
        Scanner input = new Scanner(System.in);

        int pilihan;
        do{
            System.out.println("\nPilihan:");
            System.out.println("1. INSERT");
            System.out.println("2. SEARCH");
            System.out.println("3. REMOVE");
            System.out.println("4. DISPLAY");
            System.out.println("5. CLOSE");
            System.out.print("CHOOSE MENU :");
            pilihan = input.nextInt();
            switch (pilihan) {
                case 1:
                    System.out.print("Insert key \t:");
                    int key = input.nextInt();
                    input.nextLine();
                    System.out.print("Insert Value \t:");
                    String value = input.nextLine();

                    insert(key,value);
                    break;
                
                case 2:
                    System.out.print("Insert key \t:");
                    key = input.nextInt();
                    search(key);
                    break;

                case 3:
                    System.out.print("Insert key \t:");
                    key = input.nextInt();
                    remove(key);
                    break;
                    
                case 4:
                    display();
                    break;
                    
                case 5:
                    System.out.print("End program");
                default:
                    break;
            }
        }while(pilihan != 5);
        input.close();
    }

    public static void insert(int key, String value){
        int index = hash(key);

        for(Node node : table[index]){
            if(node.key == key){
                node.value = value;
                return;
            }
        }
        table[index].add(new Node(key, value));
        System.out.println("Data added");
    }

    public static void search(int key){
        int index = hash(key);

        for(Node node : table[index]){
            if(node.key == key){
                System.out.println("Data found");
                System.out.println("Key \t: "+node.key+
                                "\nValue \t: "+node.value
                );
                return;
            }
        }

        System.out.println("Data not found");
    }

    public static void remove(int key){
        int index = hash(key);

        Node target = null;
        for(Node node : table[index]){
            if(node.key == key){
                target = node;
                break;
            }
        }
        if(target != null){
            table[index].remove(target);
            System.out.println("Data Removed");
        }else{
            System.out.println("Data not found");
        }
    }

    public static void display(){
        System.out.println("\nHASH TABLE");

        for(int a = 0; a < size; a++){
            System.out.print("INDEKS "+a+" : ");
            if(table[a].isEmpty()){
                System.out.println("-");
            }else{
                for(Node node : table[a]){
                    System.out.print("("+node.key+", "+node.value+") -> ");
                }
                System.out.println("null");
            }
        }

    }
}
