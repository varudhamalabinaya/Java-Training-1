import java.io.FileWriter;
import java.io.IOException;

import java.util.*;
class file_Writer {
    public static void main(String[] args) {
        try{
            FileWriter f=new FileWriter("File1");
            f.write("Hello");
            f.close();
            System.out.println("File written !!");
        }
        catch(Exception e){
            System.out.println("Error found");
        }
    
    }    
}