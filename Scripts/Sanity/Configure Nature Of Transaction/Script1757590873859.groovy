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

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/div_Navigate Related Party Transactions_title-text'))

WebUI.click(findTestObject('Configure Nature of transactions/span_Configure Workflow_mdc-tab__text-label'))

WebUI.setText(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Add New/Nature of Transactions/input_text'), 
    'sanitySuite')

WebUI.click(findTestObject('Configure Nature of transactions/company name/span_Company_ng-option-label ng-star-inserted'))

WebUI.click(findTestObject('Configure Nature of transactions/Pan Cin tin/span_PANTINOthers_ng-arrow-wrapper'))

WebUI.click(findTestObject('Configure Nature of transactions/Pan Cin tin/span_PANTINOthers_ng-option-label ng-star-inserted'))

WebUI.click(findTestObject('Configure Nature of transactions/Apply button/button_submit'))

WebUI.click(findTestObject('Configure Nature of transactions/Add new/button_submit'))

WebUI.click(findTestObject('Configure Nature of transactions/Add new/mat-label_Add New_ng-tns-c508571215-88'))

WebUI.setText(findTestObject('Configure Nature of transactions/Add new/input_Nature of Transaction_mat-input-6'), 'Testing')

WebUI.click(findTestObject('Configure Nature of transactions/Save button/button_submit'))

WebUI.verifyTextPresent('Testing', false)

WebUI.verifyTextPresent('SEBI - LODR', false)

WebUI.click(findTestObject('Configure Nature of transactions/Law dropdown/span_SEBI - LODR_ng-arrow-wrapper'))

WebUI.click(findTestObject('Configure Nature of transactions/Law dropdown/span_SEBI - LODR_ng-option-label ng-star-inserted'))

WebUI.verifyTextPresent('GST', false)

WebUI.verifyTextPresent('Not to be included', false)

