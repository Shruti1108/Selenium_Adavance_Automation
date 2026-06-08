package com.shru_test.qa;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;

public class fileUtilsMethods {
    public static void main(String[] args) throws IOException {

        //String filePath = System.getProperty("user.dir")+ File.separator+"src/main/Test";
        File file = new File(System.getProperty("user.dir")+File.separator+"src/main/Test");

        try{
        FileUtils.writeStringToFile(file,"New line added");}
        catch(IOException e){System.out.println(e);}

        String fileData = FileUtils.readFileToString(file, "UTF-8");
        System.out.println(fileData);





    }
}
