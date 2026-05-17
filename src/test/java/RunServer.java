import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

public class RunServer {

    public AndroidDriver driver;



    public static void main(String[] args) throws MalformedURLException {
        UiAutomator2Options options =  new UiAutomator2Options();


        options.setDeviceName("emulator-5554");
        options.setPlatformVersion("16");
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        //options.setApp("Downloads/ApiDemos-release.apk");
        options.setApp("C:\\Users\\Admin\\Downloads\\wastebank.apk");
        AndroidDriver driver = new AndroidDriver(new URL(" http://127.0.0.1:4723/"),options);
    }






}
