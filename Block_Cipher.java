package Cryptography;
import java.util.Scanner;
public class Block_Cipher 
{
    public static void main(String[] args)
    {
        Scanner input= new Scanner(System.in);
        int[] encryption_Key= new int[]{1,4,3,2};
        String message= "";
        String choice= "";
        


        System.out.println("Please input your message");
        message= input.nextLine();
        System.out.println("Next, please choose to encrypt (E) or decrypt (D) your message");
        choice= input.nextLine();
        input.close();

        if(message.length()%4!=0)
        {
            System.out.println("Please input a message that has a length that's a multiple of 4");
        }
        else if(!(choice.equalsIgnoreCase("D")) && !(choice.equalsIgnoreCase("E")))
        {
            System.out.println("Error!- please input \"D\" or \"E\" ");
        }
        else
        {
            String[] scrambledArray= new String[message.length()];

        }
    }
}
