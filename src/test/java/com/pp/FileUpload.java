package com.pp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
		
		//single file upload
		
//		driver.findElement(By.xpath("//*[@id=\"filesToUpload\"]")).sendKeys("C:\\Users\\hp\\OneDrive\\Desktop\\Gurunath_Mule_Resume.pdf");
//		if(driver.findElement(By.xpath("//ul[@id='fileList']//li")).getText().equals("Gurunath_Mule_Resume.pdf"))
//		{
//			System.out.println("File is Successfully Uploaded");
//		}
//		else {
//			System.out.println("Upload Failed");
//		}

		//Multiple files uploading
		String file1="C:\\Users\\hp\\OneDrive\\Desktop\\Gurunath_Mule_Resume.pdf";
		String file2="C:\\Users\\hp\\OneDrive\\Desktop\\Gurunath_Mule_Resume_Software_Testing.pdf";
		driver.findElement(By.xpath("//*[@id=\"filesToUpload\"]")).sendKeys(file1+"\n"+file2);
		
		int noOfFilesUploaded=driver.findElements(By.xpath("//ul[@id='fileList']//li")).size();
		
		//validation 1 - Number of Files
		if(noOfFilesUploaded==2)
		{
			System.out.println("All Files Are Uploaded");
		}
		else {
			System.out.println("Files are not uploaded");
		}
		
		//Validate file names
		if(driver.findElement(By.xpath("//ul[@id='fileList']//li[1]")).getText().equals("Gurunath_Mule_Resume.pdf") && driver.findElement(By.xpath("//ul[@id='fileList']//li[2]")).getText().equals("Gurunath_Mule_Resume_Software_Testing.pdf"))
		{
			System.out.println("File Names are Matching...");
		}
		else {
			System.out.println("Files are not matching...");
		}
	}
}
