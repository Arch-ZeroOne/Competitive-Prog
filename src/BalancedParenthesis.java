import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.Stack;

public class BalancedParenthesis {
    public static void main(String[] args) {
        Stack<String> word_stack = new Stack<String>();
        boolean balanced = false;
        try{
            File file = new File("balanced_parenthesis.txt");
            Scanner scanner = new Scanner(file);
            //Reading file
            while(scanner.hasNextLine()){
                String data = scanner.nextLine();
                String[] split = data.split("");


                for(String word : split){
                     if(word.equals("{") || word.equals("(") || word.equals("[")){
                          word_stack.push(word);

                     }else{
                          String top = word_stack.peek();

                          if(top.equals("{") && word.equals("}") || top.equals("[") && word.equals("]") || top.equals("(") && word.equals(")")){
                              word_stack.pop();

                          }
                     }

                }


              if(word_stack.isEmpty()){
                  System.out.println("Balanced");

              }else{
                  System.out.println("Not Balanced");
              }
                word_stack.clear();




            }

        }catch(IOException error){
            System.out.println("Error While Reading Input:"+error);

        }
    }
}
