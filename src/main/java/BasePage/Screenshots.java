package BasePage;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Screenshots {
	
	

	public static void takeScreenShot(WebDriver driver, String fileName) throws IOException {
	File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

    String folderPath = System.getProperty("user.dir") + "/Screenshots/";
    File folder = new File(folderPath);
    if (!folder.exists()) {
        folder.mkdirs();
    }
    
    String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
  
    String destPath = folderPath + fileName + "_" + timeStamp + ".png";

    FileUtils.copyFile(src, new File(destPath));

	
	
		//String destPath = "./Screenshots" + fileName + "_" +  ".png";
		
		//FileUtils.copyFile(src, new File(destPath));
        System.out.println("✅ Screenshot saved after successful step: " + destPath);

	}

}
