package org.example.Table;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class StaticTable {
    public static void main(String[] args) {
        WebDriver driver= new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        WebElement table= driver.findElement(By.xpath("//table[@name='BookTable']"));
        List<WebElement> rows= driver.findElements(By.xpath("//table[@name='BookTable']//tr"));
        System.out.println("No of rows: "+rows.size());
        List<WebElement> cols= driver.findElements(By.xpath("//table[@name='BookTable']//tr[1]/th"));
        System.out.println("No of cols: "+cols.size());


        // get data from specific row specific column -> u can make it dyanmic
        WebElement author= driver.findElement(By.xpath("//table[@name='BookTable']//tr[3]/td[2]"));
        System.out.println(author.getText());

        for(WebElement row: rows){
            List<WebElement> cols1 = row.findElements(By.tagName("td"));
            for(WebElement col: cols1){
                System.out.print(col.getText()+ " ");
            }
            System.out.println("");
        }
    }
}
