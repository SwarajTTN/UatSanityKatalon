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

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/span_Configure Nature of Transactions_mdc-t_039491'))

WebUI.setText(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/company/input_text (1)'), 
    'sanitySuite')

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/company/ng-dropdown-panel_Company_a8673837260d'))

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/span_Configure Nature of Transactions_mdc-t_039491'))

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Company Pan Tin Cin/span_PANTINOthers_ng-arrow-wrapper'))

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Company Pan Tin Cin/ng-dropdown-panel_PANTINOthers_a079afce5c1b'))

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Period/span_Period_ng-arrow-wrapper'))

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Period/div'))

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Period/div_1'))

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Apply/button_submit'))

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Add New/button_button'))

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Add New/Related Party Name/span_Related Party Name_ng-arrow-wrapper'))

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Add New/Related Party Name/ng-dropdown-panel_concat(id(, , a9b368d1777_da5705'))

WebUI.setText(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Add New/Related Party Pan Tin Cin/input_text'), 
    'LOGIT1234I')

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Add New/Related Party Pan Tin Cin/ng-dropdown-panel_Remarks on approval by audit committee_a4eb7cafd6af'))

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Add New/Period/span_Period_ng-arrow-wrapper'))

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Add New/Period/div_concat(id(, , a49909f11ff4-1, , ))_a499_719ea7'))

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Add New/Law/span_Law_ng-arrow-wrapper'))

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Add New/Law/span_concat(id(, , ada461009bee-0, , )spanc_8d9806'))

WebUI.setText(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Add New/Nature of Transactions/input_text'), 
    'testing')

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Add New/Nature of Transactions/span_concat(id(, , a4ccc38d42b2-0, , )spanc_aafb08'))

WebUI.setText(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Add New/value of the related party transaction/input_Value of the related party transaction as approved by the audit committee_mat-input-2'), 
    '1000')

WebUI.setText(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Add New/Remarks/input_Remarks on approval by audit committee_mat-input-3'), 
    'testing')

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Add New/Save/button_button'))

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Period/span_Period_ng-arrow-wrapper'))

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Period/div'))

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Period/div_1'))

WebUI.click(findTestObject('Audit Committee Approval/Page_PwC/Define Page/Audit Committee Approval Tab/Apply/button_submit'))

