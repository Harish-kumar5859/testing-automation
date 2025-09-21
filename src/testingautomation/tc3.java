package testingautomation;

public class tc3 {

	public static void main(String[] args) {
		
		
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

		try:
		    # Locate WhatsApp button
		    whatsapp_button = driver.find_element(By.XPATH, "//a[contains(@href, 'whatsapp.com') or contains(@href, 'wa.me')]")

		    # Click WhatsApp button
		    whatsapp_button.click()
		    time.sleep(3)  # wait for new tab to open

		    # Switch to new tab
		    driver.switch_to.window(driver.window_handles[-1])

		    # Verify URL contains whatsapp
		    current_url = driver.current_url
		    if "whatsapp.com" in current_url or "wa.me" in current_url:
		        print(f"✅ WhatsApp button click successful. Opened: {current_url}")
		    else:
		        print(f"❌ Unexpected page opened: {current_url}")

		except Exception as e:
		    print(f"⚠️ Could not verify WhatsApp button click: {e}")

		finally:
		    driver.quit()

		    
		    → works for most typical HTML forms.  
		    - If your Name field has a custom class (e.g., `.form-name`), you can use:  
		    ```python
		    driver.find_element(By.CSS_SELECTOR, "input.form-name")

		    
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
		    driver.get("https://your-website-url.com/contact")

		    try:
		        # Locate Email field (adjust locator as per your HTML)
		        email_field = driver.find_element(By.XPATH, "//input[@type='email' or @name='email' or @id='email' or @placeholder='Email']")

		        # Verify presence and visibility
		        if email_field.is_displayed():
		            print("✅ Email field is present and visible on the page.")
		        else:
		            print("❌ Email field is present but not visible.")
		    except Exception as e:
		        print(f"⚠️ Could not verify Email field: {e}")

		    driver.quit()

		    
		    driver.find_element(By.CSS_SELECTOR, "input.form-email")

		    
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
		    driver.get("https://your-website-url.com/contact")

		    try:
		        # Locate Message field (commonly a textarea)
		        message_field = driver.find_element(By.XPATH, "//textarea[@name='message' or @id='message' or @placeholder='Message']")

		        # Verify presence and visibility
		        if message_field.is_displayed():
		            print("✅ Message field is present and visible on the page.")
		        else:
		            print("❌ Message field is present but not visible.")
		    except Exception as e:
		        print(f"⚠️ Could not verify Message field: {e}")

		    driver.quit()

		    
		    driver.find_element(By.CSS_SELECTOR, "textarea.form-message")

		    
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
		    driver.get("https://your-website-url.com/contact")

		    try:
		        # Locate Terms & Conditions checkbox (adjust locator as per your HTML)
		        terms_checkbox = driver.find_element(By.XPATH, "//input[@type='checkbox' and (@id='terms' or @name='terms')]")

		        # Verify presence and visibility
		        if terms_checkbox.is_displayed() and terms_checkbox.is_enabled():
		            print("✅ Terms & Conditions checkbox is present, visible, and enabled.")
		        else:
		            print("❌ Terms & Conditions checkbox is not visible or not enabled.")
		    except Exception as e:
		        print(f"⚠️ Could not verify Terms & Conditions checkbox: {e}")

		    driver.quit()

		    
		  //input[@type='checkbox' and @id='terms']
		  //input[@name='terms']
		  //label[contains(text(),'Terms & Conditions')]

		    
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
		    driver.get("https://your-website-url.com/contact")

		    try:
		        # Locate "Send Message" button (adjust locator based on your HTML)
		        send_button = driver.find_element(
		            By.XPATH, "//button[text()='Send Message'] | //input[@type='submit' and @value='Send Message']"
		        )

		        # Verify presence and visibility
		        if send_button.is_displayed():
		            print("✅ 'Send Message' button is present and visible on the page.")
		        else:
		            print("❌ 'Send Message' button is present but not visible.")
		    except Exception as e:
		        print(f"⚠️ Could not verify 'Send Message' button: {e}")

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

		    # Open the contact page
		    driver.get("https://your-website-url.com/contact")

		    try:
		        # Locate "Send Message" button (adjust locator as per your HTML)
		        send_button = driver.find_element(
		            By.XPATH, "//button[text()='Send Message'] | //input[@type='submit' and @value='Send Message']"
		        )

		        # Verify button is disabled without filling required fields
		        is_disabled = send_button.get_attribute("disabled")

		        if is_disabled:
		            print("✅ 'Send Message' button is disabled when required fields are empty.")
		        else:
		            print("❌ 'Send Message' button is NOT disabled (form may allow empty submissions).")
		    except Exception as e:
		        print(f"⚠️ Could not verify 'Send Message' button state: {e}")

		    driver.quit()

		    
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

		    # Open contact page
		    driver.get("https://your-website-url.com/contact")

		    try:
		        # Locate the Name field
		        name_field = driver.find_element(By.XPATH, "//input[@name='name' or @id='name' or @placeholder='Name']")

		        # Clear the field to make sure it's empty
		        name_field.clear()

		        # Locate the Send Message button
		        send_button = driver.find_element(
		            By.XPATH, "//button[text()='Send Message'] | //input[@type='submit' and @value='Send Message']"
		        )

		        # Click the button
		        send_button.click()
		        time.sleep(1)  # Wait for validation message

		        # Check if browser shows HTML5 validation message
		        validation_message = name_field.get_attribute("validationMessage")
		        if validation_message:
		            print(f"✅ Name field required validation triggered: {validation_message}")
		        else:
		            print("❌ Name field required validation did NOT trigger.")

		    except Exception as e:
		        print(f"⚠️ Could not verify Name field validation: {e}")

		    driver.quit()

		    
		    driver.find_element(By.CSS_SELECTOR, ".name-error")

		    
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

		    # Open contact page
		    driver.get("https://your-website-url.com/contact")

		    try:
		        # Locate the Email field
		        email_field = driver.find_element(By.XPATH, "//input[@type='email' or @name='email' or @id='email' or @placeholder='Email']")

		        # Enter invalid email
		        email_field.clear()
		        email_field.send_keys("invalidemail")  # invalid format

		        # Locate the Send Message button
		        send_button = driver.find_element(
		            By.XPATH, "//button[text()='Send Message'] | //input[@type='submit' and @value='Send Message']"
		        )

		        # Click the button
		        send_button.click()
		        time.sleep(1)  # Wait for validation message

		        # Check HTML5 email validation
		        validation_message = email_field.get_attribute("validationMessage")
		        if validation_message:
		            print(f"✅ Email format validation triggered: {validation_message}")
		        else:
		            print("❌ Email format validation did NOT trigger.")

		    except Exception as e:
		        print(f"⚠️ Could not verify Email format validation: {e}")

		    driver.quit()

		    
		    driver.find_element(By.CSS_SELECTOR, ".email-error")

		    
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

		    # Open contact page
		    driver.get("https://your-website-url.com/contact")

		    try:
		        # Locate the Message field
		        message_field = driver.find_element(By.XPATH, "//textarea[@name='message' or @id='message' or @placeholder='Message']")

		        # Clear the field to ensure it's empty
		        message_field.clear()

		        # Locate the Send Message button
		        send_button = driver.find_element(
		            By.XPATH, "//button[text()='Send Message'] | //input[@type='submit' and @value='Send Message']"
		        )

		        # Click the button
		        send_button.click()
		        time.sleep(1)  # Wait for validation

		        # Check HTML5 required validation
		        validation_message = message_field.get_attribute("validationMessage")
		        if validation_message:
		            print(f"✅ Message field required validation triggered: {validation_message}")
		        else:
		            print("❌ Message field required validation did NOT trigger.")

		    except Exception as e:
		        print(f"⚠️ Could not verify Message field validation: {e}")

		    driver.quit()

		    
		    driver.find_element(By.CSS_SELECTOR, ".message-error")

		    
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

		    # Open contact page
		    driver.get("https://your-website-url.com/contact")

		    try:
		        # Locate Terms & Conditions checkbox
		        checkbox = driver.find_element(By.XPATH, "//input[@type='checkbox' and (@id='terms' or @name='terms')]")

		        # Ensure checkbox is unchecked
		        if checkbox.is_selected():
		            checkbox.click()

		        # Locate Send Message button
		        send_button = driver.find_element(
		            By.XPATH, "//button[text()='Send Message'] | //input[@type='submit' and @value='Send Message']"
		        )

		        # Click the button
		        send_button.click()
		        time.sleep(1)  # Wait for validation

		        # Check HTML5 required validation
		        validation_message = checkbox.get_attribute("validationMessage")
		        if validation_message:
		            print(f"✅ Checkbox required validation triggered: {validation_message}")
		        else:
		            print("❌ Checkbox required validation did NOT trigger.")

		    except Exception as e:
		        print(f"⚠️ Could not verify checkbox required validation: {e}")

		    driver.quit()

		    
		    driver.find_element(By.CSS_SELECTOR, ".terms-error")

		    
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

		    # Open contact page
		    driver.get("https://your-website-url.com/contact")

		    try:
		        # Fill Name field
		        name_field = driver.find_element(By.XPATH, "//input[@name='name' or @id='name' or @placeholder='Name']")
		        name_field.clear()
		        name_field.send_keys("John Doe")

		        # Fill Email field
		        email_field = driver.find_element(By.XPATH, "//input[@type='email' or @name='email' or @id='email' or @placeholder='Email']")
		        email_field.clear()
		        email_field.send_keys("johndoe@example.com")

		        # Fill Message field
		        message_field = driver.find_element(By.XPATH, "//textarea[@name='message' or @id='message' or @placeholder='Message']")
		        message_field.clear()
		        message_field.send_keys("This is a test message.")

		        # Check Terms & Conditions checkbox
		        checkbox = driver.find_element(By.XPATH, "//input[@type='checkbox' and (@id='terms' or @name='terms')]")
		        if not checkbox.is_selected():
		            checkbox.click()

		        # Click Send Message button
		        send_button = driver.find_element(
		            By.XPATH, "//button[text()='Send Message'] | //input[@type='submit' and @value='Send Message']"
		        )
		        send_button.click()
		        time.sleep(3)  # Wait for form submission

		        # Verify success message (adjust selector as per your site)
		        success_message = driver.find_element(By.CSS_SELECTOR, ".success-message")
		        if success_message.is_displayed():
		            print(f"✅ Form submitted successfully. Message: {success_message.text}")
		        else:
		            print("❌ Form submission may have failed. Success message not displayed.")

		    except Exception as e:
		        print(f"⚠️ Could not verify form submission: {e}")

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

		    # Open contact page
		    driver.get("https://your-website-url.com/contact")

		    try:
		        # Locate Message field
		        message_field = driver.find_element(By.XPATH, "//textarea[@name='message' or @id='message' or @placeholder='Message']")

		        # Get maxlength attribute
		        max_length = message_field.get_attribute("maxlength")
		        print(f"Max length for Message field: {max_length}")

		        # Enter a long string exceeding maxlength
		        long_message = "A" * (int(max_length) + 50) if max_length else "A" * 500
		        message_field.clear()
		        message_field.send_keys(long_message)

		        # Get the value actually entered
		        entered_text = message_field.get_attribute("value")
		        print(f"Entered text length: {len(entered_text)}")
		        
		        if max_length and len(entered_text) > int(max_length):
		            print("❌ Message field exceeded allowed input length!")
		        else:
		            print("✅ Message field input limit enforced correctly.")

		    except Exception as e:
		        print(f"⚠️ Could not verify Message field input limit: {e}")

		    driver.quit()

		    
		    from selenium import webdriver
		    from selenium.webdriver.common.by import By
		    from selenium.webdriver.chrome.service import Service
		    from selenium.webdriver.chrome.options import Options
		    import time

		    # Setup Chrome with mobile emulation
		    mobile_emulation = { "deviceName": "iPhone X" }
		    chrome_options = Options()
		    chrome_options.add_experimental_option("mobileEmulation", mobile_emulation)
		    service = Service("path/to/chromedriver")
		    driver = webdriver.Chrome(service=service, options=chrome_options)

		    # Open the website
		    driver.get("https://your-website-url.com")

		    time.sleep(2)  # Wait for page to load

		    try:
		        # Example: Check if header is visible
		        header = driver.find_element(By.TAG_NAME, "header")
		        if header.is_displayed():
		            print("✅ Header is visible in mobile view.")
		        else:
		            print("❌ Header is NOT visible in mobile view.")

		        # Example: Check if footer is visible
		        footer = driver.find_element(By.TAG_NAME, "footer")
		        if footer.is_displayed():
		            print("✅ Footer is visible in mobile view.")
		        else:
		            print("❌ Footer is NOT visible in mobile view.")

		    except Exception as e:
		        print(f"⚠️ Could not verify responsiveness: {e}")

		    driver.quit()

		    
		    chrome_options.add_argument("window-size=375,812")

		    
		    from selenium import webdriver
		    from selenium.webdriver.common.by import By
		    from selenium.webdriver.chrome.service import Service
		    from selenium.webdriver.chrome.options import Options
		    import time

		    # Setup Chrome with tablet emulation
		    tablet_emulation = { "deviceName": "iPad" }  # or "iPad Pro"
		    chrome_options = Options()
		    chrome_options.add_experimental_option("mobileEmulation", tablet_emulation)
		    service = Service("path/to/chromedriver")
		    driver = webdriver.Chrome(service=service, options=chrome_options)

		    # Open the website
		    driver.get("https://your-website-url.com")
		    time.sleep(2)  # Wait for page to load

		    try:
		        # Example: Check if header is visible
		        header = driver.find_element(By.TAG_NAME, "header")
		        if header.is_displayed():
		            print("✅ Header is visible in tablet view.")
		        else:
		            print("❌ Header is NOT visible in tablet view.")

		        # Example: Check if footer is visible
		        footer = driver.find_element(By.TAG_NAME, "footer")
		        if footer.is_displayed():
		            print("✅ Footer is visible in tablet view.")
		        else:
		            print("❌ Footer is NOT visible in tablet view.")

		    except Exception as e:
		        print(f"⚠️ Could not verify responsiveness: {e}")

		    driver.quit()

		    
		    chrome_options.add_argument("window-size=768,1024")

		    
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
		    driver.get("https://your-website-url.com/contact")

		    try:
		        # Locate email link
		        email_link = driver.find_element(By.XPATH, "//a[starts-with(@href,'mailto:')]")
		        if email_link.is_displayed() and email_link.is_enabled():
		            print(f"✅ Email link is clickable: {email_link.get_attribute('href')}")
		        else:
		            print("❌ Email link is not clickable.")

		        # Locate phone link
		        phone_link = driver.find_element(By.XPATH, "//a[starts-with(@href,'tel:')]")
		        if phone_link.is_displayed() and phone_link.is_enabled():
		            print(f"✅ Phone link is clickable: {phone_link.get_attribute('href')}")
		        else:
		            print("❌ Phone link is not clickable.")

		    except Exception as e:
		        print(f"⚠️ Could not verify email/phone clickability: {e}")

		    driver.quit()

		    
		    
		    
		    from selenium import webdriver
		    from selenium.webdriver.common.by import By
		    from selenium.webdriver.chrome.service import Service
		    from selenium.webdriver.chrome.options import Options
		    from selenium.webdriver.support.ui import WebDriverWait
		    from selenium.webdriver.support import expected_conditions as EC

		    # Setup Chrome
		    chrome_options = Options()
		    chrome_options.add_argument("--start-maximized")
		    service = Service("path/to/chromedriver")
		    driver = webdriver.Chrome(service=service, options=chrome_options)

		    # Open the website
		    driver.get("https://your-website-url.com/contact")

		    try:
		        # Locate WhatsApp button (adjust selector if needed)
		        whatsapp_button = WebDriverWait(driver, 10).until(
		            EC.element_to_be_clickable((By.XPATH, "//a[contains(@href,'wa.me')]"))
		        )

		        # Verify clickable
		        if whatsapp_button.is_displayed() and whatsapp_button.is_enabled():
		            print(f"✅ WhatsApp button is clickable: {whatsapp_button.get_attribute('href')}")
		            
		            # Optionally click the button
		            # whatsapp_button.click()
		            # print("✅ WhatsApp button clicked successfully")
		        else:
		            print("❌ WhatsApp button is not clickable.")

		    except Exception as e:
		        print(f"⚠️ Could not verify WhatsApp button click action: {e}")

		    driver.quit() 

		                  
		    

	}

}
