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

WebUI.click(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/div_Navigate Related Party Transactions_title-text'))

WebUI.click(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/Add New Button/button_submit_1'))

WebUI.setText(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/Add New Button/Basic Info/Company Name/input_text'), 
    'sanitySuite')

WebUI.click(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/Add New Button/Basic Info/Company Pan Cin Tin/ng-dropdown-panel_concat(id(, , aaf8dec3ba1_029ab8'))

WebUI.click(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/Add New Button/Basic Info/Company Pan Cin Tin/div_sanitySuite_ng-placeholder ng-star-inserted'))

WebUI.click(findTestObject('Login and Related party master/input_text_1'))

WebUI.click(findTestObject('Login and Related party master/ng-dropdown-panel_concat(id(, , a7e0b372e6a_a28fc7'))

WebUI.setText(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/Add New Button/Basic Info/Related Party Name/input_Related Party Name_mat-input-3'), 
    'LogiTech')

WebUI.setText(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/Add New Button/Basic Info/Related Party Pan CIN TIN/input_Related Party PANTINOthers_mat-input-4'), 
    'LOGIT1234I')

WebUI.click(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/Add New Button/Basic Info/Whether Listed or Unlisted/span_Whether ListedUnlisted_ng-arrow-wrapper'))

WebUI.click(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/Add New Button/Basic Info/Whether Listed or Unlisted/div_Listed_a91029d3d871-1'))

WebUI.click(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/Add New Button/Mapping/Law/span_Law_ng-arrow-wrapper'))

WebUI.click(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/Add New Button/Mapping/Law/span__ng-option-label ng-star-inserted_1'))

WebUI.click(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/Add New Button/Mapping/Relation of related party with parent or subsidary/span_Relation of related party with parentsubsidiary company_ng-arrow-wrapper'))

WebUI.click(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/Add New Button/Mapping/Relationship Start Date/span_concat(id(, , aab0ef2d0c35-0, , )spanc_ac2d0c'))

WebUI.click(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/Add New Button/Mapping/Relationship Start Date/span_Relationship Start Date_mat-mdc-button-touch-target'))

WebUI.click(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/Add New Button/Mapping/Relationship Start Date/span_WED SEP 10 2025_mdc-button__label'))

WebUI.click(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/Add New Button/Mapping/Relationship Start Date/span_Relation of related party with parents_ee855d'))

WebUI.click(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/Add New Button/Mapping/Relationship Start Date/span_AUG_mat-calendar-body-cell-content mat_560ef2'))

WebUI.click(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/Add New Button/Mapping/Relationship Start Date/span_SEP_mat-calendar-body-cell-content mat_9e8e5f'))

WebUI.click(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/Add New Button/Basic Info/Related Party is Domestic or international/span_Related Party is DomesticInternational_e7b93d'))

WebUI.click(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/Add New Button/Basic Info/Related Party is Domestic or international/span__ng-option-label ng-star-inserted'))

WebUI.click(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/Add New Button/Save button/button_button'))

WebUI.verifyElementText(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/Validation/span_Domestic_ng-star-inserted'), 
    'LogiTech')

