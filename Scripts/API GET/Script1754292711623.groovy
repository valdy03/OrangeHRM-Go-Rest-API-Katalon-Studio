import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import groovy.json.JsonSlurper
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

import groovy.json.JsonSlurper
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS

def testData = findTestData('Data_API')
def id = testData.getValue('id',1)
for (def i = 1; i <= testData.getRowNumbers(); i++) {
    
    def expectedName = testData.getValue('name', i)
    def expectedEmail = testData.getValue('email', i)
    def expectedGender = testData.getValue('gender', i)
    def expectedStatus = testData.getValue('status', i)

    println("Testing ID: ${id}")

    def params = ['id': id]

    def response = WS.sendRequest(findTestObject('API/GET', params))

    // Verifikasi status code 200 OK
    WS.verifyResponseStatusCode(response, 200)

    // Parsing response JSON
    def jsonResponse = new JsonSlurper().parseText(response.getResponseText())

    // Validasi setiap field sesuai data Excel
    assert jsonResponse.name == expectedName : "Name tidak sesuai. Expected: ${expectedName}, Actual: ${jsonResponse.name}"
    assert jsonResponse.email == expectedEmail : "Email tidak sesuai. Expected: ${expectedEmail}, Actual: ${jsonResponse.email}"
    assert jsonResponse.gender == expectedGender : "Gender tidak sesuai. Expected: ${expectedGender}, Actual: ${jsonResponse.gender}"
    assert jsonResponse.status == expectedStatus : "Status tidak sesuai. Expected: ${expectedStatus}, Actual: ${jsonResponse.status}"

    println("Validation passed for ID ${id}")
}
