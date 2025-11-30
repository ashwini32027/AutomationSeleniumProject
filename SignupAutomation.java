package day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.ArrayList;
import java.util.Random;
import java.time.Duration;

public class SignupAutomation {

    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        ArrayList<String> rollNumbers = new ArrayList<>();
        ArrayList<String> passwords = new ArrayList<>();
        ArrayList<String> phoneNumbers = new ArrayList<>();

        Random random = new Random();

        for (int i = 1; i <= 100; i++) {
            String suffix = String.format("%02d", i);
            rollNumbers.add("20601060010" + suffix);
        }

        for (int i = 0; i < 100; i++) {
            int day = random.nextInt(28) + 1;
            int month = random.nextInt(12) + 1;
            int year = random.nextInt(4) + 2002;
            passwords.add(String.format("%02d%02d%d", day, month, year));
        }

        for (int i = 0; i < 100; i++) {
            long num = 6000000000L + random.nextInt(400000000);
            phoneNumbers.add(String.valueOf(num));
        }

        for (int i = 0; i < 100; i++) {

            driver.get("file:///C:\\Users\\Lenovo\\OneDrive\\Desktop\\HCL\\form\\signup.html");

            String fullName = "Student " + (i + 1);
            String roll = rollNumbers.get(i);
            String pass = passwords.get(i);
            String phone = phoneNumbers.get(i);

            driver.findElement(By.id("fullName")).sendKeys(fullName);
            driver.findElement(By.id("rollNo")).sendKeys(roll);
            driver.findElement(By.id("dob")).sendKeys(pass);
            driver.findElement(By.id("password")).sendKeys(pass);
            driver.findElement(By.id("phone")).sendKeys(phone);
            driver.findElement(By.id("btn-submit")).click();

            System.out.println("User Created: " + fullName + " → Roll: " + roll);
            Thread.sleep(800);
        }

        Thread.sleep(2000);
        driver.quit();
    }
}
