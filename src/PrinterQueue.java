import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class PrinterQueue {
    //Will Solve this in the future
    public static void main(String[] args) {
        Queue<Integer> printer_queue = new LinkedList();
        int target = 0;

        try{
            File file = new File("printer_queue_multi.txt");
            Scanner scanner = new Scanner(file);
            //Reading file
            while(scanner.hasNextLine()){
                String data = scanner.nextLine();
                String[] split = data.split(" ");


               if(split.length == 2){
                  target = Integer.parseInt(split[1]);
               }

                 if(target > -1 && split.length > 2){

                     for(String number : split){
                          printer_queue.add(Integer.parseInt(number));
                     }

                     int index = 0;
                     while (!printer_queue.isEmpty()){

                         int curr = printer_queue.remove();

                           if(index  != target){
                               printer_queue.add(curr);
                           }

                           if(index == target){
                               target = 0;
                               System.out.println("1");
                               printer_queue.clear();
                               break;

                           }

                           index++;
                     }

                 }



            }




        }catch(IOException error){
            System.out.println("Error While Reading Input:"+error);

        }
    }
}
