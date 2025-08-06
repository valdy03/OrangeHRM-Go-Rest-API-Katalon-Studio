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

WebUI.openBrowser('')

WebUI.navigateToUrl('https://opensource-demo.orangehrmlive.com/web/index.php/auth/login')

WebUI.setText(findTestObject('Object Repository/username'), username)

WebUI.setText(findTestObject('Object Repository/password'), password)

WebUI.click(findTestObject('Object Repository/button_login'))
WebUI.delay(5)
WebUI.click(findTestObject('Object Repository/button_admin'))
WebUI.click(findTestObject('Object Repository/button_add'))
WebUI.click(findTestObject('Object Repository/dropdown_role'))
WebUI.sendKeys(findTestObject('Object Repository/dropdown_role'), Keys.chord(Keys.ARROW_DOWN))
WebUI.sendKeys(findTestObject('Object Repository/dropdown_role'), Keys.chord(Keys.ENTER))
WebUI.click(findTestObject('Object Repository/dropdown_status'))
WebUI.sendKeys(findTestObject('Object Repository/dropdown_status'), Keys.chord(Keys.ARROW_DOWN))
WebUI.sendKeys(findTestObject('Object Repository/dropdown_status'), Keys.chord(Keys.ENTER))
WebUI.setText(findTestObject('Object Repository/employee_name'), 'a')
WebUI.delay(5)
WebUI.sendKeys(findTestObject('Object Repository/employee_name'), Keys.chord(Keys.ARROW_DOWN))
WebUI.sendKeys(findTestObject('Object Repository/employee_name'), Keys.chord(Keys.ENTER))
WebUI.setText(findTestObject('Object Repository/username_add'), username_add)
WebUI.setText(findTestObject('Object Repository/password_add'), password_add)
WebUI.setText(findTestObject('Object Repository/password_confirm'), password_add)
WebUI.click(findTestObject('Object Repository/button_save'))
// Tunggu dulu sampai navigasi selesai
WebUI.delay(7)

// Verifikasi URL sesuai yang diharapkan
String currentUrl = WebUI.getUrl()
WebUI.verifyMatch(currentUrl, 'https://opensource-demo.orangehrmlive.com/web/index.php/admin/viewSystemUsers', false)

WebUI.closeBrowser()

