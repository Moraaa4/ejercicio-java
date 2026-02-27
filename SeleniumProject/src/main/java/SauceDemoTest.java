import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;
import java.util.List;

public class SauceDemoTest {
    public static void main(String[] args) {
        System.out.println("Iniciando prueba con Selenium WebDriver...");
        ChromeOptions options = new ChromeOptions();
        WebDriver driver = new ChromeDriver(options);
        
        try {
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            
            System.out.println("Navegando a https://www.saucedemo.com/");
            driver.get("https://www.saucedemo.com/");

            // Login
            System.out.println("Haciendo login...");
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            // Validar URL de inventario
            if (driver.getCurrentUrl().contains("/inventory.html")) {
                System.out.println("Login exitoso. URL contiene /inventory.html");
            } else {
                System.out.println("Error en login.");
            }

            // Seleccionar y agregar 4 artículos
            List<WebElement> items = driver.findElements(By.className("inventory_item"));
            for (int i = 0; i < 4 && i < items.size(); i++) {
                WebElement item = items.get(i);
                String name = item.findElement(By.className("inventory_item_name")).getText();
                String price = item.findElement(By.className("inventory_item_price")).getText();
                
                // Agregar al carrito
                item.findElement(By.tagName("button")).click();
                
                // Log en la consola
                System.out.println("Producto " + (i + 1) + ": " + name + " (" + price + ")");
            }

            // Validar que el badge del carrito diga 4
            WebElement badge = driver.findElement(By.className("shopping_cart_badge"));
            String badgeText = badge.getText();
            if ("4".equals(badgeText)) {
                System.out.println("Validación exitosa: " + badgeText + " artículos en total.");
            } else {
                System.out.println("Falló la validación del carrito. Cantidad actual: " + badgeText);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
            System.out.println("Prueba finalizada.");
        }
    }
}
