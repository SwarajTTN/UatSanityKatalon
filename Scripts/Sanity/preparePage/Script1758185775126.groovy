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
import org.openqa.selenium.JavascriptExecutor as JavascriptExecutor

WebUI.callTestCase(findTestCase('Sanity/LoginTestCase'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Prepare Page/Page_PwC/div_Upload_title-text'))

WebUI.setText(findTestObject('Prepare Page/Data Type/input_text'), 'Related Party Transactions')

WebUI.click(findTestObject('Prepare Page/Data Type/span_Data Type_ng-star-inserted'))

WebUI.click(findTestObject('Prepare Page/Company/span_All Company (921)_ng-arrow-wrapper'))

WebUI.click(findTestObject('Prepare Page/Company/div_All Company (921)_mdc-checkbox'))

WebUI.setText(findTestObject('Prepare Page/Company/input_text'), 'XYZ Limited')

WebUI.click(findTestObject('Prepare Page/Company/checkBoxClick/CheckBox/div'))

WebUI.click(findTestObject('Prepare Page/From Dropdown/span_Aug 2025_ng-arrow-wrapper'))

WebUI.click(findTestObject('Prepare Page/From Dropdown/Page_PwC/span_Jan 2018_ng-option-label ng-star-inserted12'))

WebUI.click(findTestObject('Prepare Page/Apply button/button_submit'))

WebUI.delay(10)

// Improved scrolling approach
// Option 1: Using JavaScript to scroll horizontally
WebUI.executeJavaScript('window.scrollTo(1557, 431)', null)

// Option 2: Scroll to a specific element if you can identify it
// WebUI.scrollToElement(findTestObject('Object/Path/To/MIS_Element'), 10)
// Option 3: Scroll to the right edge of a container (if you know the container)
// String scrollScript = "document.querySelector('.your-container-class').scrollLeft = document.querySelector('.your-container-class').scrollWidth"
// WebUI.executeJavaScript(scrollScript, null)
// Wait a moment after scrolling
WebUI.delay(5)

