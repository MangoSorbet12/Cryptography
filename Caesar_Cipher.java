package Cryptography;
import java.util.Scanner;


public class Caesar_Cipher 
{
    public static void main(String[] args)
    {  
        Scanner input= new Scanner(System.in);
     
        String message= "";
        
        String alphabet= "abcdefghijklmnopqrstuvwxyz";
        int shift=1;
        String[] alphabetArray= new String[]{"a","b","c","d","e","f","g","h","i","j","k","l","m","n","o","p","q","r","s","t","u","v","w","x","y","z"};
        //char[] alphabetArray= alphabet.toCharArray();
        String newMessage="";

        System.out.println("Please input the message you would like to decode");
        message= input.nextLine();
        input.close();

        String[] messageList= new String[message.length()];

        for(int a=0; a<message.length(); a++)
        {
            messageList[a]= message.substring(a,a+1);
        }

   

        for(int count=0; count<25; count++)
        {
            newMessage="";
            for(String b: messageList)
            {
                char bChar= b.charAt(0);
                //boolean upperCase= false;
                String new_b = b;
                

                if(!Character.isLetter(bChar))
                {
                    newMessage=newMessage+b;
                    continue;
                }
                else if(Character.isUpperCase(bChar))
                {
                    //upperCase=true;
                    new_b = b.toLowerCase();
                    int upperIndex= alphabet.indexOf(new_b);
                    if(upperIndex+shift>25)
                    {
                        newMessage=newMessage+alphabetArray[upperIndex+shift-25].toUpperCase();
                    }
                    else
                    {
                        newMessage=newMessage+alphabetArray[upperIndex+shift].toUpperCase();
                    }

                    
                }
                else
                {
                    int index= alphabet.indexOf(b);

                    if(index+shift>25)
                    {
                        newMessage=newMessage+alphabetArray[index+shift-25];
                    }
                    else
                    {
                        newMessage=newMessage+alphabetArray[index+shift];
                    }
                    
                }
            }
            System.out.println(shift+": "+newMessage);
            shift++;
        }
          
           
    }
}
