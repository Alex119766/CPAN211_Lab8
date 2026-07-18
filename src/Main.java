/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import java.util.Stack;
/**
 *
 * @author alex1
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        double num = evaluatePostfix("1 2 + 3 *");
        System.out.println("dwwdw");
        System.out.println(num);
    }
    public static double evaluatePostfix(String expr) {
        // TODO: Implement this method
        String[] args = expr.split(" ");
        Stack<Double> nums = new Stack<>();
        double result=0;
        for(int i=0;i< args.length; i++){
            if(args[i].equals("+")||args[i].equals("-")||args[i].equals("*")||args[i].equals("/")){
                double num2 =nums.pop();
                double num1 = nums.pop();
                switch(args[i]){
                    case "+":
                        result= num1 + num2;
                        break;
                    case "-":
                        result= num1 - num2;
                        break;
                    case "*":
                        result= num1 * num2;
                        break;
                    case "/":
                        result= num1 / num2;
                        break;    
                    default:
                        break;
                }
                nums.push(result);
            }
            else{
                 nums.push(Double.parseDouble(args[i]));
            }
            
        }
        return nums.pop();
    }
}
