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
import com.kms.katalon.core.testdata.TestDataFactory
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.TestObjectProperty
import com.kms.katalon.core.testobject.ConditionType
import groovy.json.JsonOutput

// Ambil data dari Excel (baris ke-1 tanpa header)
def data = TestDataFactory.findTestData('Data_put')
int row = 1

def id_put = data.getValue('id_put', row)
def name_put = data.getValue('name_put', row)
def email_put = data.getValue('email_put', row)
def gender_put = data.getValue('gender_put', row)
def status_put = data.getValue('status_put', row)


def response = WS.sendRequest(findTestObject('Object Repository/API/PUT', [
    ('id_put') : id_put,
    ('name_put') : name_put,
    ('email_put') : email_put,
    ('gender_put') : gender_put,
    ('status_put') : status_put
]))

// Verifikasi status response
WS.verifyResponseStatusCode(response, 200)
println "Response:\n" + response.getResponseBodyContent()