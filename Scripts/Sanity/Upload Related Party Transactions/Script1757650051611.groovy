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

WebUI.click(findTestObject('Upload/Upload Master/Generic/Upload file/div_Reset to default_col select-files-col files_area ng-star-inserted'))

WebUI.uploadFileWithDragAndDrop(findTestObject('Upload/Upload Master/Generic/Upload file/span_Reset to default_upload_text'), 
    GenericTransactional)

WebUI.click(findTestObject('Upload/Upload Master/Generic/Source/span_Source_ng-arrow-wrapper'))

WebUI.click(findTestObject('Upload/Upload Master/Generic/Source/span_orange_td_ng-option-label ng-star-inserted'))

WebUI.click(findTestObject('Upload/Upload Master/Generic/Category/span_Category_ng-arrow-wrapper'))

WebUI.click(findTestObject('Upload/Upload Transactions/Page_PwC/span_Masters_ng-option-label ng-star-inserted'))

WebUI.setText(findTestObject('Upload/Upload Master/Generic/Data Type/input_text'), 'Related Party Transactions')

WebUI.click(findTestObject('Upload/Upload Transactions/Page_PwC/span_Loan Details_ng-option-label ng-star-inserted'))

WebUI.click(findTestObject('Upload/Upload Master/Generic/Upload file/button_submit'))

WebUI.delay(10)

WebUI.refresh()

