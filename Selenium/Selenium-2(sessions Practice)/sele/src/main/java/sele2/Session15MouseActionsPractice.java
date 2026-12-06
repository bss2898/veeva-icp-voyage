package sele2;


import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class Session15MouseActionsPractice {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //Initialize Actions class object: Actions act=new Actions(driver);
        Actions act=new Actions(driver);

        try {
        	 /*      //PART 1: MOUSE HOVER (moveToElement)
            driver.get("https://the-internet.herokuapp.com/hovers");
            	
            //1. Locate the first user avatar card: (//div[@class='figure'])[1]
            WebElement firstProfile=driver.findElement(By.xpath("//div//img[@src='/img/avatar-blank.jpg']"));

            //2. Hover over the profile using moveToElement() and perform(): act.moveToElement(firstProfile).perform();
            act.moveToElement(firstProfile).perform();
            
            Thread.sleep(2500);
            //3. Verify the hidden username text that appears on hover: (//div[@class='figcaption']/h5)[1]
            String hoveredUser=driver.findElement(By.xpath("//div[@class='figcaption']/h5")).getText();
            System.out.println("[HOVER] Revealed Text: "+hoveredUser);
            WebElement linkuser1=driver.findElement(By.xpath("//a[contains(text(),'View profile')][@href='/users/1']"));
            linkuser1.click();
            System.out.println("Hovered and then clicked(URL):"+driver.getCurrentUrl());
            Thread.sleep(4000);
          */
         /* //PART 2: RIGHT CLICK (contextClick) + ALERT HANDLING
            driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");

            //4. Locate 'right click me' button: //span[text()='right click me']
            WebElement rightClickBtn=driver.findElement(By.xpath("//span[text()='right click me']"));

            //5. Perform right-click using contextClick(): act.contextClick(rightClickBtn).perform();
            act.contextClick(rightClickBtn).perform();
            //6. Click 'Copy' from the opened context menu: //span[text()='Copy']
            driver.findElement(By.xpath("//span[text()='Copy']")).click();

            Thread.sleep(2000);
            //7. Switch to the triggered JS alert, capture text, and accept it:
            //Alert alert=driver.switchTo().alert();
            Alert alert=driver.switchTo().alert();
            System.out.println("[RIGHT CLICK] Alert Text: "+alert.getText());
            alert.accept();
            Thread.sleep(3000);*/
         /*  //PART 3: ASSIGNMENT 1 - DOUBLE CLICK, VALUE VALIDATION & ACTION INTERFACE (build + perform)
            driver.get("https://testautomationpractice.blogspot.com/");

            //8. Clear Field 1 and enter "SDET Actions": By.id("field1")
            WebElement field1=driver.findElement(By.id("field1"));
            field1.clear();
            field1.sendKeys("My text!!");

            //9. Locate 'Copy Text' button and double-click it: //button[text()='Copy Text']
            WebElement copyBtn=driver.findElement(By.xpath("//button[text()='Copy Text']"));
            act.doubleClick(copyBtn).perform();

            //10. Validate copied text in Field 2 using getDomProperty("value") / getAttribute("value"): By.id("field2")
            WebElement field2=driver.findElement(By.id("field2"));
            //String copiedText=field2.getDomProperty("value");
            String copiedText=field2.getDomAttribute("value");
            System.out.println("[DOUBLE CLICK] Copied Value in Field 2: "+copiedText);
            Thread.sleep(3000);
            //11. Basic Drag & Drop using Action interface (store with build(), execute later with perform()):
            //By.id("draggable") and By.id("droppable")
            WebElement dragSource=driver.findElement(By.id("draggable"));
            WebElement dropTarget=driver.findElement(By.id("droppable"));
            //Action dragAndDropAction=act.dragAndDrop(dragSource,dropTarget).build();
            Action dragAndDropAction=act.dragAndDrop(dragSource,dropTarget).build();
            dragAndDropAction.perform();
            Thread.sleep(3000);
            System.out.println("[ACTION INTERFACE] Drop Target Text: "+dropTarget.getText());
            */
               //PART 4: ASSIGNMENT 2 - BALANCE SHEET DRAG AND DROP (DEBIT & CREDIT)
        	driver.get("https://demo.guru99.com/test/drag_drop.html");
            
            WebElement bankSrc=driver.findElement(By.xpath("//li[@id='credit2']/a"));
            WebElement debitAccountTgt=driver.findElement(By.xpath("//ol[@id='bank']/li"));
            act.dragAndDrop(bankSrc,debitAccountTgt).perform();

            WebElement debit5000Src=driver.findElement(By.xpath("(//li[@id='fourth']/a)[1]"));
            WebElement debitAmtTgt=driver.findElement(By.xpath("//ol[@id='amt7']/li"));
            act.dragAndDrop(debit5000Src,debitAmtTgt).perform();

            WebElement salesSrc=driver.findElement(By.xpath("//li[@id='credit1']/a"));
            WebElement creditAccountTgt=driver.findElement(By.xpath("//ol[@id='loan']/li"));
            act.dragAndDrop(salesSrc,creditAccountTgt).perform();

            WebElement credit5000Src=driver.findElement(By.xpath("(//li[@id='fourth']/a)[2]"));
            WebElement creditAmtTgt=driver.findElement(By.xpath("//ol[@id='amt8']/li"));
            act.dragAndDrop(credit5000Src,creditAmtTgt).perform();

            String debitMovement=driver.findElement(By.id("t7")).getText();
            String creditMovement=driver.findElement(By.id("t8")).getText();
            WebElement perfectBtn=driver.findElement(By.xpath("//a[text()='Perfect!']"));

            System.out.println("[PASS] Debit Movement: "+debitMovement+" | Credit Movement: "+creditMovement);
            System.out.println("[PASS] Perfect! Button Displayed: "+perfectBtn.isDisplayed());
            Thread.sleep(4900);

        } finally {
            driver.quit();
        }
    }
}