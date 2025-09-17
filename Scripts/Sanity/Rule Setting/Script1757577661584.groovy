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

WebUI.click(findTestObject('Rule Setting/Add New/Add New button/button_button'))

WebUI.click(findTestObject('Rule Setting/Add New/Company Name/div_Company Name_mat-mdc-select-trigger ng-tns-c1711764913-83'))

WebUI.click(findTestObject('Rule Setting/Add New/Company Name/span_BAL_RPT_RP_mdc-list-item__primary-text'))

WebUI.click(findTestObject('Rule Setting/Add New/Pan Tin Cin/div_Dummy Comp 2_mat-mdc-form-field-infix ng-tns-c508571215-84'))

WebUI.click(findTestObject('Rule Setting/Add New/Pan Tin Cin/span_Analyse_mdc-list-item__primary-text'))

WebUI.setText(findTestObject('Rule Setting/Add New/Name of rule/input_Name of Rule_mat-input-2'), 'Testing2')

WebUI.click(findTestObject('Rule Setting/Add New/Start Date/div_Name of Rule_mat-mdc-form-field-infix ng-tns-c508571215-87'))

WebUI.click(findTestObject('Rule Setting/Add New/Start Date/span_Privacy Policy_mdc-list-item__primary-text'))

WebUI.setText(findTestObject('Rule Setting/Add New/Related Party Code/input_text'), 'Related Party Name')

WebUI.click(findTestObject('Rule Setting/Add New/Related Party Code/span_concat(id(, , a91d32466f04-0, , )spanc_93ebb8'))

WebUI.click(findTestObject('Rule Setting/Add New/In List/span_IN LIST_ng-arrow-wrapper'))

WebUI.click(findTestObject('Rule Setting/Add New/In List/span_Analyse_ng-option-label ng-star-inserted'))

WebUI.setText(findTestObject('Rule Setting/Add New/related party code/input_text'), 'LogiTech')

WebUI.click(findTestObject('Rule Setting/Add New/related party code/label__mdc-label'))

WebUI.click(findTestObject('Rule Setting/Add New/Law/div_Law_mat-mdc-select-trigger ng-tns-c1711_e3f856'))

WebUI.click(findTestObject('Rule Setting/Add New/Law/span_Analyse_mdc-list-item__primary-text'))

WebUI.click(findTestObject('Rule Setting/Add New/Nature of transaction/div_Nature of Transaction_mat-mdc-select-tr_da2194'))

WebUI.click(findTestObject('Rule Setting/Add New/Nature of transaction/span_Analyse_mdc-list-item__primary-text'))

WebUI.click(findTestObject('Rule Setting/Add New/Save button/button_button'))

WebUI.delay(4)

WebUI.setText(findTestObject('Rule Setting/company name/input_text'), 'sanitySuite')

WebUI.click(findTestObject('Rule Setting/company name/Page_PwC/span_Company_ng-option-label ng-star-inserted'))

WebUI.click(findTestObject('Rule Setting/company pan/div_Company_ng-placeholder ng-star-inserted'))

WebUI.click(findTestObject('Rule Setting/company pan/span_PANTINOthers_ng-option-label ng-star-inserted'))

WebUI.click(findTestObject('Rule Setting/save/button_submit'))

WebUI.verifyElementText(findTestObject('Rule Setting/save/span_Action_ng-star-inserted'), 'Testing2')

