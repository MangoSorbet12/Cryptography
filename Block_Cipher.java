package Cryptography;
import java.util.Scanner;
public class Block_Cipher 
{
    public static void main(String[] args)
    {
        Scanner input= new Scanner(System.in);
        //actual encryption key
        int[] encryption_key= {1,4,3,2};
        //indexed version of key
        int[] encryption_index= {0,3,2,1};

        String message= "";
        String choice= "";

        int indexC2=0;
        int indexD2=0;
        int index=0;
        int adder=0;
        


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
            if(choice.equalsIgnoreCase("D"))
            {
                for(int countD= 0; countD<message.length(); countD++)
                {
                    scrambledArray[countD]= message.substring(countD, countD+1);
                    
                }

                String[] decryptArray= new String[message.length()];

                for(int indexD=0; indexD<message.length()/4; indexD++)
                {
                    // for(indexD2=indexD2+index; indexD2<indexD2+4; indexD2++)
                    // {  
                    //     decryptArray[indexD2]= scrambledArray[encryption_index[adder]+index];
                    //     adder++;
                    // }
                    // index+=4;
                    // adder-=4;
                    for(indexD2=0; indexD2<4; indexD2++)
                    {
                        decryptArray[indexD*4+ encryption_index[indexD2]]= scrambledArray[indexD2+indexD*4];
                    }
                
                    
                   
                }
                System.out.println("Decrypted Key: ");

                for(int printD=0; printD<decryptArray.length; printD++)
                {

                        System.out.print(decryptArray[printD]);
                    
                
                }
            }
            else if(choice.equalsIgnoreCase("E"))
            {
                for(int countE=0; countE<message.length(); countE++)
                {
                    scrambledArray[countE]= message.substring(countE, countE+1);
                }

                String[] encryptArray= new String[message.length()];

                for(int indexC= 0; indexC<scrambledArray.length; indexC++)
                {
                    

                    // if(indexC!=0)
                    // {
                    //     indexC2= indexC-1;
                    // }
                    // if(indexC!=0 && indexC2!=0 && indexC2%2==0)
                    // {
                    //     encryptArray[indexC]= scrambledArray[indexC-2];
                    //     encryptArray[indexC-2]= scrambledArray[indexC];

                    // }
                    // else
                    // {
                    //     encryptArray[indexC]=scrambledArray[indexC];
                    // }
                    for(int i=0; i<message.length()/4; i++)
                    {
                        for(int j=0; j<4; j++)
                        {
                            encryptArray[i*4+j]= scrambledArray[i*4+ encryption_index[j]];
                        }
                    }
                    
                }
                System.out.println("Encrypted Key: ");

                for(int printC=0; printC<encryptArray.length; printC++)
                {
                    System.out.print(encryptArray[printC]);
                }
            }

        }
    }
}


