import java.io.File;
import java.io.IOException;

import java.util.Scanner;
import java.util.Stack;
import java.util.Arrays;
public class ReverseString {
    public static void main(String[] args) {
        Stack<String> word_stack = new Stack<String>();
        try{
            File file = new File("reverse_string.txt");
            Scanner scanner = new Scanner(file);
            //Reading file
            while(scanner.hasNextLine()){
                String data = scanner.nextLine();
                String[] split = data.split("");
                for(String letter : split){
                    word_stack.push(letter);
                }

               while (!word_stack.isEmpty()){
                   System.out.print(word_stack.pop());
               }
               System.out.println();


            }

        }catch(IOException error){
            System.out.println("Error While Reading Input:"+error);

        }
    }
}
