import java.io.File;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class UndoSimulation {
    public static void main(String[] args) {
        Stack message_stack = new Stack();
        try{
            File file = new File("undo_simulation.txt");
            Scanner scanner = new Scanner(file);
            //Reading file
            while(scanner.hasNextLine()){
                String data = scanner.nextLine();
                String[] split = data.split(" ");

                if(split[0].equals("TYPE")){
                 message_stack.push(split[1]);

                }else{
                    message_stack.pop();
                }


            }

            if (!message_stack.isEmpty()){
                  Queue queue = new LinkedList(message_stack);
                  while(!queue.isEmpty()){
                      System.out.println(queue.remove());

                  }

            }








        }catch(IOException error){
            System.out.println("Error While Reading Input:"+error);

        }
    }
}
