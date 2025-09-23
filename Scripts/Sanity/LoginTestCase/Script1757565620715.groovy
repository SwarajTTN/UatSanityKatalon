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

WebUI.maximizeWindow()

WebUI.navigateToUrl('https://uat3.asp2.aw.navigatetax.pwc.co.in/#/login')

WebUI.setText(findTestObject('Login and Related party master/Login/UserName/input_USERNAME_mat-input-0'), 'itadmin_gst_tp_test')

WebUI.setText(findTestObject('Login and Related party master/Login/Password/input_PASSWORD_mat-input-1'), 'itadmin@123')

WebUI.click(findTestObject('Login and Related party master/Login/button_submit'))

WebUI.click(findTestObject('Login and Related party master/Menu/mat-icon_v9.0.3_mat-icon notranslate materi_bacee5'))

WebUI.click(findTestObject('Login and Related party master/Navigate Related Party Transactions/span'))

WebUI.click(findTestObject('Login and Related party master/a_Report_menu ng-star-inserted'))

WebUI.verifyTextPresent('Define', false)

WebUI.verifyElementClickable(findTestObject('Login and Related party master/Navigate Related Party Transactions/Define Page/div_Navigate Related Party Transactions_title-text'))

WebUI.verifyTextPresent('Upload', false)

WebUI.verifyElementClickable(findTestObject('Login and Related party master/Upload button/div_Define_title-text'))

WebUI.verifyTextPresent('Prepare', false)

WebUI.verifyElementClickable(findTestObject('Prepare Page/Page_PwC/div_Upload_title-text'))

WebUI.verifyTextPresent('Report', false)

