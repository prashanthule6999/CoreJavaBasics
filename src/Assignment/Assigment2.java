/*
 * package Assignment;
 * 
 * import java.util.List;
 * 
 * import org.openqa.selenium.By; import org.openqa.selenium.WebDriver; import
 * org.openqa.selenium.WebElement; import
 * org.openqa.selenium.chrome.ChromeDriver;
 * 
 * public class Assigment2 {
 * 
 * public static void main(String[] args) {
 * 
 * System.setProperty("webdriver.chrome.driver",
 * "E:\\eclipse-workspace\\Extra Files\\Drivers\\chromedriver.exe");
 * 
 * WebDriver driver = new ChromeDriver();
 * 
 * driver.manage().window().maximize();
 * 
 * driver.get(
 * "C:\\Users\\Prashant\\Desktop\\Assignments\\Selenium_Assignment2.html");
 * 
 * // Problem 1
 * 
 * // Read the 'Structure' column List<WebElement> structures =
 * driver.findElements(By.xpath("//tbody/tr/th"));
 * 
 * // find out the total number of structures present. int structureCount =
 * structures.size();
 * System.out.println("Total number of structure present are : " +
 * structureCount);
 * 
 * // Read the value of 'Total' column WebElement totalColValue =
 * driver.findElement(By.cssSelector("tfoot>tr>td")); String totalColVal[] =
 * totalColValue.getText().split(""); String val0 = totalColVal[0]; int val =
 * Integer.parseInt(val0);
 * 
 * // match with the previous step. if (structureCount == val) {
 * System.out.println("Structure matched with Total"); } else {
 * System.out.println("Structure mismatched with Total"); }
 * 
 * WebElement table = driver.findElement(By.tagName("tbody")); List<WebElement>
 * actual_Total = table.findElements(By.cssSelector("tbody td:nth-child(4)"));
 * 
 * int sumOfTotal = 0; for (int i = 0; i < actual_Total.size(); i++) { String[]
 * total = actual_Total.get(i).getText().split("m"); String t0 =
 * total[0].trim();
 * 
 * System.out.println(t0);
 * 
 * int sum = Integer.parseInt(t0); sumOfTotal = sumOfTotal + sum; }
 * 
 * System.out.println(sumOfTotal);
 * 
 * if (sumOfTotal == 2431) { System.out.println("Actual matched with expected");
 * } else { System.out.println("Actual not matched with expected"); }
 * 
 * driver.close(); }
 * 
 * }
 */