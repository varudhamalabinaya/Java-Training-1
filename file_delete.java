import java.io.File;
import java.io.IOException;

import java.util.Scanner;
class file_delete {
    public static void main(String[] args) {
        try{
            File f=new File("File1");
            if(f.delete()){
                System.out.print("File is deleted successfully !!");
            }else{
                System.out.print("file is not found!!");
            }
        }
        catch(Exception e){
            System.out.println("Error found");
        }
    
    }    
}