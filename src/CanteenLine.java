import java.io.IOException;
import java.io.File;
import java.util.*;
public class CanteenLine {
    public static void main(String[] args) {

        Queue canteen_queue = new LinkedList();
        try{
            File file = new File("canteen_data.txt");
            Scanner scanner = new Scanner(file);
            //Reading file
            while(scanner.hasNextLine()){
                String data = scanner.nextLine();
                String[] split = data.split(",");
                if(split[0].equals("JOIN")){
                    System.out.println("Joined : "+split[1]);
                    canteen_queue.add(split[1]);

                }

                if(!canteen_queue.isEmpty() && split[0].equals("SERVE")){
                    System.out.println("Served : "+canteen_queue.remove());


                }

            }

            if(!canteen_queue.isEmpty()){
                 if(canteen_queue.size() == 1){
                     System.out.println("Remaining Student:");
                      System.out.println(canteen_queue.remove());

                 }

                 if(canteen_queue.size()  >= 2){
                     System.out.println("Remaining Students:");
                      while(canteen_queue.size() != 0){
                           System.out.println(canteen_queue.remove());
                      }

                 }

            }


        }catch(IOException error){
            System.out.println("Error While Reading Input:"+error);

        }
    }
}
