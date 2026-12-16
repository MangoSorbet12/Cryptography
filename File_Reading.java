package Cryptography;
import java.io.*;
import java.util.Scanner;
public class File_Reading 
{
    public static void main(String[] args) throws IOException
    {
        Scanner fileInput2= new Scanner(new File("Cryptography/archive.enc"));
        Scanner fileInput1= new Scanner(new File("Cryptography/instructions.enc"));

        int[] encryption_index= {0,3,2,1};

        String fileMessage1="";
        //instructions.enc has text on multiple lines, unlike archive.enc, so this will store each line and then the next line after it
        while(fileInput1.hasNext())
        {
            fileMessage1  += fileInput1.nextLine()+"\n";
            
        }
        
        fileInput1.close();
        // if(fileMessage1.length()%4!=0)
        // {
        //     System.out.println("Sorry, but this file does not have multiples of 4           1");
        // }
        System.out.println("Instruction length: "+fileMessage1.length());
                
        char[] file1= fileMessage1.toCharArray();
                

        char[] decryptFileArray1= new char[fileMessage1.length()];

        // for(int i=0; i<fileMessage1.length()/4; i++)
        // {
                    
        //     for(int j=0; j<4; j++)
        //     {
        //         decryptFileArray1[i*4+ encryption_index[j]]= file1[j+i*4];
        //     }
                

        // }
            blockCipher(decryptFileArray1, fileMessage1, file1, encryption_index);
            System.out.println("Decrypted Key: ");

                
            String decryptFile1= new String(decryptFileArray1);
            //System.out.println(decryptFile1);
            //System.out.println(decryptFile1.length());
            System.out.println("____________________________________________________________________________");
            
            //____________________________________________________________________

            String fileMessage2="";
            int counter=0;
            while(fileInput2.hasNext())
            {
                fileMessage2= fileInput2.nextLine();
                
                
            }
            //System.out.println(fileMessage2);
            fileInput2.close();
            if(fileMessage2.length()%4!=0)
            {
                System.out.println("Sorry, but this file does not have multiples of 4");
            }
            for(int a=0; a<fileMessage2.length(); a++)
            {
                if(fileMessage2.contains(" "))
                {
                    counter++;
                }
            }
            System.out.println(counter);
                
            char[] file2= fileMessage2.toCharArray();
                

            char[] decryptFileArray2= new char[fileMessage2.length()];

            // for(int i=0; i<fileMessage2.length()/4; i++)
            // {
                    
            //     for(int j=0; j<4; j++)
            //     {
            //         decryptFileArray2[i*4+ encryption_index[j]]= file2[j+i*4];
            //     }
                

            // }

            blockCipher(decryptFileArray2, fileMessage2, file2, encryption_index);
            System.out.println("Decrypted Key: ");

                
            String decryptFile2= new String(decryptFileArray2);
            //System.out.println(decryptFile2);

            //++++++++++++++++++++++++++++++++++++++++++++++++++

            System.out.println("--------------------------------------------");
            //int counter=0;
            // Scanner input2= new Scanner(new File("Cryptography/archive.enc"));
     
            
            // while(input2.hasNext())
            // {
            //     counter++;
            //     System.out.println(counter);
            // }
            // input2.close();


            System.out.println("Counter: "+counter);
            String[] archiveArray= new String[counter+1];
            //Scanner archiveInput= new Scanner(System.in);
            // Scanner otherInput2= new Scanner(new File("Cryptography/archive.enc"));

            int num=0;
            for(int a=0; a<archiveArray.length; a++)
            {
                archiveArray[a]= decryptFile2.substring(num, decryptFile2.indexOf(" ", num+1));
                num= num + decryptFile2.indexOf(" ") +1;
                
            }
            System.out.println("Space Index: "+decryptFile2.indexOf(" "));


            System.out.println(archiveArray[0]);
            //fileInput2.close();
            //otherInput2.close();
            //archiveInput.close();
            //String[] newArchiveArray= new String[counter];
            
            for(int outer=0; outer<archiveArray.length; counter++)
            {
                for(int inner=outer+1; inner<archiveArray.length-1; inner++)
                {
                    if(archiveArray[outer].equals(archiveArray[inner]))
                    {
                        archiveArray[inner]=null;
                    }
                }
            }
            int c=0;
            for(int x=0; x<archiveArray.length; x++)
            {
                System.out.println("Archive Decoded Message: ");
                if(!(archiveArray[x].equals(null)))
                {
                    
                    System.out.print(archiveArray[x]+" ");
                }
                else
                {
                    c++;
                }
            }
            System.out.println(c);
            System.out.println(archiveArray[0]);

    }

    public static void blockCipher(char[] decryptCharArray, String nameOfMessage, char[] charFile, int[] encryptionIndex)
    {
        for(int i=0; i<nameOfMessage.length()/4; i++)
        {
                    
            for(int j=0; j<4; j++)
            {
                decryptCharArray[i*4+ encryptionIndex[j]]= charFile[j+i*4];
            }

                

        }
    }
}
