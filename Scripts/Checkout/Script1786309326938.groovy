import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('https://www.saucedemo.com/')

WebUI.maximizeWindow()

WebUI.setText(findTestObject('Login/txtUsername'), 'standard_user')

WebUI.setText(findTestObject('Login/txtPassword'), 'secret_sauce')

WebUI.click(findTestObject('Login/btnLogin'))

WebUI.waitForElementVisible(findTestObject('Product/btnAddBackpack'), 1)

WebUI.click(findTestObject('Product/btnAddBackpack'))

WebUI.click(findTestObject('Product/btnAddBikeLight'))

WebUI.verifyElementText(findTestObject('Product/CartIcon'), '2')

WebUI.click(findTestObject('Product/CartIcon'))

WebUI.verifyElementPresent(findTestObject('Product/Backpack'), 2)

WebUI.verifyElementPresent(findTestObject('Product/BikeLight'), 2)

WebUI.click(findTestObject('Checkout/CheckOutButton'))

WebUI.setText(findTestObject('Checkout/txtFirstName'), 'John')

WebUI.setText(findTestObject('Checkout/txtLastName'), 'Doe')

WebUI.setText(findTestObject('Checkout/txtPostalCode'), '40123')

WebUI.click(findTestObject('Checkout/btnContinue'))

WebUI.verifyElementPresent(findTestObject('Checkout/OverViewTitle'), 3)

WebUI.click(findTestObject('Checkout/btnFinish'))

WebUI.verifyElementText(findTestObject('Checkout/ComplateTitle'), 'Thank you for your order!')

WebUI.closeBrowser()

