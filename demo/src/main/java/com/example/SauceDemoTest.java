import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import java.util.List;

public class SauceDemoTest {
    public static void main(String[] args) {
        // Configuración del driver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.get("https://www.saucedemo.com/");

            // Login
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            // Validar entrada
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("inventory_container")));
            System.out.println("Login exitoso en: " + driver.getTitle());

            // Seleccionar los primeros 4 productos
            List<WebElement> products = driver.findElements(By.className("inventory_item"));
            
            for (int i = 0; i < 4; i++) {
                WebElement item = products.get(i);
                String name = item.findElement(By.className("inventory_item_name")).getText();
                String price = item.findElement(By.className("inventory_item_price")).getText();
                
                // Click en el botón de agregar
                item.findElement(By.tagName("button")).click();
                System.out.println("Agregado: " + name + " | Precio: " + price);
            }

            // Validar carrito
            String cartCount = driver.findElement(By.className("shopping_cart_badge")).getText();
            System.out.println("Total de artículos en carrito: " + cartCount);

            if (cartCount.equals("4")) {
                System.out.println("Prueba exitosa: Se agregaron 4 productos.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}