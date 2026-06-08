package com.shru_test.qa;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.apache.commons.io.FileUtils;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class DownloadFileTocustomFoleder {
    public static void main(String[] args) throws IOException {

        ChromeOptions option = new ChromeOptions();

        String filePath = System.getProperty("user.dir")+File.separator+"src/main/CustomDownlod"; //here a directory we need to create
        File newfile = new File(filePath);

        if(newfile.exists()) {
            FileUtils.deleteDirectory(new File(filePath));

            if (!newfile.exists()) {
                System.out.println("File does not exist");
                newfile.mkdirs();
                System.out.println("Directory created");
            }
        }

        //then we need to tell selenium where to download so we will use preferences & add to chromeoptions
        Map<String,Object> map = new HashMap<>();
        map.put("download.default_directory",filePath); //file where to download
        map.put("download.prompt_for_download",false); //pop up which ask where to save file

        //because prefernces we provide will be of different line string,boolean,path,so generaic we have to pass in map as object
        //which is parent of all classes

        option.setExperimentalOption("prefs", map);
        option.addArguments("--window-maximized"); //
        WebDriver driver = new ChromeDriver(option);

        driver.get("https://get.jenkins.io/war-stable/2.516.2/jenkins.war");

        //to check file is downloaded or not
        File downloadFile = new File(filePath,"jenkins.war");

        if(downloadFile.exists()){
            System.out.println("File was found");
        }
        else
            {
            System.out.println("File was NOT found");
            }
        //driver.quit();

    }
}

//here main problem is to create the new folder
// in File class we have methods
// 1.exist - to check weather folder is alredy exist or not
// 2. mkdir - to make new directory
// create preferences  where to save file & pass it in options
//then call a url it will save

//we can also check weather file is saved or not
// map.put("download.default.enabled",true);
// map.put("download.default.type",filePath);
