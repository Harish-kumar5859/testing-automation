package testingautomation;

public class tc2 {

	public static void main(String[] args) {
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
		    # Locate the breadcrumb element (adjust locator as needed)
		    breadcrumb = driver.find_element(By.XPATH, "//nav[contains(@class,'breadcrumb')]")
		    
		    # Verify if breadcrumb is displayed
		    if breadcrumb.is_displayed():
		        print("✅ Verification Passed: Breadcrumb is displayed.")
		    else:
		        print("❌ Verification Failed: Breadcrumb is not visible.")

		except NoSuchElementException:
		    print("❌ Breadcrumb element not found on the page.")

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
		driver.get("https://your-website-url.com/current-page")

		try:
		    # Locate the "Home" link in the breadcrumb
		    home_link = WebDriverWait(driver, 10).until(
		        EC.element_to_be_clickable((By.XPATH, "//nav[contains(@class,'breadcrumb')]//a[text()='Home']"))
		    )
		    
		    # Get href attribute
		    home_href = home_link.get_attribute("href")
		    
		    # Click the "Home" link
		    home_link.click()
		    
		    # Wait for navigation to complete and get current URL
		    WebDriverWait(driver, 10).until(EC.url_to_be(home_href))
		    current_url = driver.current_url
		    
		    # Verify navigation
		    if current_url == home_href:
		        print("✅ Verification Passed: 'Home' link navigates correctly.")
		    else:
		        print(f"❌ Verification Failed: Expected URL '{home_href}', but got '{current_url}'.")

		except (NoSuchElementException, TimeoutException):
		    print("❌ 'Home' link in breadcrumb not found or navigation failed.")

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
		driver.get("https://your-website-url.com/about-us")

		try:
		    # Locate the breadcrumb element (adjust XPath as needed)
		    breadcrumb = driver.find_element(By.XPATH, "//nav[contains(@class,'breadcrumb')]")
		    
		    # Get breadcrumb text
		    breadcrumb_text = breadcrumb.text.strip()
		    
		    # Verify if "About Us" is present in breadcrumb
		    if "About Us" in breadcrumb_text:
		        print("✅ Verification Passed: 'About Us' text is present in the breadcrumb.")
		    else:
		        print(f"❌ Verification Failed: 'About Us' text not found in breadcrumb. Found: '{breadcrumb_text}'")

		except NoSuchElementException:
		    print("❌ Breadcrumb element not found on the page.")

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
		    # Locate the page heading (adjust locator as needed)
		    heading = driver.find_element(By.XPATH, "//h1")  # Replace with actual heading tag or class
		    
		    # Verify if heading is displayed
		    if heading.is_displayed():
		        print("✅ Verification Passed: Page heading is visible.")
		    else:
		        print("❌ Verification Failed: Page heading is not visible.")

		except NoSuchElementException:
		    print("❌ Page heading element not found on the page.")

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
		    heading = driver.find_element(By.XPATH, "//h1")  # Replace with actual heading tag or class
		    
		    # Get CSS text-align property
		    text_align = heading.value_of_css_property("text-align")
		    
		    print(f"Heading text-align property: {text_align}")
		    
		    # Verify alignment (example: center)
		    if text_align in ["center", "middle"]:  # Some browsers may return "middle"
		        print("✅ Verification Passed: Heading is center-aligned.")
		    else:
		        print(f"❌ Verification Failed: Heading alignment is '{text_align}', expected 'center'.")

		except NoSuchElementException:
		    print("❌ Heading element not found on the page.")

		# Close the browser
		driver.quit()

		container = driver.find_element(By.XPATH, "//div[@class='page-header']")
		container_center = container.location['x'] + container.size['width']/2
		heading_center = heading.location['x'] + heading.size['width']/2

		if abs(container_center - heading_center) <= 2:  # 2 pixels tolerance
		    print("✅ Heading visually center-aligned within container.")

		    
		    from selenium import webdriver
		    from selenium.webdriver.common.by import By
		    from selenium.webdriver.chrome.service import Service
		    from selenium.webdriver.chrome.options import Options
		    from selenium.common.exceptions import NoSuchElementException
		    import requests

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
		        # Locate the banner element (adjust locator as needed)
		        banner = driver.find_element(By.XPATH, "//div[@class='banner']")  # Replace with actual XPath
		        
		        # Get CSS background-image property
		        bg_image = banner.value_of_css_property("background-image")
		        
		        if bg_image and bg_image != "none":
		            print(f"✅ Banner background image is set: {bg_image}")
		            
		            # Optional: Verify the image URL is accessible
		            # Extract URL from CSS property format: url("https://example.com/image.jpg")
		            image_url = bg_image.split('"')[1]
		            response = requests.get(image_url)
		            if response.status_code == 200:
		                print("✅ Banner image loads successfully.")
		            else:
		                print(f"❌ Banner image URL returned status code {response.status_code}")
		        else:
		            print("❌ Banner background image is not set.")

		    except NoSuchElementException:
		        print("❌ Banner element not found on the page.")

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
		        # Locate the banner image element (adjust locator as needed)
		        banner_img = driver.find_element(By.XPATH, "//img[@class='banner-image']")  # Replace XPath
		        
		        # Get alt attribute
		        alt_text = banner_img.get_attribute("alt")
		        
		        # Verify alt text is not empty
		        if alt_text and alt_text.strip() != "":
		            print(f"✅ Banner image alt text is present: '{alt_text}'")
		        else:
		            print("❌ Banner image alt text is missing or empty.")

		    except NoSuchElementException:
		        print("❌ Banner image element not found on the page.")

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

		    service = Service("path/to/chromedriver")
		    driver = webdriver.Chrome(service=service, options=chrome_options)

		    # Open the website
		    driver.get("https://your-website-url.com")

		    try:
		        # Locate the banner image or container (adjust XPath/CSS selector)
		        banner = driver.find_element(By.XPATH, "//div[@class='banner']")  # Or <img> element

		        # List of screen sizes to test responsiveness (width x height)
		        screen_sizes = [(1920, 1080), (1366, 768), (768, 1024), (375, 812)]  # Desktop, tablet, mobile

		        for width, height in screen_sizes:
		            driver.set_window_size(width, height)
		            
		            # Get banner dimensions
		            banner_width = banner.size['width']
		            banner_height = banner.size['height']
		            
		            print(f"Screen {width}x{height} => Banner size: {banner_width}x{banner_height}")

		            if banner_width > 0 and banner_height > 0:
		                print("✅ Banner is visible and responsive at this screen size.")
		            else:
		                print("❌ Banner is not visible or not responsive at this screen size.")

		    except NoSuchElementException:
		        print("❌ Banner element not found on the page.")

		    driver.quit()

		    
		    
		    from selenium import webdriver
		    from selenium.webdriver.common.by import By
		    from selenium.webdriver.chrome.service import Service
		    from selenium.webdriver.chrome.options import Options
		    from selenium.common.exceptions import NoSuchElementException

		    # Setup Chrome options
		    chrome_options = Options()
		    chrome_options.add_argument("--start-maximized")

		    service = Service("path/to/chromedriver")
		    driver = webdriver.Chrome(service=service, options=chrome_options)

		    # Open the website
		    driver.get("https://your-website-url.com")

		    try:
		        # Locate the "Watch Video" button (adjust XPath or CSS selector)
		        watch_video_button = driver.find_element(By.XPATH, "//button[text()='Watch Video']")  # Example XPath
		        
		        # Verify if the button is displayed
		        if watch_video_button.is_displayed():
		            print("✅ 'Watch Video' button is displayed on the page.")
		        else:
		            print("❌ 'Watch Video' button is not visible.")

		    except NoSuchElementException:
		        print("❌ 'Watch Video' button element not found on the page.")

		    driver.quit()

		    
		    driver.find_element(By.LINK_TEXT, "Watch Video")

		    
		    driver.find_element(By.CSS_SELECTOR, ".watch-video-btn")

		    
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

		    service = Service("path/to/chromedriver")
		    driver = webdriver.Chrome(service=service, options=chrome_options)

		    # Open the website
		    driver.get("https://your-website-url.com")

		    try:
		        # Locate the "Watch Video" button
		        watch_video_button = WebDriverWait(driver, 10).until(
		            EC.element_to_be_clickable((By.XPATH, "//button[text()='Watch Video']"))
		        )
		        
		        # Click the button
		        watch_video_button.click()
		        
		        # Wait for video modal or video element to appear (adjust selector)
		        video_modal = WebDriverWait(driver, 10).until(
		            EC.visibility_of_element_located((By.XPATH, "//div[contains(@class,'video-modal')]//iframe | //video"))
		        )
		        
		        print("✅ 'Watch Video' button click action works, video is displayed.")

		    except (NoSuchElementException, TimeoutException):
		        print("❌ 'Watch Video' button click action failed or video did not appear.")

		    driver.quit()

		    driver.current_url == expected_video_url

		    
		    from selenium import webdriver
		    from selenium.webdriver.common.by import By
		    from selenium.webdriver.chrome.service import Service
		    from selenium.webdriver.chrome.options import Options
		    from selenium.webdriver.common.action_chains import ActionChains
		    from selenium.common.exceptions import NoSuchElementException

		    # Setup Chrome options
		    chrome_options = Options()
		    chrome_options.add_argument("--start-maximized")

		    service = Service("path/to/chromedriver")
		    driver = webdriver.Chrome(service=service, options=chrome_options)

		    # Open the website
		    driver.get("https://your-website-url.com")

		    try:
		        # Locate the "Watch Video" button
		        watch_video_button = driver.find_element(By.XPATH, "//button[text()='Watch Video']")  # Adjust locator
		        
		        # Get CSS property before hover
		        before_hover_bg = watch_video_button.value_of_css_property("background-color")
		        
		        # Perform hover action
		        hover = ActionChains(driver).move_to_element(watch_video_button)
		        hover.perform()
		        
		        # Get CSS property after hover
		        after_hover_bg = watch_video_button.value_of_css_property("background-color")
		        
		        # Verify hover effect
		        if before_hover_bg != after_hover_bg:
		            print(f"✅ Hover effect works. Background changed from {before_hover_bg} to {after_hover_bg}")
		        else:
		            print("❌ Hover effect did not change background color.")

		    except NoSuchElementException:
		        print("❌ 'Watch Video' button not found on the page.")

		    driver.quit()

		    
		    from selenium import webdriver
		    from selenium.webdriver.common.by import By
		    from selenium.webdriver.chrome.service import Service
		    from selenium.webdriver.chrome.options import Options
		    from selenium.common.exceptions import NoSuchElementException

		    # Setup Chrome options
		    chrome_options = Options()
		    chrome_options.add_argument("--start-maximized")

		    service = Service("path/to/chromedriver")
		    driver = webdriver.Chrome(service=service, options=chrome_options)

		    # Open the website
		    driver.get("https://your-website-url.com")

		    try:
		        # Locate the heading element
		        heading = driver.find_element(By.XPATH, "//h1")  # Adjust XPath
		        
		        # Check visibility
		        if heading.is_displayed():
		            print("✅ Heading is visible.")

		        # Get CSS properties
		        font_size = heading.value_of_css_property("font-size")
		        color = heading.value_of_css_property("color")
		        font_weight = heading.value_of_css_property("font-weight")
		        
		        print(f"Font size: {font_size}, Color: {color}, Font weight: {font_weight}")

		        # Optional: Simple readability check (font size > 16px recommended)
		        if int(float(font_size.replace("px", ""))) >= 16:
		            print("✅ Heading font size is readable.")
		        else:
		            print("❌ Heading font size may be too small for readability.")

		    except NoSuchElementException:
		        print("❌ Heading element not found on the page.")

		    driver.quit()

		    
		    
		    from selenium import webdriver
		    from selenium.webdriver.common.by import By
		    from selenium.webdriver.chrome.service import Service
		    from selenium.webdriver.chrome.options import Options
		    from selenium.common.exceptions import NoSuchElementException

		    # Setup Chrome options
		    chrome_options = Options()
		    chrome_options.add_argument("--start-maximized")

		    service = Service("path/to/chromedriver")
		    driver = webdriver.Chrome(service=service, options=chrome_options)

		    # Open the website
		    driver.get("https://your-website-url.com")

		    try:
		        # Locate the "BEST SALE" section (adjust XPath/CSS selector)
		        best_sale_section = driver.find_element(By.XPATH, "//section[h2[text()='BEST SALE']]")  # Example XPath
		        
		        # Verify if section is displayed
		        if best_sale_section.is_displayed():
		            print("✅ 'BEST SALE' section is visible on the page.")
		        else:
		            print("❌ 'BEST SALE' section is not visible.")

		    except NoSuchElementException:
		        print("❌ 'BEST SALE' section element not found on the page.")

		    driver.quit()

		    
		    "//section[contains(@class,'best-sale')]"

		    
		    
		    from selenium import webdriver
		    from selenium.webdriver.common.by import By
		    from selenium.webdriver.chrome.service import Service
		    from selenium.webdriver.chrome.options import Options
		    from selenium.common.exceptions import NoSuchElementException

		    # Setup Chrome options
		    chrome_options = Options()
		    chrome_options.add_argument("--start-maximized")

		    service = Service("path/to/chromedriver")
		    driver = webdriver.Chrome(service=service, options=chrome_options)

		    # Open the website
		    driver.get("https://your-website-url.com")

		    try:
		        # Locate the "BEST SALE" section heading (adjust XPath/CSS selector)
		        best_sale_heading = driver.find_element(By.XPATH, "//section[h2[text()='BEST SALE']]//h2")
		        
		        # Get CSS properties related to font
		        font_family = best_sale_heading.value_of_css_property("font-family")
		        font_size = best_sale_heading.value_of_css_property("font-size")
		        font_weight = best_sale_heading.value_of_css_property("font-weight")
		        color = best_sale_heading.value_of_css_property("color")
		        
		        # Print the font details
		        print(f"Font Family: {font_family}")
		        print(f"Font Size: {font_size}")
		        print(f"Font Weight: {font_weight}")
		        print(f"Font Color: {color}")
		        
		        # Optional verification against expected values
		        expected_font_family = "Arial, sans-serif"
		        expected_font_size = "24px"
		        if expected_font_family in font_family and font_size == expected_font_size:
		            print("✅ Font style matches the expected design.")
		        else:
		            print("❌ Font style does not match the expected design.")

		    except NoSuchElementException:
		        print("❌ 'BEST SALE' section heading not found on the page.")

		    driver.quit()

		    
		    
		    from selenium import webdriver
		    from selenium.webdriver.common.by import By
		    from selenium.webdriver.chrome.service import Service
		    from selenium.webdriver.chrome.options import Options
		    from selenium.common.exceptions import NoSuchElementException

		    # Setup Chrome options
		    chrome_options = Options()
		    chrome_options.add_argument("--start-maximized")

		    service = Service("path/to/chromedriver")
		    driver = webdriver.Chrome(service=service, options=chrome_options)

		    # Open the website
		    driver.get("https://your-website-url.com")

		    try:
		        # Locate the "Shop Online" button (adjust XPath/CSS selector)
		        shop_online_button = driver.find_element(By.XPATH, "//button[text()='Shop Online']")  # Example XPath
		        
		        # Verify if the button is displayed
		        if shop_online_button.is_displayed():
		            print("✅ 'Shop Online' button is visible on the page.")
		        else:
		            print("❌ 'Shop Online' button is not visible.")

		    except NoSuchElementException:
		        print("❌ 'Shop Online' button element not found on the page.")

		    driver.quit()

		    
		    "//a[text()='Shop Online']"  # If it's a link
		    "//div[@class='shop-online-btn']"  # If it's a div with click event

		    
		    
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

		    service = Service("path/to/chromedriver")
		    driver = webdriver.Chrome(service=service, options=chrome_options)

		    # Open the website
		    driver.get("https://your-website-url.com")

		    try:
		        # Wait for the "Shop Online" button to be clickable
		        shop_online_button = WebDriverWait(driver, 10).until(
		            EC.element_to_be_clickable((By.XPATH, "//button[text()='Shop Online']"))  # Adjust XPath
		        )
		        
		        # Click the button
		        shop_online_button.click()
		        
		        # Wait for navigation or expected element on the shop page
		        WebDriverWait(driver, 10).until(
		            EC.presence_of_element_located((By.XPATH, "//h1[text()='Shop']"))  # Adjust to your shop page heading
		        )
		        
		        print("✅ 'Shop Online' button click works and navigates to the shop page.")

		    except (NoSuchElementException, TimeoutException):
		        print("❌ 'Shop Online' button click failed or navigation did not occur.")

		    driver.quit()
		    

		    if driver.current_url == "https://your-website-url.com/shop":
		        print("✅ URL navigated correctly.")

		
		        from selenium import webdriver
		        from selenium.webdriver.common.by import By
		        from selenium.webdriver.chrome.service import Service
		        from selenium.webdriver.chrome.options import Options
		        from selenium.common.exceptions import NoSuchElementException

		        # Setup Chrome options
		        chrome_options = Options()
		        chrome_options.add_argument("--start-maximized")

		        service = Service("path/to/chromedriver")
		        driver = webdriver.Chrome(service=service, options=chrome_options)

		        # Open the website
		        driver.get("https://your-website-url.com")

		        try:
		            # Locate the breadcrumb container or item (adjust XPath/CSS selector)
		            breadcrumb = driver.find_element(By.XPATH, "//nav[contains(@class,'breadcrumb')]")
		            
		            # Get CSS properties related to font
		            font_family = breadcrumb.value_of_css_property("font-family")
		            font_size = breadcrumb.value_of_css_property("font-size")
		            font_weight = breadcrumb.value_of_css_property("font-weight")
		            color = breadcrumb.value_of_css_property("color")
		            
		            # Print font details
		            print(f"Breadcrumb Font Family: {font_family}")
		            print(f"Breadcrumb Font Size: {font_size}")
		            print(f"Breadcrumb Font Weight: {font_weight}")
		            print(f"Breadcrumb Font Color: {color}")
		            
		            # Optional: Verify against expected values
		            expected_font_family = "Arial, sans-serif"
		            expected_font_size = "14px"
		            if expected_font_family in font_family and font_size == expected_font_size:
		                print("✅ Breadcrumb font style matches expected design.")
		            else:
		                print("❌ Breadcrumb font style does not match expected design.")

		        except NoSuchElementException:
		            print("❌ Breadcrumb element not found on the page.")

		        driver.quit()

		        
		        from selenium import webdriver
		        from selenium.webdriver.common.by import By
		        from selenium.webdriver.chrome.service import Service
		        from selenium.webdriver.chrome.options import Options
		        from selenium.common.exceptions import NoSuchElementException

		        # Setup Chrome options
		        chrome_options = Options()
		        chrome_options.add_argument("--start-maximized")

		        service = Service("path/to/chromedriver")
		        driver = webdriver.Chrome(service=service, options=chrome_options)

		        # Open About Us page
		        driver.get("https://your-website-url.com/about-us")

		        try:
		            # List of mobile screen sizes to test responsiveness (width x height)
		            mobile_sizes = [(375, 812), (414, 896), (360, 640)]  # iPhone X, iPhone 11, standard Android
		            
		            for width, height in mobile_sizes:
		                driver.set_window_size(width, height)
		                print(f"\nTesting responsiveness at {width}x{height}")
		                
		                # Check if main heading is visible
		                heading = driver.find_element(By.XPATH, "//h1")  # Adjust XPath
		                if heading.is_displayed():
		                    print(f"✅ Heading visible at {width}x{height}")
		                else:
		                    print(f"❌ Heading not visible at {width}x{height}")
		                
		                # Check if main content section is visible
		                main_content = driver.find_element(By.XPATH, "//section[contains(@class,'about-content')]")  # Adjust XPath
		                if main_content.is_displayed():
		                    print(f"✅ Main content visible at {width}x{height}")
		                else:
		                    print(f"❌ Main content not visible at {width}x{height}")

		        except NoSuchElementException as e:
		            print(f"❌ Element not found: {e}")

		        driver.quit()

		        
		        
		        from selenium import webdriver
		        from selenium.webdriver.common.by import By
		        from selenium.webdriver.chrome.service import Service
		        from selenium.webdriver.chrome.options import Options
		        from selenium.common.exceptions import NoSuchElementException

		        # Setup Chrome options
		        chrome_options = Options()
		        chrome_options.add_argument("--start-maximized")

		        service = Service("path/to/chromedriver")
		        driver = webdriver.Chrome(service=service, options=chrome_options)

		        # Open About Us page
		        driver.get("https://your-website-url.com/about-us")

		        try:
		            # List of tablet screen sizes to test responsiveness (width x height)
		            tablet_sizes = [(768, 1024), (800, 1280), (834, 1112)]  # iPad, standard tablets
		            
		            for width, height in tablet_sizes:
		                driver.set_window_size(width, height)
		                print(f"\nTesting responsiveness at {width}x{height}")
		                
		                # Check if main heading is visible
		                heading = driver.find_element(By.XPATH, "//h1")  # Adjust XPath
		                if heading.is_displayed():
		                    print(f"✅ Heading visible at {width}x{height}")
		                else:
		                    print(f"❌ Heading not visible at {width}x{height}")
		                
		                # Check if main content section is visible
		                main_content = driver.find_element(By.XPATH, "//section[contains(@class,'about-content')]")  # Adjust XPath
		                if main_content.is_displayed():
		                    print(f"✅ Main content visible at {width}x{height}")
		                else:
		                    print(f"❌ Main content not visible at {width}x{height}")

		        except NoSuchElementException as e:
		            print(f"❌ Element not found: {e}")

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

		        service = Service("path/to/chromedriver")
		        driver = webdriver.Chrome(service=service, options=chrome_options)

		        # Open the website
		        driver.get("https://your-website-url.com")

		        try:
		            # Wait for and click the "Watch Video" button
		            watch_video_btn = WebDriverWait(driver, 10).until(
		                EC.element_to_be_clickable((By.XPATH, "//button[text()='Watch Video']"))
		            )
		            watch_video_btn.click()
		            
		            # Wait for the video modal/iframe to appear
		            video_modal = WebDriverWait(driver, 10).until(
		                EC.visibility_of_element_located((By.XPATH, "//div[contains(@class,'video-modal')]"))
		            )
		            
		            # Close the video modal (adjust the close button XPath)
		            close_btn = video_modal.find_element(By.XPATH, ".//button[contains(@class,'close')]")
		            close_btn.click()
		            
		            # Wait until the modal disappears
		            WebDriverWait(driver, 10).until(
		                EC.invisibility_of_element(video_modal)
		            )
		            
		            # Verify navigation or page state (example: URL should remain same)
		            current_url = driver.current_url
		            if current_url == "https://your-website-url.com":
		                print("✅ Navigation after video close is correct; stayed on same page.")
		            else:
		                print(f"❌ Unexpected navigation occurred. Current URL: {current_url}")

		        except (NoSuchElementException, TimeoutException) as e:
		            print(f"❌ Test failed: {e}")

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

		        service = Service("path/to/chromedriver")
		        driver = webdriver.Chrome(service=service, options=chrome_options)

		        # Open the website
		        driver.get("https://your-website-url.com")

		        try:
		            # Get all visible text on the page
		            body_text = driver.find_element(By.TAG_NAME, "body").text
		            
		            # Initialize spell checker
		            spell = SpellChecker()
		            
		            # Split text into words (simple split by space, can be improved)
		            words = body_text.split()
		            
		            # Find misspelled words
		            misspelled = spell.unknown(words)
		            
		            if misspelled:
		                print("❌ Misspelled words found on the page:")
		                for word in misspelled:
		                    print(word)
		            else:
		                print("✅ No spelling errors detected on the page.")

		        except NoSuchElementException:
		            print("❌ Unable to find body text on the page.")

		        driver.quit()

		        pip install pyspellchecker

		        
		        from selenium import webdriver
		        from selenium.webdriver.chrome.service import Service
		        from selenium.webdriver.chrome.options import Options

		        # Setup Chrome options
		        chrome_options = Options()
		        chrome_options.add_argument("--start-maximized")

		        service = Service("path/to/chromedriver")
		        driver = webdriver.Chrome(service=service, options=chrome_options)

		        # Open the website
		        driver.get("https://your-website-url.com")

		        # Execute JavaScript to get performance timing
		        timing = driver.execute_script("return window.performance.timing.toJSON();")

		        # Calculate page load time
		        navigation_start = timing['navigationStart']
		        load_event_end = timing['loadEventEnd']
		        page_load_time = load_event_end - navigation_start  # in milliseconds

		        print(f"Page Load Time: {page_load_time} ms")

		        # Optional: define acceptable threshold (example: 3000ms)
		        threshold = 3000
		        if page_load_time <= threshold:
		            print("✅ Page loaded within acceptable time.")
		        else:
		            print("❌ Page load is slow.")

		        driver.quit()

		        
		        
		        from selenium import webdriver
		        from selenium.webdriver.common.by import By
		        from selenium.webdriver.chrome.service import Service
		        from selenium.webdriver.chrome.options import Options
		        import requests

		        # Setup Chrome options
		        chrome_options = Options()
		        chrome_options.add_argument("--start-maximized")

		        service = Service("path/to/chromedriver")
		        driver = webdriver.Chrome(service=service, options=chrome_options)

		        # Open the website
		        driver.get("https://your-website-url.com")

		        # Find all links
		        links = driver.find_elements(By.TAG_NAME, "a")

		        print(f"Total links found: {len(links)}\n")

		        for link in links:
		            href = link.get_attribute("href")
		            if href:
		                try:
		                    response = requests.head(href, allow_redirects=True, timeout=5)
		                    status_code = response.status_code
		                    if status_code < 400:
		                        print(f"✅ Link works: {href} (Status: {status_code})")
		                    else:
		                        print(f"❌ Broken link: {href} (Status: {status_code})")
		                except requests.RequestException as e:
		                    print(f"❌ Error accessing link: {href} ({e})")
		            else:
		                print("⚠️ Link without href found.")

		        driver.quit()

		        
		        
		        from selenium import webdriver
		        from selenium.webdriver.common.by import By
		        from selenium.webdriver.chrome.service import Service
		        from selenium.webdriver.chrome.options import Options
		        from selenium.common.exceptions import NoSuchElementException

		        # Setup Chrome
		        chrome_options = Options()
		        chrome_options.add_argument("--start-maximized")

		        service = Service("path/to/chromedriver")
		        driver = webdriver.Chrome(service=service, options=chrome_options)

		        # Open the website
		        driver.get("https://your-website-url.com")

		        try:
		            # Locate the "Our Story" heading (adjust XPath or CSS if needed)
		            heading = driver.find_element(By.XPATH, "//h2[text()='Our Story']")

		            if heading.is_displayed():
		                print("✅ 'Our Story' heading is visible on the page.")
		            else:
		                print("❌ 'Our Story' heading is not visible on the page.")

		        except NoSuchElementException:
		            print("❌ 'Our Story' heading not found on the page.")

		        driver.quit()

		        
		        driver.find_element(By.XPATH, "//*[text()='Our Story']")

		        
		        
		        from selenium import webdriver
		        from selenium.webdriver.common.by import By
		        from selenium.webdriver.chrome.service import Service
		        from selenium.webdriver.chrome.options import Options
		        from selenium.common.exceptions import NoSuchElementException

		        # Setup Chrome
		        chrome_options = Options()
		        chrome_options.add_argument("--start-maximized")

		        service = Service("path/to/chromedriver")
		        driver = webdriver.Chrome(service=service, options=chrome_options)

		        # Open the website
		        driver.get("https://your-website-url.com")

		        # Expected company description text (replace with your actual expected content)
		        expected_text = "We are a leading company providing innovative solutions to our customers worldwide."

		        try:
		            # Locate the company description (adjust selector as per HTML structure)
		            description = driver.find_element(By.CSS_SELECTOR, ".company-description")  # Example selector

		            actual_text = description.text.strip()

		            if actual_text == expected_text:
		                print("✅ Company description text matches expected content.")
		            else:
		                print("❌ Company description text does not match.")
		                print(f"Expected: {expected_text}")
		                print(f"Actual:   {actual_text}")

		        except NoSuchElementException:
		            print("❌ Company description element not found on the page.")

		        driver.quit()

		        
		        if expected_text in actual_text:
		            print("✅ Company description contains the expected content.")

		            
		            from selenium import webdriver
		            from selenium.webdriver.common.by import By
		            from selenium.webdriver.chrome.service import Service
		            from selenium.webdriver.chrome.options import Options
		            from selenium.common.exceptions import NoSuchElementException

		            # Setup Chrome
		            chrome_options = Options()
		            chrome_options.add_argument("--start-maximized")

		            service = Service("path/to/chromedriver")
		            driver = webdriver.Chrome(service=service, options=chrome_options)

		            # Open the website
		            driver.get("https://your-website-url.com")

		            try:
		                # Locate the company logo (adjust selector as needed)
		                logo = driver.find_element(By.CSS_SELECTOR, "img.company-logo")  # Example selector

		                if logo.is_displayed():
		                    logo_src = logo.get_attribute("src")
		                    if logo_src and logo_src.strip() != "":
		                        print("✅ Company logo is displayed correctly with a valid image source.")
		                    else:
		                        print("❌ Company logo is visible but image source is missing/invalid.")
		                else:
		                    print("❌ Company logo is not visible on the page.")

		            except NoSuchElementException:
		                print("❌ Company logo element not found on the page.")

		            driver.quit()

		            
		            alt_text = logo.get_attribute("alt")
		            print("Logo Alt Text:", alt_text)

		            
		            from selenium import webdriver
		            from selenium.webdriver.common.by import By
		            from selenium.webdriver.chrome.service import Service
		            from selenium.webdriver.chrome.options import Options
		            from selenium.common.exceptions import NoSuchElementException

		            # Setup Chrome
		            chrome_options = Options()
		            chrome_options.add_argument("--start-maximized")

		            service = Service("path/to/chromedriver")
		            driver = webdriver.Chrome(service=service, options=chrome_options)

		            # Open the website
		            driver.get("https://your-website-url.com")

		            try:
		                # Locate "Company History" heading (adjust XPath/CSS selector as per HTML structure)
		                heading = driver.find_element(By.XPATH, "//*[text()='Company History']")

		                if heading.is_displayed():
		                    print("✅ 'Company History' heading is visible on the page.")
		                else:
		                    print("❌ 'Company History' heading is present but not visible.")

		            except NoSuchElementException:
		                print("❌ 'Company History' heading not found on the page.")

		            driver.quit()

		            
		            heading = driver.find_element(By.XPATH, "//*[contains(text(),'Company History')]")

		            
		            from selenium import webdriver
		            from selenium.webdriver.common.by import By
		            from selenium.webdriver.chrome.service import Service
		            from selenium.webdriver.chrome.options import Options
		            from selenium.common.exceptions import NoSuchElementException

		            # Setup Chrome
		            chrome_options = Options()
		            chrome_options.add_argument("--start-maximized")

		            service = Service("path/to/chromedriver")
		            driver = webdriver.Chrome(service=service, options=chrome_options)

		            # Open the website
		            driver.get("https://your-website-url.com")

		            try:
		                # Locate the "Company Founded" block (adjust selector as per HTML structure)
		                founded_block = driver.find_element(By.XPATH, "//*[contains(text(),'Company Founded')]")

		                if founded_block.is_displayed():
		                    print("✅ 'Company Founded' block is visible on the page.")
		                    print("Block Content:", founded_block.text)
		                else:
		                    print("❌ 'Company Founded' block is present but not visible.")

		            except NoSuchElementException:
		                print("❌ 'Company Founded' block not found on the page.")

		            driver.quit()

		            
		            driver.find_element(By.CSS_SELECTOR, ".company-founded")

		            
		            expected_text = "Company Founded in 1995"
		            if expected_text in founded_block.text:
		                print("✅ Block content matches expected text.")
		            else:
		                print("❌ Block content mismatch.")

		                
		                from selenium import webdriver
		                from selenium.webdriver.common.by import By
		                from selenium.webdriver.chrome.service import Service
		                from selenium.webdriver.chrome.options import Options
		                from selenium.common.exceptions import NoSuchElementException

		                # Setup Chrome
		                chrome_options = Options()
		                chrome_options.add_argument("--start-maximized")

		                service = Service("path/to/chromedriver")
		                driver = webdriver.Chrome(service=service, options=chrome_options)

		                # Open the website
		                driver.get("https://your-website-url.com")

		                try:
		                    # Locate the "200k Users" block (adjust selector if needed)
		                    users_block = driver.find_element(By.XPATH, "//*[contains(text(),'200k Users')]")

		                    if users_block.is_displayed():
		                        print("✅ '200k Users' block is visible on the page.")
		                        print("Block Content:", users_block.text)

		                        # Verify exact match
		                        expected_text = "200k Users"
		                        if users_block.text.strip() == expected_text:
		                            print("✅ Block content matches expected text.")
		                        else:
		                            print(f"❌ Block content mismatch. Found: {users_block.text}")
		                    else:
		                        print("❌ '200k Users' block is present but not visible.")

		                except NoSuchElementException:
		                    print("❌ '200k Users' block not found on the page.")

		                driver.quit()

		                
		                driver.find_element(By.CSS_SELECTOR, ".users-block")

		                
		                from selenium import webdriver
		                from selenium.webdriver.common.by import By
		                from selenium.webdriver.chrome.service import Service
		                from selenium.webdriver.chrome.options import Options
		                from selenium.common.exceptions import NoSuchElementException

		                # Setup Chrome
		                chrome_options = Options()
		                chrome_options.add_argument("--start-maximized")

		                service = Service("path/to/chromedriver")
		                driver = webdriver.Chrome(service=service, options=chrome_options)

		                # Open the website
		                driver.get("https://your-website-url.com")

		                try:
		                    # Locate the "500k Monthly Views" block (adjust selector as needed)
		                    views_block = driver.find_element(By.XPATH, "//*[contains(text(),'500k Monthly Views')]")

		                    if views_block.is_displayed():
		                        print("✅ '500k Monthly Views' block is visible on the page.")
		                        print("Block Content:", views_block.text)

		                        # Verify exact match
		                        expected_text = "500k Monthly Views"
		                        if views_block.text.strip() == expected_text:
		                            print("✅ Block content matches expected text.")
		                        else:
		                            print(f"❌ Block content mismatch. Found: {views_block.text}")
		                    else:
		                        print("❌ '500k Monthly Views' block is present but not visible.")

		                except NoSuchElementException:
		                    print("❌ '500k Monthly Views' block not found on the page.")

		                driver.quit()

		                
		                driver.find_element(By.CSS_SELECTOR, ".monthly-views")

		                
		                from selenium import webdriver
		                from selenium.webdriver.common.by import By
		                from selenium.webdriver.chrome.service import Service
		                from selenium.webdriver.chrome.options import Options
		                from selenium.common.exceptions import NoSuchElementException

		                # Setup Chrome
		                chrome_options = Options()
		                chrome_options.add_argument("--start-maximized")

		                service = Service("path/to/chromedriver")
		                driver = webdriver.Chrome(service=service, options=chrome_options)

		                # Open the website
		                driver.get("https://your-website-url.com")

		                try:
		                    # Locate the "200+ Team Members" block (adjust selector if needed)
		                    team_block = driver.find_element(By.XPATH, "//*[contains(text(),'200+ Team Members')]")

		                    if team_block.is_displayed():
		                        print("✅ '200+ Team Members' block is visible on the page.")
		                        print("Block Content:", team_block.text)

		                        # Verify exact text match
		                        expected_text = "200+ Team Members"
		                        if team_block.text.strip() == expected_text:
		                            print("✅ Block content matches expected text.")
		                        else:
		                            print(f"❌ Block content mismatch. Found: {team_block.text}")
		                    else:
		                        print("❌ '200+ Team Members' block is present but not visible.")

		                except NoSuchElementException:
		                    print("❌ '200+ Team Members' block not found on the page.")

		                driver.quit()

		                
		                driver.find_element(By.CSS_SELECTOR, ".team-members")

		                
		                from selenium import webdriver
		                from selenium.webdriver.common.by import By
		                from selenium.webdriver.chrome.service import Service
		                from selenium.webdriver.chrome.options import Options
		                import time

		                # Setup Chrome
		                chrome_options = Options()
		                chrome_options.add_argument("--start-maximized")
		                service = Service("path/to/chromedriver")
		                driver = webdriver.Chrome(service=service, options=chrome_options)

		                # Open the website
		                driver.get("https://your-website-url.com")

		                # Define screen sizes for Desktop, Tablet, Mobile
		                screen_sizes = {
		                    "Desktop": (1920, 1080),
		                    "Tablet": (768, 1024),
		                    "Mobile": (375, 667)
		                }

		                # Check responsiveness for each size
		                for device, size in screen_sizes.items():
		                    driver.set_window_size(size[0], size[1])
		                    time.sleep(2)  # Allow layout to adjust
		                    
		                    print(f"\n📱 Testing layout for {device} ({size[0]}x{size[1]})")

		                    try:
		                        # Example: Verify header and footer are visible in each view
		                        header = driver.find_element(By.TAG_NAME, "header")
		                        footer = driver.find_element(By.TAG_NAME, "footer")

		                        if header.is_displayed() and footer.is_displayed():
		                            print(f"✅ {device} layout looks responsive (Header & Footer visible).")
		                        else:
		                            print(f"❌ {device} layout issue (Header/Footer not visible).")

		                    except Exception as e:
		                        print(f"⚠️ Error while testing {device}: {e}")

		                driver.quit()

		                
		                from selenium import webdriver
		                from selenium.webdriver.common.by import By
		                from selenium.webdriver.chrome.service import Service
		                from selenium.webdriver.chrome.options import Options

		                # Setup Chrome
		                chrome_options = Options()
		                chrome_options.add_argument("--start-maximized")
		                service = Service("path/to/chromedriver")
		                driver = webdriver.Chrome(service=service, options=chrome_options)

		                # Open the website
		                driver.get("https://your-website-url.com")

		                try:
		                    # Locate the Contact Us heading (adjust XPath/CSS as per your HTML)
		                    contact_heading = driver.find_element(By.XPATH, "//h2[text()='Contact Us']")

		                    # Verify visibility
		                    if contact_heading.is_displayed():
		                        print("✅ 'Contact Us' heading is visible on the page.")
		                    else:
		                        print("❌ 'Contact Us' heading is NOT visible.")
		                except Exception as e:
		                    print(f"⚠️ Could not verify 'Contact Us' heading: {e}")

		                driver.quit()

		                
		                driver.find_element(By.XPATH, "//*[text()='Contact Us']")
		                driver.find_element(By.CSS_SELECTOR, "h2.contact-heading")

		                
		                from selenium import webdriver
		                from selenium.webdriver.common.by import By
		                from selenium.webdriver.chrome.service import Service
		                from selenium.webdriver.chrome.options import Options

		                # Setup Chrome
		                chrome_options = Options()
		                chrome_options.add_argument("--start-maximized")
		                service = Service("path/to/chromedriver")
		                driver = webdriver.Chrome(service=service, options=chrome_options)

		                # Open the website
		                driver.get("https://your-website-url.com")

		                try:
		                    # Locate the email element (update XPath/CSS based on your HTML)
		                    email_element = driver.find_element(By.XPATH, "//a[contains(@href, 'mailto:')]")

		                    # Verify visibility
		                    if email_element.is_displayed():
		                        email_text = email_element.text
		                        print(f"✅ Email address is displayed: {email_text}")
		                    else:
		                        print("❌ Email address is NOT visible.")
		                except Exception as e:
		                    print(f"⚠️ Could not verify email address: {e}")

		                driver.quit()

		                
		                driver.find_element(By.XPATH, "//*[text()='support@yourcompany.com']")

		                
		                from selenium import webdriver
		                from selenium.webdriver.common.by import By
		                from selenium.webdriver.chrome.service import Service
		                from selenium.webdriver.chrome.options import Options

		                # Setup Chrome
		                chrome_options = Options()
		                chrome_options.add_argument("--start-maximized")
		                service = Service("path/to/chromedriver")
		                driver = webdriver.Chrome(service=service, options=chrome_options)

		                # Open the website
		                driver.get("https://your-website-url.com")

		                try:
		                    # Locate phone numbers (usually inside <a href="tel:"> tags)
		                    phone_elements = driver.find_elements(By.XPATH, "//a[contains(@href, 'tel:')]")

		                    if phone_elements:
		                        print("✅ Phone numbers found on the page:")
		                        for phone in phone_elements:
		                            if phone.is_displayed():
		                                print(f"   📞 {phone.text}")
		                            else:
		                                print(f"❌ Phone number {phone.text} is not visible.")
		                    else:
		                        print("❌ No phone numbers found on the page.")
		                except Exception as e:
		                    print(f"⚠️ Could not verify phone numbers: {e}")

		                driver.quit()

		                
		                driver.find_elements(By.XPATH, "//*[contains(text(), '123-456')]")

		                
		                from selenium import webdriver
		                from selenium.webdriver.common.by import By
		                from selenium.webdriver.chrome.service import Service
		                from selenium.webdriver.chrome.options import Options

		                # Setup Chrome
		                chrome_options = Options()
		                chrome_options.add_argument("--start-maximized")
		                service = Service("path/to/chromedriver")
		                driver = webdriver.Chrome(service=service, options=chrome_options)

		                # Open the website
		                driver.get("https://your-website-url.com")

		                try:
		                    # Locate the address element (adjust XPath/CSS as per your HTML)
		                    address_element = driver.find_element(By.XPATH, "//address")

		                    # Verify visibility
		                    if address_element.is_displayed():
		                        print(f"✅ Address is displayed: {address_element.text}")
		                    else:
		                        print("❌ Address is NOT visible.")
		                except Exception as e:
		                    print(f"⚠️ Could not verify address: {e}")

		                driver.quit()

		                
		                driver.find_element(By.XPATH, "//*[contains(text(), 'Street')]")
		                driver.find_element(By.CSS_SELECTOR, "div.footer-address")

		                
		                from selenium import webdriver
		                from selenium.webdriver.common.by import By
		                from selenium.webdriver.chrome.service import Service
		                from selenium.webdriver.chrome.options import Options

		                # Setup Chrome
		                chrome_options = Options()
		                chrome_options.add_argument("--start-maximized")
		                service = Service("path/to/chromedriver")
		                driver = webdriver.Chrome(service=service, options=chrome_options)

		                # Open the website
		                driver.get("https://your-website-url.com")

		                try:
		                    # Locate WhatsApp button (commonly a link with wa.me or api.whatsapp.com)
		                    whatsapp_button = driver.find_element(By.XPATH, "//a[contains(@href, 'whatsapp.com') or contains(@href, 'wa.me')]")

		                    # Verify visibility
		                    if whatsapp_button.is_displayed():
		                        print("✅ WhatsApp button is visible on the page.")
		                        print(f"   📲 Button link: {whatsapp_button.get_attribute('href')}")
		                    else:
		                        print("❌ WhatsApp button is NOT visible.")
		                except Exception as e:
		                    print(f"⚠️ Could not verify WhatsApp button: {e}")

		                driver.quit()

		                
		                driver.find_element(By.CSS_SELECTOR, "i.fa-whatsapp")

		                
		                
		        
	}

}
