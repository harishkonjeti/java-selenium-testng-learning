package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/locatorspractice/");
        String currentUrl = driver.getCurrentUrl();
        System.out.println(currentUrl);
//        driver.findElement(By.id("inputUsername")).sendKeys("Hareesh");
//        driver.findElement(By.cssSelector("#inputUsername")).sendKeys("Hareesh");
//        driver.findElement(By.xpath("//input[@id='inputUsername']")).sendKeys("Hareesh");
        driver.findElement(By.xpath("(//input[@id='inputUsername'])[1]")).sendKeys("Hareesh");
        driver.findElement(By.name("inputPassword")).sendKeys("Harry");
        driver.findElement(By.className("submit")).click();
    }
}