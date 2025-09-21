package testingautomation;

public class tc1 {

	public static void main(String[] args) {
	
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.testng.Assert;
		import org.testng.annotations.AfterClass;
		import org.testng.annotations.BeforeClass;
		import org.testng.annotations.Test;

		import java.util.List;

		public class ProductDisplayTest {
		    WebDriver driver;

		    @BeforeClass
		    public void setUp() {
		        // Set ChromeDriver path
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.get("https://your-app-url.com/products"); // 🔹 Replace with actual URL
		    }

		    @Test
		    public void verifyAllProductDetails() {
		        // Locate all products (update selector according to your app)
		        List<WebElement> products = driver.findElements(By.cssSelector(".product-card"));

		        Assert.assertTrue(products.size() > 0, "No products found on page!");

		        for (WebElement product : products) {
		            // Check Image
		            WebElement image = product.findElement(By.cssSelector("img"));
		            Assert.assertTrue(image.isDisplayed(), "Product image is missing!");

		            // Check Name
		            WebElement name = product.findElement(By.cssSelector(".product-name"));
		            Assert.assertFalse(name.getText().isEmpty(), "Product name is missing!");

		            // Check Category
		            WebElement category = product.findElement(By.cssSelector(".product-category"));
		            Assert.assertFalse(category.getText().isEmpty(), "Product category is missing!");

		            // Check Price
		            WebElement price = product.findElement(By.cssSelector(".product-price"));
		            Assert.assertFalse(price.getText().isEmpty(), "Product price is missing!");

		            // Check Unit
		            WebElement unit = product.findElement(By.cssSelector(".product-unit"));
		            Assert.assertFalse(unit.getText().isEmpty(), "Product unit is missing!");

		            // Check Quantity Input
		            WebElement quantityInput = product.findElement(By.cssSelector("input[type='number']"));
		            Assert.assertTrue(quantityInput.isDisplayed(), "Quantity input is missing!");

		            // Check Add to Cart Button
		            WebElement addToCartBtn = product.findElement(By.cssSelector(".add-to-cart"));
		            Assert.assertTrue(addToCartBtn.isDisplayed(), "Add to Cart button is missing!");
		        }
		    }

		    @AfterClass
		    public void tearDown() {
		        driver.quit();
		    }
		}

		
		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.testng.Assert;
		import org.testng.annotations.AfterClass;
		import org.testng.annotations.BeforeClass;
		import org.testng.annotations.Test;

		import java.util.List;

		public class ProductImageTest {
		    WebDriver driver;

		    @BeforeClass
		    public void setUp() {
		        // Set ChromeDriver path
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.get("https://your-app-url.com/products"); // 🔹 Replace with your product page URL
		    }

		    @Test
		    public void verifyProductImages() {
		        // Find all product cards
		        List<WebElement> products = driver.findElements(By.cssSelector(".product-card")); // 🔹 Update selector

		        Assert.assertTrue(products.size() > 0, "No products found on the page!");

		        for (WebElement product : products) {
		            // Find image inside product
		            WebElement image = product.findElement(By.tagName("img"));

		            // Check if image is displayed
		            Assert.assertTrue(image.isDisplayed(), "Product image is not displayed!");

		            // Check if image has a valid src attribute
		            String src = image.getAttribute("src");
		            Assert.assertNotNull(src, "Image src is null!");
		            Assert.assertFalse(src.trim().isEmpty(), "Image src is empty!");

		            // (Optional) Verify image format
		            Assert.assertTrue(src.endsWith(".jpg") || src.endsWith(".png") || src.endsWith(".jpeg"),
		                    "Image format is invalid: " + src);
		        }
		    }

		    @AfterClass
		    public void tearDown() {
		        driver.quit();
		    }
		}

		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.testng.Assert;
		import org.testng.annotations.AfterClass;
		import org.testng.annotations.BeforeClass;
		import org.testng.annotations.Test;

		import java.util.List;

		public class ProductNameImageTest {
		    WebDriver driver;

		    @BeforeClass
		    public void setUp() {
		        // Set ChromeDriver path
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.get("https://your-app-url.com/products"); // 🔹 Replace with your actual product page URL
		    }

		    @Test
		    public void verifyProductNameMatchesImage() {
		        // Locate all product cards
		        List<WebElement> products = driver.findElements(By.cssSelector(".product-card")); // 🔹 Update selector

		        Assert.assertTrue(products.size() > 0, "No products found on the page!");

		        for (WebElement product : products) {
		            // Get product name
		            WebElement nameElement = product.findElement(By.cssSelector(".product-name")); // 🔹 Update selector
		            String productName = nameElement.getText().trim();

		            // Get product image
		            WebElement imageElement = product.findElement(By.tagName("img"));
		            String altText = imageElement.getAttribute("alt").trim();

		            // Verify image is displayed
		            Assert.assertTrue(imageElement.isDisplayed(), "Image not displayed for product: " + productName);

		            // Verify product name matches image alt text
		            Assert.assertEquals(altText, productName, 
		                "Product name and image alt text do not match for product: " + productName);
		        }
		    }

		    @AfterClass
		    public void tearDown() {
		        driver.quit();
		    }
		}

		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.testng.Assert;
		import org.testng.annotations.AfterClass;
		import org.testng.annotations.BeforeClass;
		import org.testng.annotations.Test;

		import java.util.Arrays;
		import java.util.List;

		public class ProductCategoryTest {
		    WebDriver driver;

		    // Optional: Define valid categories (update based on your app)
		    List<String> validCategories = Arrays.asList("Electronics", "Clothing", "Groceries", "Books", "Sports");

		    @BeforeClass
		    public void setUp() {
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.get("https://your-app-url.com/products"); // 🔹 Replace with actual product page
		    }

		    @Test
		    public void verifyProductCategories() {
		        // Find all product cards
		        List<WebElement> products = driver.findElements(By.cssSelector(".product-card")); // 🔹 Update selector

		        Assert.assertTrue(products.size() > 0, "No products found on the page!");

		        for (WebElement product : products) {
		            // Locate category inside each product
		            WebElement categoryElement = product.findElement(By.cssSelector(".product-category")); // 🔹 Update selector
		            String category = categoryElement.getText().trim();

		            // Verify category is displayed
		            Assert.assertTrue(categoryElement.isDisplayed(), "Category is not displayed for a product!");

		            // Verify category is not empty
		            Assert.assertFalse(category.isEmpty(), "Category is missing for a product!");

		            // Optional: Verify category is from the valid list
		            Assert.assertTrue(validCategories.contains(category),
		                    "Invalid category '" + category + "' found for product!");
		        }
		    }

		    @AfterClass
		    public void tearDown() {
		        driver.quit();
		    }
		}

		
		
		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.testng.Assert;
		import org.testng.annotations.AfterClass;
		import org.testng.annotations.BeforeClass;
		import org.testng.annotations.Test;

		import java.util.List;
		import java.util.regex.Pattern;

		public class ProductPriceTest {
		    WebDriver driver;

		    // Allowed currency symbols
		    private final String currencyRegex = "^(₹|\\$|€)\\s?\\d+(\\.\\d{2})?$";

		    @BeforeClass
		    public void setUp() {
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.get("https://your-app-url.com/products"); // 🔹 Replace with actual product page
		    }

		    @Test
		    public void verifyProductPrices() {
		        // Find all product cards
		        List<WebElement> products = driver.findElements(By.cssSelector(".product-card")); // 🔹 Update selector

		        Assert.assertTrue(products.size() > 0, "No products found on the page!");

		        for (WebElement product : products) {
		            // Locate price element
		            WebElement priceElement = product.findElement(By.cssSelector(".product-price")); // 🔹 Update selector
		            String priceText = priceElement.getText().trim();

		            // Verify price is displayed
		            Assert.assertTrue(priceElement.isDisplayed(), "Price not displayed for a product!");

		            // Verify price is not empty
		            Assert.assertFalse(priceText.isEmpty(), "Price text is empty for a product!");

		            // Verify price format (currency + number)
		            boolean validFormat = Pattern.matches(currencyRegex, priceText);
		            Assert.assertTrue(validFormat, "Invalid price format: " + priceText);
		        }
		    }

		    @AfterClass
		    public void tearDown() {
		        driver.quit();
		    }
		}

		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.testng.Assert;
		import org.testng.annotations.AfterClass;
		import org.testng.annotations.BeforeClass;
		import org.testng.annotations.Test;

		import java.util.Arrays;
		import java.util.List;

		public class ProductUnitTest {
		    WebDriver driver;

		    // Define valid units (customize based on your app)
		    List<String> validUnits = Arrays.asList("kg", "g", "L", "ml", "pcs", "pack");

		    @BeforeClass
		    public void setUp() {
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.get("https://your-app-url.com/products"); // 🔹 Replace with actual product page URL
		    }

		    @Test
		    public void verifyProductUnits() {
		        // Find all product cards
		        List<WebElement> products = driver.findElements(By.cssSelector(".product-card")); // 🔹 Update selector

		        Assert.assertTrue(products.size() > 0, "No products found on the page!");

		        for (WebElement product : products) {
		            // Locate the unit element inside the product
		            WebElement unitElement = product.findElement(By.cssSelector(".product-unit")); // 🔹 Update selector
		            String unitText = unitElement.getText().trim();

		            // Verify unit is displayed
		            Assert.assertTrue(unitElement.isDisplayed(), "Unit is not displayed for a product!");

		            // Verify unit is not empty
		            Assert.assertFalse(unitText.isEmpty(), "Unit is missing for a product!");

		            // Verify unit is from the allowed list
		            Assert.assertTrue(validUnits.contains(unitText),
		                    "Invalid unit '" + unitText + "' found for product!");
		        }
		    }

		    @AfterClass
		    public void tearDown() {
		        driver.quit();
		    }
		}

		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.testng.Assert;
		import org.testng.annotations.AfterClass;
		import org.testng.annotations.BeforeClass;
		import org.testng.annotations.Test;

		import java.util.List;

		public class ProductQuantityTest {
		    WebDriver driver;

		    @BeforeClass
		    public void setUp() {
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.get("https://your-app-url.com/products"); // 🔹 Replace with your actual product page URL
		    }

		    @Test
		    public void verifyQuantityFieldAcceptsOnlyNumbers() {
		        // Locate all product cards
		        List<WebElement> products = driver.findElements(By.cssSelector(".product-card")); // 🔹 Update selector

		        Assert.assertTrue(products.size() > 0, "No products found on the page!");

		        for (WebElement product : products) {
		            // Locate the quantity input field
		            WebElement qtyInput = product.findElement(By.cssSelector("input.quantity")); // 🔹 Update selector

		            // Verify the field is displayed
		            Assert.assertTrue(qtyInput.isDisplayed(), "Quantity input not displayed for a product!");

		            // Check if input type is "number"
		            String inputType = qtyInput.getAttribute("type");
		            Assert.assertEquals(inputType, "number", "Quantity field is not of type 'number'!");

		            // Clear and try to enter non-numeric text
		            qtyInput.clear();
		            qtyInput.sendKeys("abc");
		            String valueAfterText = qtyInput.getAttribute("value");
		            Assert.assertTrue(valueAfterText.isEmpty(), "Quantity field accepted non-numeric text!");

		            // Enter numeric value
		            qtyInput.clear();
		            qtyInput.sendKeys("5");
		            String valueAfterNumber = qtyInput.getAttribute("value");
		            Assert.assertEquals(valueAfterNumber, "5", "Quantity field did not accept numeric input!");
		        }
		    }

		    @AfterClass
		    public void tearDown() {
		        driver.quit();
		    }
		}

		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;

		import java.util.List;

		public class AddToCartButtonTest {
		    public static void main(String[] args) {
		        // Set up ChromeDriver
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();

		        // Open product page
		        driver.get("https://your-app-url.com/products"); // 🔹 Replace with actual URL

		        // Find all product cards
		        List<WebElement> products = driver.findElements(By.cssSelector(".product-card")); // 🔹 Update selector

		        if (products.size() == 0) {
		            System.out.println("❌ No products found!");
		        } else {
		            for (WebElement product : products) {
		                // Find "Add to Cart" button
		                WebElement addToCartBtn = product.findElement(By.cssSelector(".add-to-cart")); // 🔹 Update selector

		                if (addToCartBtn.isDisplayed()) {
		                    System.out.println("✅ Add to Cart button is visible for product.");
		                } else {
		                    System.out.println("❌ Add to Cart button is missing for product!");
		                }
		            }
		        }

		        // Close browser
		        driver.quit();
		    }
		}

		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.openqa.selenium.support.ui.ExpectedConditions;
		import org.openqa.selenium.support.ui.WebDriverWait;

		import java.time.Duration;
		import java.util.List;

		public class AddToCartClickableTest {
		    public static void main(String[] args) {
		        // Set up ChromeDriver
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();

		        // Open product page
		        driver.get("https://your-app-url.com/products"); // 🔹 Replace with your product page URL

		        // Wait for products to load
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		        // Find all product cards
		        List<WebElement> products = driver.findElements(By.cssSelector(".product-card")); // 🔹 Update selector

		        if (products.size() == 0) {
		            System.out.println("❌ No products found!");
		        } else {
		            for (WebElement product : products) {
		                // Locate Add to Cart button inside each product
		                WebElement addToCartBtn = product.findElement(By.cssSelector(".add-to-cart")); // 🔹 Update selector

		                try {
		                    // Wait until clickable
		                    wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));
		                    System.out.println("✅ Add to Cart button is clickable for product.");
		                } catch (Exception e) {
		                    System.out.println("❌ Add to Cart button is NOT clickable for product!");
		                }
		            }
		        }

		        // Close browser
		        driver.quit();
		    }
		}

		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.openqa.selenium.support.ui.ExpectedConditions;
		import org.openqa.selenium.support.ui.WebDriverWait;

		import java.time.Duration;
		import java.util.List;

		public class AddToCartClickableTest {
		    public static void main(String[] args) {
		        // Set up ChromeDriver
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();

		        // Open product page
		        driver.get("https://your-app-url.com/products"); // 🔹 Replace with your product page URL

		        // Wait for products to load
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		        // Find all product cards
		        List<WebElement> products = driver.findElements(By.cssSelector(".product-card")); // 🔹 Update selector

		        if (products.size() == 0) {
		            System.out.println("❌ No products found!");
		        } else {
		            for (WebElement product : products) {
		                // Locate Add to Cart button inside each product
		                WebElement addToCartBtn = product.findElement(By.cssSelector(".add-to-cart")); // 🔹 Update selector

		                try {
		                    // Wait until clickable
		                    wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));
		                    System.out.println("✅ Add to Cart button is clickable for product.");
		                } catch (Exception e) {
		                    System.out.println("❌ Add to Cart button is NOT clickable for product!");
		                }
		            }
		        }

		        // Close browser
		        driver.quit();
		    }
		}

		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
		import java.util.List;

		public class VerifyQuantityEmptyTest {
		    public static void main(String[] args) {
		        // Set up ChromeDriver
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();

		        // Open product page
		        driver.get("https://your-app-url.com/products"); // 🔹 Replace with actual product page URL

		        // Find all product cards
		        List<WebElement> products = driver.findElements(By.cssSelector(".product-card")); // 🔹 Update selector

		        if (products.size() == 0) {
		            System.out.println("❌ No products found!");
		        } else {
		            for (WebElement product : products) {
		                // Locate quantity input field
		                WebElement qtyInput = product.findElement(By.cssSelector("input.quantity")); // 🔹 Update selector

		                // Get the default value of the input field
		                String defaultValue = qtyInput.getAttribute("value");

		                if (defaultValue == null || defaultValue.trim().isEmpty()) {
		                    System.out.println("✅ Quantity field is empty by default.");
		                } else {
		                    System.out.println("❌ Quantity field is NOT empty by default. Found: " + defaultValue);
		                }
		            }
		        }

		        // Close browser
		        driver.quit();
		    }
		}

		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
		import java.util.List;

		public class VerifyCategoryFilterTest {
		    public static void main(String[] args) {
		        // Set up ChromeDriver
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();

		        // Open product page
		        driver.get("https://your-app-url.com/products"); // 🔹 Replace with actual URL

		        // Select a category (example: "Electronics")
		        WebElement categoryFilter = driver.findElement(By.xpath("//select[@id='category']")); // 🔹 Update selector
		        categoryFilter.click();
		        driver.findElement(By.xpath("//option[text()='Electronics']")).click(); // 🔹 Replace with your category name

		        // Find all displayed products
		        List<WebElement> products = driver.findElements(By.cssSelector(".product-card")); // 🔹 Update selector

		        if (products.size() == 0) {
		            System.out.println("❌ No products found after filtering!");
		        } else {
		            for (WebElement product : products) {
		                // Get product category text
		                WebElement categoryElement = product.findElement(By.cssSelector(".product-category")); // 🔹 Update selector
		                String categoryText = categoryElement.getText();

		                if (categoryText.equalsIgnoreCase("Electronics")) {
		                    System.out.println("✅ Product belongs to Electronics category.");
		                } else {
		                    System.out.println("❌ Product from another category is displayed: " + categoryText);
		                }
		            }
		        }

		        // Close browser
		        driver.quit();
		    }
		}

		
		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;

		import java.util.ArrayList;
		import java.util.Collections;
		import java.util.List;

		public class VerifySortingPriceLowToHigh {
		    public static void main(String[] args) {
		        // Set up ChromeDriver
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();

		        // Open product page
		        driver.get("https://your-app-url.com/products"); // 🔹 Replace with actual product page URL

		        // Select sorting option "Price: Low to High"
		        WebElement sortDropdown = driver.findElement(By.xpath("//select[@id='sort']")); // 🔹 Update locator
		        sortDropdown.click();
		        driver.findElement(By.xpath("//option[contains(text(),'Price Low to High')]")).click();

		        // Collect all displayed product prices
		        List<WebElement> priceElements = driver.findElements(By.cssSelector(".product-price")); // 🔹 Update selector

		        List<Double> actualPrices = new ArrayList<>();
		        for (WebElement priceEl : priceElements) {
		            String priceText = priceEl.getText().replace("$", "").trim(); // 🔹 Remove currency symbol
		            actualPrices.add(Double.parseDouble(priceText));
		        }

		        // Create a copy of prices and sort it
		        List<Double> sortedPrices = new ArrayList<>(actualPrices);
		        Collections.sort(sortedPrices);

		        // Compare actual order with expected sorted order
		        if (actualPrices.equals(sortedPrices)) {
		            System.out.println("✅ Products are sorted by Price: Low to High correctly.");
		        } else {
		            System.out.println("❌ Sorting by Price Low to High is NOT working correctly!");
		            System.out.println("Expected: " + sortedPrices);
		            System.out.println("Found: " + actualPrices);
		        }

		        // Close browser
		        driver.quit();
		    }
		}

		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;

		import java.util.ArrayList;
		import java.util.Collections;
		import java.util.List;

		public class VerifySortingPriceHighToLow {
		    public static void main(String[] args) {
		        // Set up ChromeDriver
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();

		        // Open product page
		        driver.get("https://your-app-url.com/products"); // 🔹 Replace with actual product page URL

		        // Select sorting option "Price: High to Low"
		        WebElement sortDropdown = driver.findElement(By.xpath("//select[@id='sort']")); // 🔹 Update locator
		        sortDropdown.click();
		        driver.findElement(By.xpath("//option[contains(text(),'Price High to Low')]")).click();

		        // Collect all displayed product prices
		        List<WebElement> priceElements = driver.findElements(By.cssSelector(".product-price")); // 🔹 Update selector

		        List<Double> actualPrices = new ArrayList<>();
		        for (WebElement priceEl : priceElements) {
		            String priceText = priceEl.getText().replace("$", "").trim(); // 🔹 Remove currency symbol
		            actualPrices.add(Double.parseDouble(priceText));
		        }

		        // Create a copy of prices and sort it in descending order
		        List<Double> sortedPrices = new ArrayList<>(actualPrices);
		        Collections.sort(sortedPrices, Collections.reverseOrder());

		        // Compare actual order with expected sorted order
		        if (actualPrices.equals(sortedPrices)) {
		            System.out.println("✅ Products are sorted by Price: High to Low correctly.");
		        } else {
		            System.out.println("❌ Sorting by Price High to Low is NOT working correctly!");
		            System.out.println("Expected: " + sortedPrices);
		            System.out.println("Found: " + actualPrices);
		        }

		        // Close browser
		        driver.quit();
		    }
		}

		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;

		import java.util.List;

		public class VerifyFilterUpdatesProductList {
		    public static void main(String[] args) {
		        // Set up ChromeDriver
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();

		        // Open product page
		        driver.get("https://your-app-url.com/products"); // 🔹 Replace with actual product page URL

		        // Get product count before applying filter
		        List<WebElement> initialProducts = driver.findElements(By.cssSelector(".product-card")); // 🔹 Update selector
		        int initialCount = initialProducts.size();
		        System.out.println("Initial product count: " + initialCount);

		        // Apply filter (example: category = Electronics)
		        WebElement filterDropdown = driver.findElement(By.xpath("//select[@id='category']")); // 🔹 Update locator
		        filterDropdown.click();
		        driver.findElement(By.xpath("//option[text()='Electronics']")).click(); // 🔹 Change as per your filter

		        // Get product count after applying filter
		        List<WebElement> filteredProducts = driver.findElements(By.cssSelector(".product-card")); // 🔹 Update selector
		        int filteredCount = filteredProducts.size();
		        System.out.println("Filtered product count: " + filteredCount);

		        // Verify that the list updated
		        if (filteredCount != initialCount) {
		            System.out.println("✅ Product list updated after filter change.");
		        } else {
		            System.out.println("❌ Product list did NOT update after filter change!");
		        }

		        // Close browser
		        driver.quit();
		    }
		}

		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;

		import java.util.List;

		public class VerifyProductPriceFormat {
		    public static void main(String[] args) {
		        // Set up ChromeDriver
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();

		        // Open product page
		        driver.get("https://your-app-url.com/products"); // 🔹 Replace with your actual product page URL

		        // Get all product price elements
		        List<WebElement> priceElements = driver.findElements(By.cssSelector(".product-price")); // 🔹 Update selector

		        if (priceElements.size() == 0) {
		            System.out.println("❌ No product prices found on the page!");
		        } else {
		            for (WebElement priceEl : priceElements) {
		                String priceText = priceEl.getText().trim();

		                // Check that price is not empty
		                if (priceText.isEmpty()) {
		                    System.out.println("❌ Price is missing!");
		                    continue;
		                }

		                // Check format (example: $12.99 or ₹499.00)
		                if (priceText.matches("^[₹$€]\\d+(\\.\\d{2})?$")) {
		                    System.out.println("✅ Price formatted correctly: " + priceText);
		                } else {
		                    System.out.println("❌ Price format error: " + priceText);
		                }
		            }
		        }

		        // Close browser
		        driver.quit();
		    }
		}

		
		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;

		import java.util.List;

		public class VerifyProductPriceSymbolsAndCommas {
		    public static void main(String[] args) {
		        // Set up ChromeDriver
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();

		        // Open product page
		        driver.get("https://your-app-url.com/products"); // 🔹 Replace with actual product page URL

		        // Get all product price elements
		        List<WebElement> priceElements = driver.findElements(By.cssSelector(".product-price")); // 🔹 Update selector

		        if (priceElements.size() == 0) {
		            System.out.println("❌ No product prices found!");
		        } else {
		            for (WebElement priceEl : priceElements) {
		                String priceText = priceEl.getText().trim();

		                // Ensure price is not empty
		                if (priceText.isEmpty()) {
		                    System.out.println("❌ Price missing!");
		                    continue;
		                }

		                // Regex for correct format: e.g., ₹1,234.56 or $9,999.00
		                // Explanation:
		                // ^[₹$€£] → currency symbol at start
		                // \d{1,3}(,\d{3})* → correct comma placement (1,000 or 12,345,678)
		                // (\.\d{2})?$ → optional decimal with 2 digits
		                if (priceText.matches("^[₹$€£]\\d{1,3}(,\\d{3})*(\\.\\d{2})?$")) {
		                    System.out.println("✅ Correct price format: " + priceText);
		                } else {
		                    System.out.println("❌ Incorrect price format: " + priceText);
		                }
		            }
		        }

		        // Close browser
		        driver.quit();
		    }
		}

		
		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;

		import java.util.ArrayList;
		import java.util.List;

		public class VerifyProductDetailsIntact {
		    public static void main(String[] args) {
		        // Set up ChromeDriver
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();

		        // Open product page
		        driver.get("https://your-app-url.com/products"); // 🔹 Replace with actual product page URL

		        // Capture product details BEFORE filtering/sorting
		        List<WebElement> productsBefore = driver.findElements(By.cssSelector(".product-card")); // 🔹 Update selector
		        List<String> productDetailsBefore = new ArrayList<>();

		        for (WebElement product : productsBefore) {
		            String name = product.findElement(By.cssSelector(".product-name")).getText();
		            String category = product.findElement(By.cssSelector(".product-category")).getText();
		            String price = product.findElement(By.cssSelector(".product-price")).getText();
		            String unit = product.findElement(By.cssSelector(".product-unit")).getText();

		            productDetailsBefore.add(name + "|" + category + "|" + price + "|" + unit);
		        }

		        // Apply sorting or filtering (example: sort by Price Low to High)
		        WebElement sortDropdown = driver.findElement(By.id("sort")); // 🔹 Update selector
		        sortDropdown.click();
		        driver.findElement(By.xpath("//option[contains(text(),'Price Low to High')]")).click();

		        // Capture product details AFTER filtering/sorting
		        List<WebElement> productsAfter = driver.findElements(By.cssSelector(".product-card"));
		        List<String> productDetailsAfter = new ArrayList<>();

		        for (WebElement product : productsAfter) {
		            String name = product.findElement(By.cssSelector(".product-name")).getText();
		            String category = product.findElement(By.cssSelector(".product-category")).getText();
		            String price = product.findElement(By.cssSelector(".product-price")).getText();
		            String unit = product.findElement(By.cssSelector(".product-unit")).getText();

		            productDetailsAfter.add(name + "|" + category + "|" + price + "|" + unit);
		        }

		        // Verify that product details remain intact (just reordered, not changed)
		        if (productDetailsBefore.containsAll(productDetailsAfter) && productDetailsAfter.containsAll(productDetailsBefore)) {
		            System.out.println("✅ Product details remain intact after sorting/filtering.");
		        } else {
		            System.out.println("❌ Product details changed after sorting/filtering!");
		            System.out.println("Before: " + productDetailsBefore);
		            System.out.println("After: " + productDetailsAfter);
		        }

		        // Close browser
		        driver.quit();
		    }
		}

		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;

		public class VerifyResponsiveLayout {
		    public static void main(String[] args) {
		        // Set up ChromeDriver
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        WebDriver driver = new ChromeDriver();

		        driver.get("https://your-app-url.com/products"); // 🔹 Replace with actual URL

		        // Different screen sizes (Desktop, Tablet, Mobile)
		        int[][] screenSizes = {
		            {1920, 1080}, // Desktop
		            {1024, 768},  // Tablet
		            {414, 896}    // Mobile (iPhone XR)
		        };

		        for (int[] size : screenSizes) {
		            driver.manage().window().setSize(new org.openqa.selenium.Dimension(size[0], size[1]));
		            System.out.println("🔎 Testing layout at: " + size[0] + "x" + size[1]);

		            // Check key UI elements are still visible
		            WebElement header = driver.findElement(By.cssSelector("header"));   // 🔹 Update selector
		            WebElement footer = driver.findElement(By.cssSelector("footer"));   // 🔹 Update selector
		            WebElement productGrid = driver.findElement(By.cssSelector(".product-grid")); // 🔹 Update selector

		            if (header.isDisplayed() && footer.isDisplayed() && productGrid.isDisplayed()) {
		                System.out.println("✅ Layout looks good at " + size[0] + "x" + size[1]);
		            } else {
		                System.out.println("❌ Layout issue detected at " + size[0] + "x" + size[1]);
		            }
		        }

		        driver.quit();
		    }
		}

		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;

		public class VerifyQuantityNoSpecialChars {
		    public static void main(String[] args) throws InterruptedException {
		        // Setup ChromeDriver
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        WebDriver driver = new ChromeDriver();

		        driver.get("https://your-app-url.com/products"); // 🔹 Replace with actual app URL

		        // Locate the quantity input field for the first product
		        WebElement qtyField = driver.findElement(By.cssSelector("input.quantity")); // 🔹 Update selector

		        // Try entering special characters
		        String specialChars = "@#$%&*!";
		        qtyField.clear();
		        qtyField.sendKeys(specialChars);

		        // Wait a moment (if validation script runs on input)
		        Thread.sleep(1000);

		        // Get the actual value inside the field
		        String enteredValue = qtyField.getAttribute("value");

		        if (enteredValue.matches(".*[^0-9].*")) {
		            System.out.println("❌ Test Failed: Special characters are allowed in Quantity field");
		        } else {
		            System.out.println("✅ Test Passed: Quantity field restricts special characters");
		        }

		        driver.quit();
		    }
		}

		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;

		public class VerifyInstagramHandle {
		    public static void main(String[] args) {
		        // Setup ChromeDriver
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();

		        // Open the page
		        driver.get("https://your-app-url.com"); // 🔹 Replace with actual site URL

		        // Locate Instagram handle (example: footer or social media section)
		        WebElement instaHandle = driver.findElement(By.cssSelector(".instagram-handle")); 
		        // 🔹 Update selector (could also be By.linkText("@brandname") or By.xpath("//a[contains(@href,'instagram.com')]"))

		        // Get the displayed text
		        String handleText = instaHandle.getText();
		        System.out.println("Instagram Handle Displayed: " + handleText);

		        // Expected handle
		        String expectedHandle = "@brandname"; // 🔹 Replace with actual expected Instagram handle

		        // Verify
		        if (handleText.equals(expectedHandle)) {
		            System.out.println("✅ Test Passed: Instagram handle is displayed correctly.");
		        } else {
		            System.out.println("❌ Test Failed: Expected " + expectedHandle + " but found " + handleText);
		        }

		        driver.quit();
		    }
		}

		
		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;

		public class VerifyInstagramTextReadable {
		    public static void main(String[] args) {
		        // Setup ChromeDriver
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();

		        // Open page
		        driver.get("https://your-app-url.com"); // 🔹 Replace with actual page URL

		        // Locate Instagram text (handle or label)
		        WebElement instaText = driver.findElement(By.cssSelector(".instagram-handle")); 
		        // 🔹 Update selector as per your page

		        // Verify that element is displayed
		        if (instaText.isDisplayed()) {
		            System.out.println("✅ Instagram text is visible on the page.");
		        } else {
		            System.out.println("❌ Instagram text is not visible!");
		        }

		        // Verify that element has non-empty text
		        String text = instaText.getText().trim();
		        if (!text.isEmpty()) {
		            System.out.println("✅ Instagram text is readable: " + text);
		        } else {
		            System.out.println("❌ Instagram text is empty!");
		        }

		        driver.quit();
		    }
		}

		
		
		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options
		from selenium.common.exceptions import NoSuchElementException

		# Setup Chrome options
		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")

		# Path to your chromedriver
		service = Service("path/to/chromedriver")

		# Initialize driver
		driver = webdriver.Chrome(service=service, options=chrome_options)

		# Open the website
		driver.get("https://your-website-url.com")

		try:
		    # Locate the element (adjust the locator as needed)
		    instagram_text_element = driver.find_element(By.XPATH, "//div[contains(text(),'Follow us on Instagram')]")
		    
		    # Get the text from the element
		    actual_text = instagram_text_element.text.strip()
		    
		    # Expected text
		    expected_text = "Follow us on Instagram"
		    
		    # Verification
		    if actual_text == expected_text:
		        print("✅ Verification Passed: Correct message is displayed.")
		    else:
		        print(f"❌ Verification Failed: Expected '{expected_text}' but got '{actual_text}'")

		except NoSuchElementException:
		    print("❌ Element not found on the page.")

		# Close the browser
		driver.quit()

		
		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options
		from selenium.common.exceptions import NoSuchElementException

		# Setup Chrome options
		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")

		# Path to your chromedriver
		service = Service("path/to/chromedriver")

		# Initialize driver
		driver = webdriver.Chrome(service=service, options=chrome_options)

		# Open the website
		driver.get("https://your-website-url.com")

		try:
		    # Locate the heading element (adjust locator as needed)
		    factory_heading = driver.find_element(By.XPATH, "//h2[contains(text(),'Factory Location')]")
		    
		    # Check if heading is displayed
		    if factory_heading.is_displayed():
		        print("✅ Verification Passed: 'Factory Location' heading is displayed correctly.")
		    else:
		        print("❌ Verification Failed: 'Factory Location' heading is not displayed.")
		        
		except NoSuchElementException:
		    print("❌ Element not found on the page.")

		# Close the browser
		driver.quit()

		
		
		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options
		from selenium.common.exceptions import NoSuchElementException

		# Setup Chrome options
		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")

		# Path to your chromedriver
		service = Service("path/to/chromedriver")

		# Initialize driver
		driver = webdriver.Chrome(service=service, options=chrome_options)

		# Open the website
		driver.get("https://your-website-url.com")

		try:
		    # Locate the address element under Factory Location (adjust locator as needed)
		    address_element = driver.find_element(By.XPATH, "//h2[contains(text(),'Factory Location')]/following-sibling::p")
		    
		    # Get the text
		    actual_address = address_element.text.strip()
		    
		    # Expected address (replace with actual expected text)
		    expected_address = "123 Industrial Park, City, Country"
		    
		    # Verification
		    if actual_address == expected_address and address_element.is_displayed():
		        print("✅ Verification Passed: Address is displayed correctly under 'Factory Location'.")
		    else:
		        print(f"❌ Verification Failed: Expected '{expected_address}' but got '{actual_address}'")

		except NoSuchElementException:
		    print("❌ Address element not found under 'Factory Location'.")

		# Close the browser
		driver.quit()

		
		import re
		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options
		from selenium.common.exceptions import NoSuchElementException

		# Setup Chrome options
		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")

		# Path to your chromedriver
		service = Service("path/to/chromedriver")

		# Initialize driver
		driver = webdriver.Chrome(service=service, options=chrome_options)

		# Open the website
		driver.get("https://your-website-url.com")

		try:
		    # Locate the postal code element (adjust locator as needed)
		    postal_code_element = driver.find_element(By.XPATH, "//p[@id='postal-code']")  # example locator
		    
		    # Get postal code text
		    postal_code = postal_code_element.text.strip()
		    
		    # Define the expected postal code pattern
		    # Example: 5 digits (US) or adjust regex for your country
		    postal_pattern = r"^\d{5}$"
		    
		    # Verification
		    if re.match(postal_pattern, postal_code):
		        print(f"✅ Verification Passed: Postal code '{postal_code}' format is correct.")
		    else:
		        print(f"❌ Verification Failed: Postal code '{postal_code}' format is incorrect.")

		except NoSuchElementException:
		    print("❌ Postal code element not found on the page.")

		# Close the browser
		driver.quit()

		
		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options
		from selenium.common.exceptions import NoSuchElementException

		# Setup Chrome options
		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")

		# Path to your chromedriver
		service = Service("path/to/chromedriver")

		# Initialize driver
		driver = webdriver.Chrome(service=service, options=chrome_options)

		# Open the website
		driver.get("https://your-website-url.com")

		try:
		    # Locate the "Follow Us" section (adjust locator as needed)
		    follow_us_section = driver.find_element(By.XPATH, "//div[contains(@class,'follow-us')]")
		    
		    # Check for Instagram icon inside this section
		    instagram_icon = follow_us_section.find_element(By.XPATH, ".//a[contains(@href,'instagram') or contains(@class,'instagram')]")
		    
		    if instagram_icon.is_displayed():
		        print("✅ Verification Passed: Instagram icon is displayed in 'Follow Us' section.")
		    else:
		        print("❌ Verification Failed: Instagram icon is not visible.")

		except NoSuchElementException:
		    print("❌ Instagram icon or 'Follow Us' section not found.")

		# Close the browser
		driver.quit()

		
		
		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options
		from selenium.common.exceptions import NoSuchElementException

		# Setup Chrome options
		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")

		# Path to your chromedriver
		service = Service("path/to/chromedriver")

		# Initialize driver
		driver = webdriver.Chrome(service=service, options=chrome_options)

		# Open the website
		driver.get("https://your-website-url.com")

		try:
		    # Locate the "Follow Us" section (adjust locator as needed)
		    follow_us_section = driver.find_element(By.XPATH, "//div[contains(@class,'follow-us')]")
		    
		    # Check for Facebook icon inside this section
		    facebook_icon = follow_us_section.find_element(By.XPATH, ".//a[contains(@href,'facebook') or contains(@class,'facebook')]")
		    
		    if facebook_icon.is_displayed():
		        print("✅ Verification Passed: Facebook icon is displayed in 'Follow Us' section.")
		    else:
		        print("❌ Verification Failed: Facebook icon is not visible.")

		except NoSuchElementException:
		    print("❌ Facebook icon or 'Follow Us' section not found.")

		# Close the browser
		driver.quit()

		
		
		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options
		from selenium.common.exceptions import NoSuchElementException

		# Setup Chrome options
		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")

		# Path to your chromedriver
		service = Service("path/to/chromedriver")

		# Initialize driver
		driver = webdriver.Chrome(service=service, options=chrome_options)

		# Open the website
		driver.get("https://your-website-url.com")

		try:
		    # Locate the Instagram icon link inside "Follow Us" section
		    instagram_link = driver.find_element(By.XPATH, "//div[contains(@class,'follow-us')]//a[contains(@href,'instagram')]")
		    
		    # Get href attribute
		    actual_href = instagram_link.get_attribute("href")
		    
		    # Expected Instagram page URL
		    expected_href = "https://www.instagram.com/yourpage/"  # Replace with your actual Instagram URL
		    
		    # Verification
		    if actual_href == expected_href:
		        print("✅ Verification Passed: Instagram link opens the correct Instagram page.")
		    else:
		        print(f"❌ Verification Failed: Expected '{expected_href}' but got '{actual_href}'")

		except NoSuchElementException:
		    print("❌ Instagram icon link not found in 'Follow Us' section.")

		# Close the browser
		driver.quit()

		
		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options
		from selenium.common.exceptions import NoSuchElementException

		# Setup Chrome options
		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")

		# Path to your chromedriver
		service = Service("path/to/chromedriver")

		# Initialize driver
		driver = webdriver.Chrome(service=service, options=chrome_options)

		# Open the website
		driver.get("https://your-website-url.com")

		try:
		    # Locate the Facebook icon link inside "Follow Us" section
		    facebook_link = driver.find_element(By.XPATH, "//div[contains(@class,'follow-us')]//a[contains(@href,'facebook')]")
		    
		    # Get href attribute
		    actual_href = facebook_link.get_attribute("href")
		    
		    # Expected Facebook page URL
		    expected_href = "https://www.facebook.com/yourpage/"  # Replace with your actual Facebook URL
		    
		    # Verification
		    if actual_href == expected_href:
		        print("✅ Verification Passed: Facebook link opens the correct Facebook page.")
		    else:
		        print(f"❌ Verification Failed: Expected '{expected_href}' but got '{actual_href}'")

		except NoSuchElementException:
		    print("❌ Facebook icon link not found in 'Follow Us' section.")

		# Close the browser
		driver.quit()

		
		
		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options
		from selenium.common.exceptions import NoSuchElementException

		# Setup Chrome options
		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")

		# Path to your chromedriver
		service = Service("path/to/chromedriver")

		# Initialize driver
		driver = webdriver.Chrome(service=service, options=chrome_options)

		# Open the website
		driver.get("https://your-website-url.com")

		try:
		    # Locate the "Contact Us" heading (adjust locator if needed)
		    contact_heading = driver.find_element(By.XPATH, "//h2[contains(text(),'Contact Us')]")
		    
		    # Verify if the heading is displayed
		    if contact_heading.is_displayed():
		        print("✅ Verification Passed: 'Contact Us' heading is displayed.")
		    else:
		        print("❌ Verification Failed: 'Contact Us' heading is not visible.")

		except NoSuchElementException:
		    print("❌ 'Contact Us' heading not found on the page.")

		# Close the browser
		driver.quit()

		
		
		import re
		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options
		from selenium.common.exceptions import NoSuchElementException

		# Setup Chrome options
		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")

		# Path to your chromedriver
		service = Service("path/to/chromedriver")

		# Initialize driver
		driver = webdriver.Chrome(service=service, options=chrome_options)

		# Open the website
		driver.get("https://your-website-url.com")

		try:
		    # Locate the primary contact number element (adjust locator as needed)
		    contact_number_element = driver.find_element(By.XPATH, "//p[@id='primary-contact']")  # Example XPath
		    
		    # Get contact number text
		    contact_number = contact_number_element.text.strip()
		    
		    # Define a regex pattern for valid phone number formats
		    # Example: US format (10 digits), adjust for your format
		    phone_pattern = r"^\+?\d{1,3}?[-.\s]?\(?\d{1,4}?\)?[-.\s]?\d{1,4}[-.\s]?\d{1,9}$"
		    
		    # Verification
		    if re.match(phone_pattern, contact_number):
		        print(f"✅ Verification Passed: Contact number '{contact_number}' format is valid.")
		    else:
		        print(f"❌ Verification Failed: Contact number '{contact_number}' format is invalid.")

		except NoSuchElementException:
		    print("❌ Primary contact number element not found on the page.")

		# Close the browser
		driver.quit()

		
		
		import re
		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options
		from selenium.common.exceptions import NoSuchElementException

		# Setup Chrome options
		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")

		# Path to your chromedriver
		service = Service("path/to/chromedriver")

		# Initialize driver
		driver = webdriver.Chrome(service=service, options=chrome_options)

		# Open the website
		driver.get("https://your-website-url.com")

		try:
		    # Locate the secondary contact number element (adjust locator as needed)
		    secondary_contact_element = driver.find_element(By.XPATH, "//p[@id='secondary-contact']")  # Example XPath
		    
		    # Get contact number text
		    secondary_contact = secondary_contact_element.text.strip()
		    
		    # Define a regex pattern for valid phone number formats
		    # Example: International/general format
		    phone_pattern = r"^\+?\d{1,3}?[-.\s]?\(?\d{1,4}?\)?[-.\s]?\d{1,4}[-.\s]?\d{1,9}$"
		    
		    # Verification
		    if re.match(phone_pattern, secondary_contact):
		        print(f"✅ Verification Passed: Secondary contact number '{secondary_contact}' format is valid.")
		    else:
		        print(f"❌ Verification Failed: Secondary contact number '{secondary_contact}' format is invalid.")

		except NoSuchElementException:
		    print("❌ Secondary contact number element not found on the page.")

		# Close the browser
		driver.quit()

		
		
		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options
		from selenium.common.exceptions import NoSuchElementException

		# Setup Chrome options
		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")

		# Path to your chromedriver
		service = Service("path/to/chromedriver")

		# Initialize driver
		driver = webdriver.Chrome(service=service, options=chrome_options)

		# Open the website
		driver.get("https://your-website-url.com")

		try:
		    # Locate the phone number link (adjust locator as needed)
		    phone_link = driver.find_element(By.XPATH, "//a[@id='primary-phone']")  # Example XPath
		    
		    # Get the href attribute
		    phone_href = phone_link.get_attribute("href")
		    
		    # Verification
		    if phone_href.startswith("tel:"):
		        print(f"✅ Verification Passed: Clicking the phone number '{phone_href}' will initiate a call.")
		    else:
		        print(f"❌ Verification Failed: Phone number link '{phone_href}' is not configured to initiate a call.")

		except NoSuchElementException:
		    print("❌ Phone number element not found on the page.")

		# Close the browser
		driver.quit()

		
		
		import re
		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options
		from selenium.common.exceptions import NoSuchElementException

		# Setup Chrome options
		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")

		# Path to your chromedriver
		service = Service("path/to/chromedriver")

		# Initialize driver
		driver = webdriver.Chrome(service=service, options=chrome_options)

		# Open the website
		driver.get("https://your-website-url.com")

		try:
		    # Locate the email address element (adjust locator as needed)
		    email_element = driver.find_element(By.XPATH, "//p[@id='contact-email']")  # Example XPath
		    
		    # Get the email text
		    actual_email = email_element.text.strip()
		    
		    # Define regex for a valid email format
		    email_pattern = r"^[a-zA-Z0-9_.+-]+@[a-zA-Z0-9-]+\.[a-zA-Z0-9-.]+$"
		    
		    # Verification
		    if re.match(email_pattern, actual_email):
		        print(f"✅ Verification Passed: Email address '{actual_email}' is displayed correctly.")
		    else:
		        print(f"❌ Verification Failed: Email address '{actual_email}' format is invalid.")

		except NoSuchElementException:
		    print("❌ Email address element not found on the page.")

		# Close the browser
		driver.quit()

		
		
		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options
		from selenium.common.exceptions import NoSuchElementException

		# Setup Chrome options
		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")

		# Path to your chromedriver
		service = Service("path/to/chromedriver")

		# Initialize driver
		driver = webdriver.Chrome(service=service, options=chrome_options)

		# Open the website
		driver.get("https://your-website-url.com")

		try:
		    # Locate the email link (adjust locator as needed)
		    email_link = driver.find_element(By.XPATH, "//a[@href='mailto:contact@example.com']")  # Example XPath
		    
		    # Click the email link
		    email_link.click()
		    
		    print("✅ Email link clicked successfully.")

		except NoSuchElementException:
		    print("❌ Email link not found on the page.")

		# Close the browser
		driver.quit()

		
		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options
		from selenium.common.exceptions import NoSuchElementException

		# Setup Chrome options
		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")

		# Path to your chromedriver
		service = Service("path/to/chromedriver")

		# Initialize driver
		driver = webdriver.Chrome(service=service, options=chrome_options)

		# Open the website
		driver.get("https://your-website-url.com")

		try:
		    # Locate all footer sections (adjust locator as needed)
		    footer_sections = driver.find_elements(By.XPATH, "//footer//div[contains(@class,'footer-section')]")
		    
		    for index, section in enumerate(footer_sections, start=1):
		        # Get CSS properties
		        margin = section.value_of_css_property("margin")
		        padding = section.value_of_css_property("padding")
		        text_align = section.value_of_css_property("text-align")
		        
		        # Get element location and size (coordinates)
		        location = section.location
		        size = section.size
		        
		        print(f"Footer Section {index}:")
		        print(f"  Margin: {margin}")
		        print(f"  Padding: {padding}")
		        print(f"  Text Align: {text_align}")
		        print(f"  Location: {location}")
		        print(f"  Size: {size}")
		        print("--------------------------------------------------")
		        
		except NoSuchElementException:
		    print("❌ Footer sections not found on the page.")

		# Close the browser
		driver.quit()

		
		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options
		from selenium.common.exceptions import NoSuchElementException

		# Setup Chrome options
		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")

		# Path to your chromedriver
		service = Service("path/to/chromedriver")

		# Initialize driver
		driver = webdriver.Chrome(service=service, options=chrome_options)

		# Open the website
		driver.get("https://your-website-url.com")

		# Emulate mobile view by setting window size (e.g., iPhone X resolution)
		driver.set_window_size(375, 812)

		try:
		    # Locate all footer sections
		    footer_sections = driver.find_elements(By.XPATH, "//footer//div[contains(@class,'footer-section')]")
		    
		    for index, section in enumerate(footer_sections, start=1):
		        if section.is_displayed():
		            print(f"✅ Footer Section {index} is visible in mobile view.")
		        else:
		            print(f"❌ Footer Section {index} is NOT visible in mobile view.")

		    # Optionally, check horizontal alignment using x-coordinates
		    x_positions = [section.location['x'] for section in footer_sections]
		    print("Footer sections X-coordinates:", x_positions)

		except NoSuchElementException:
		    print("❌ Footer sections not found on the page.")

		# Close the browser
		driver.quit()

		
		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options
		from selenium.common.exceptions import NoSuchElementException

		# Setup Chrome options
		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")

		# Path to your chromedriver
		service = Service("path/to/chromedriver")

		# Initialize driver
		driver = webdriver.Chrome(service=service, options=chrome_options)

		# Open the website
		driver.get("https://your-website-url.com")

		try:
		    # Locate all icon-label pairs (adjust XPath as needed)
		    icon_label_pairs = driver.find_elements(By.XPATH, "//div[contains(@class,'icon-label-pair')]")
		    
		    for index, pair in enumerate(icon_label_pairs, start=1):
		        icon = pair.find_element(By.XPATH, ".//img | .//i")  # icon could be <img> or <i>
		        label = pair.find_element(By.XPATH, ".//span | .//p")  # label could be <span> or <p>
		        
		        icon_y = icon.location['y'] + icon.size['height'] / 2
		        label_y = label.location['y'] + label.size['height'] / 2
		        
		        # Check if vertical centers are approximately aligned
		        if abs(icon_y - label_y) <= 2:  # 2 pixels tolerance
		            print(f"✅ Icon and label in pair {index} are properly aligned.")
		        else:
		            print(f"❌ Icon and label in pair {index} are NOT properly aligned. Icon Y={icon_y}, Label Y={label_y}")

		except NoSuchElementException:
		    print("❌ Icon-label pairs not found on the page.")

		# Close the browser
		driver.quit()

		
		
		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options
		from selenium.common.exceptions import NoSuchElementException
		from spellchecker import SpellChecker

		# Setup Chrome options
		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")

		# Path to your chromedriver
		service = Service("path/to/chromedriver")

		# Initialize driver
		driver = webdriver.Chrome(service=service, options=chrome_options)

		# Open the website
		driver.get("https://your-website-url.com")

		try:
		    # Locate the footer section
		    footer = driver.find_element(By.TAG_NAME, "footer")
		    
		    # Get all visible text in footer
		    footer_text = footer.text.strip()
		    
		    # Split text into words
		    words = footer_text.split()
		    
		    # Initialize spell checker
		    spell = SpellChecker()
		    
		    # Find misspelled words
		    misspelled = spell.unknown(words)
		    
		    if not misspelled:
		        print("✅ Verification Passed: All text in footer is free from spelling errors.")
		    else:
		        print(f"❌ Verification Failed: Misspelled words found: {misspelled}")

		except NoSuchElementException:
		    print("❌ Footer section not found on the page.")

		# Close the browser
		driver.quit()

		
		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options
		from selenium.webdriver.support.ui import WebDriverWait
		from selenium.webdriver.support import expected_conditions as EC
		from selenium.common.exceptions import NoSuchElementException, TimeoutException

		# Setup Chrome options
		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")

		# Path to your chromedriver
		service = Service("path/to/chromedriver")

		# Initialize driver
		driver = webdriver.Chrome(service=service, options=chrome_options)

		# Open the website
		driver.get("https://your-website-url.com")

		try:
		    # Wait for the filter dropdown/button to be clickable (adjust locator)
		    filter_dropdown = WebDriverWait(driver, 10).until(
		        EC.element_to_be_clickable((By.XPATH, "//button[@id='category-filter']"))
		    )
		    filter_dropdown.click()
		    
		    # Select "All Phones" option (adjust locator)
		    all_phones_option = WebDriverWait(driver, 10).until(
		        EC.element_to_be_clickable((By.XPATH, "//li[contains(text(),'All Phones')]"))
		    )
		    all_phones_option.click()
		    
		    print("✅ Filter applied: All Phones category selected.")

		except (NoSuchElementException, TimeoutException):
		    print("❌ Could not locate filter or 'All Phones' option.")

		# Close the browser
		driver.quit()

		
		
		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options
		from selenium.webdriver.support.ui import WebDriverWait
		from selenium.webdriver.support import expected_conditions as EC
		from selenium.common.exceptions import NoSuchElementException, TimeoutException

		# Setup Chrome options
		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")

		# Path to your chromedriver
		service = Service("path/to/chromedriver")

		# Initialize driver
		driver = webdriver.Chrome(service=service, options=chrome_options)

		# Open the website
		driver.get("https://your-website-url.com")

		try:
		    # Wait for the filter dropdown/button to be clickable (adjust locator)
		    filter_dropdown = WebDriverWait(driver, 10).until(
		        EC.element_to_be_clickable((By.XPATH, "//button[@id='category-filter']"))
		    )
		    filter_dropdown.click()
		    
		    # Select "iPhone" option (adjust locator)
		    iphone_option = WebDriverWait(driver, 10).until(
		        EC.element_to_be_clickable((By.XPATH, "//li[contains(text(),'iPhone')]"))
		    )
		    iphone_option.click()
		    
		    print("✅ Filter applied: iPhone category selected.")

		except (NoSuchElementException, TimeoutException):
		    print("❌ Could not locate filter or 'iPhone' option.")

		# Close the browser
		driver.quit()

		
		
		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.support.ui import Select
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options

		# Setup Chrome options
		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")

		service = Service("path/to/chromedriver")
		driver = webdriver.Chrome(service=service, options=chrome_options)

		driver.get("https://your-website-url.com")

		# Locate quantity dropdown
		quantity_dropdown = Select(driver.find_element(By.ID, "quantity"))  # Replace with actual ID

		# Select number of items by visible text or value
		quantity_dropdown.select_by_visible_text("3")  # Example: select 3 items
		# quantity_dropdown.select_by_value("3")  # Alternatively by value attribute

		print("✅ Quantity selected successfully.")

		driver.quit()

		from selenium import webdriver
		from selenium.webdriver.common.by import By
		from selenium.webdriver.chrome.service import Service
		from selenium.webdriver.chrome.options import Options
		from selenium.webdriver.support.ui import WebDriverWait
		from selenium.webdriver.support import expected_conditions as EC

		chrome_options = Options()
		chrome_options.add_argument("--start-maximized")
		service = Service("path/to/chromedriver")
		driver = webdriver.Chrome(service=service, options=chrome_options)

		driver.get("https://your-website-url.com")

		# Click quantity dropdown
		dropdown = WebDriverWait(driver, 10).until(
		    EC.element_to_be_clickable((By.XPATH, "//div[@class='quantity-dropdown']"))  # Adjust XPath
		)
		dropdown.click()

		# Select number of items (e.g., 3)
		item_option = WebDriverWait(driver, 10).until(
		    EC.element_to_be_clickable((By.XPATH, "//li[text()='3']"))  # Adjust XPath
		)
		item_option.click()

		print("✅ Quantity selected successfully.")

		driver.quit()


	}

}
