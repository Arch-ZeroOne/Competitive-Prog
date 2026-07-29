import java.io.File;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class PostFixExpression {
    public static void main(String[] args) {
        Stack<String> stack = new Stack();
        try{
            File file = new File("postfix_expression.txt");
            Scanner scanner = new Scanner(file);
            //Reading file
            while(scanner.hasNextLine()){
                String data = scanner.nextLine();
                String[] split = data.split(" ");


                for(String num : split){
                    if(isNumber(num)){
                        stack.push(num);

                    }else{
                        int num2 =  Integer.parseInt(stack.pop());
                        int num1 =  Integer.parseInt(stack.pop());
                        switch (num){
                            case "+":
                                stack.push(String.valueOf(num1 + num2));
                                break;
                            case "-":
                                stack.push(String.valueOf(num1 - num2));
                                break;
                            case "*":
                                stack.push(String.valueOf(num1 * num2));
                                break;
                            case "/":
                                stack.push(String.valueOf(num1 / num2));
                                break;

                        }

                    }

                }




            }
            if (!stack.isEmpty()){
                Queue queue = new LinkedList(stack);
                while(!queue.isEmpty()){
                    System.out.println(queue.remove());

                }

            }




        }catch(IOException error){
            System.out.println("Error While Reading Input:"+error);

        }
    }

    public static boolean isNumber(String num){
        if(num == null || num.length() == 0){
            return  false;
        }

        try{
            Integer.parseInt(num);
            return  true;

        }catch(NumberFormatException error){
            return false;
        }
    }
}
