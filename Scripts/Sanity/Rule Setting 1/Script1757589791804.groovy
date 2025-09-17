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

WebUI.callTestCase(findTestCase('Sanity/LoginTestCase'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Rule Setting/Page/div_Navigate Related Party Transactions_title-text'))

WebUI.click(findTestObject('Rule Setting/Page/span_Audit Committee Approval_mdc-tab__text-label'))

WebUI.setText(findTestObject('Rule Setting/company name/input_text'), 'sanitySuite')

WebUI.click(findTestObject('Rule Setting/company name/Page_PwC/span_Company_ng-option-label ng-star-inserted'))

WebUI.click(findTestObject('Rule Setting/company pan/div_Company_ng-placeholder ng-star-inserted'))

WebUI.click(findTestObject('Rule Setting/company pan/span_PANTINOthers_ng-option-label ng-star-inserted'))

WebUI.click(findTestObject('Rule Setting/save/button_submit'))

WebUI.verifyTextPresent('Testing2', false)

