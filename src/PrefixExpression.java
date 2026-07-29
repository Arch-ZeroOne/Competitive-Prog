import java.io.File;
import java.io.IOException;
import java.util.*;

public class PrefixExpression {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();
        Stack<String> operator = new Stack<>();
        ArrayList<Integer> result = new ArrayList<>();
        try{
            File file = new File("prefix_expression.txt");
            Scanner scanner = new Scanner(file);
            //Reading file
            while(scanner.hasNextLine()){
                String data = scanner.nextLine();
                String[] split = data.split(" ");

                for(String num : split) {
                    if (!isNumber(num)) {
                        operator.push(num);
                        System.out.println(operator);
                    } else {

                        if (stack.isEmpty()) {
                            stack.push(num);
                        } else {
                            int num2 = Integer.parseInt(num);
                            int num1 = Integer.parseInt(stack.pop());

                                String protocol = operator.pop();
                                switch (protocol) {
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
                result.add(Integer.parseInt(stack.pop()));

                }





            if (!result.isEmpty()){
                System.out.println(result);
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
