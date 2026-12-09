package Cryptography;
import java.util.Scanner;
import java.io.*;
public class Block_Cipher 
{
    public static void main(String[] args) throws IOException
    {
        Scanner input= new Scanner(System.in);
        //Scanner fileInput2= new Scanner(new File("Cryptography/archive.enc"));
        //Scanner fileInput1= new Scanner(new File("Cryptography/instructions.enc"));
        //actual encryption key
        int[] encryption_key= {1,4,3,2};
        //indexed version of key
        int[] encryption_index= {0,3,2,1};

        String message= "";
        String choice= "";

        int indexC2=0;
        int indexD2=0;
 
        


        System.out.println("Please input your message");
        System.out.println("Skip if reading files");
        message= input.nextLine();
        System.out.println("Next, please choose to encrypt (E) or decrypt (D) your message");
        System.out.println("For reading the encrypted files, put in F");
        choice= input.nextLine();
        input.close();

        if(message.length()%4!=0 && !choice.equalsIgnoreCase("F"))
        {
            System.out.println("Please input a message that has a length that's a multiple of 4");
        }
        else if(!(choice.equalsIgnoreCase("D")) && !(choice.equalsIgnoreCase("E")) && !(choice.equalsIgnoreCase("F")))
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

                   
                for(int indexC=0; indexC<message.length()/4; indexC++)
                {
                    for(indexC2=0; indexC2<4; indexC2++)
                    {
                        encryptArray[indexC*4+indexC2]= scrambledArray[indexC*4+ encryption_index[indexC2]];
                    }
                }
                    
                
                System.out.println("Encrypted Key: ");

                for(int printC=0; printC<encryptArray.length; printC++)
                {
                    System.out.print(encryptArray[printC]);
                }
            }
            // else if(choice.equalsIgnoreCase("F"))
            // {
            //     String fileMessage1="";
            //     while(fileInput1.hasNext())
            //     {
            //         fileMessage1  += fileInput1.nextLine()+"\n";
                
            //     }
            //     //System.out.println(fileMessage1);
            //     fileInput1.close();
            //     if(fileMessage1.length()%4!=0)
            //     {
            //         System.out.println("Sorry, but this file does not have multiples of 4");
            //     }
            //     System.out.println("Instruction length: "+fileMessage1.length());
                
            //     char[] file1= fileMessage1.toCharArray();
                

            //     char[] decryptFileArray1= new char[fileMessage1.length()];

            //     for(int i=0; i<fileMessage1.length()/4; i++)
            //     {
                    
            //         for(int j=0; j<4; j++)
            //         {
            //             decryptFileArray1[i*4+ encryption_index[j]]= file1[j+i*4];
            //         }
                

            //     }
            //     System.out.println("Decrypted Key: ");

                
            //     String decryptFile1= new String(decryptFileArray1);
            //     System.out.println(decryptFile1);
            //     System.out.println(decryptFile1.length());
            //     System.out.println("____________________________________________________________________________");
            
            //     //____________________________________________________________________

            //     String fileMessage2="";
            //     while(fileInput2.hasNext())
            //     {
            //         fileMessage2= fileInput2.nextLine();
                
            //     }
            //     //System.out.println(fileMessage2);
            //     fileInput2.close();
            //     if(fileMessage2.length()%4!=0)
            //     {
            //         System.out.println("Sorry, but this file does not have multiples of 4");
            //     }
                
            //     char[] file2= fileMessage2.toCharArray();
                

            //     char[] decryptFileArray2= new char[fileMessage2.length()];

            //     for(int i=0; i<fileMessage2.length()/4; i++)
            //     {
                    
            //         for(int j=0; j<4; j++)
            //         {
            //             decryptFileArray2[i*4+ encryption_index[j]]= file2[j+i*4];
            //         }
                

            //     }
            //     System.out.println("Decrypted Key: ");

                
            //     String decryptFile2= new String(decryptFileArray2);
            //     System.out.println(decryptFile2);
            
            // }

        }
    }
}


