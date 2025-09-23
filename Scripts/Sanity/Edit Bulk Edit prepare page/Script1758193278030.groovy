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

WebUI.callTestCase(findTestCase('Sanity/preparePage'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Prepare Page Bulk Edit Edit/Edit/svg'))

WebUI.click(findTestObject('Prepare Page Bulk Edit Edit/Line items/td_AAACB2894G_mat-mdc-cell mdc-data-table__cell cdk-cell cell cdk-column-lineItem mat-column-lineItem left_alignment ng-star-inserted'))

WebUI.setText(findTestObject('Prepare Page Bulk Edit Edit/Line items/input_AAACB2894G_ng-untouched ng-pristine n_a499d6'), 
    'testing')

WebUI.click(findTestObject('Prepare Page Bulk Edit Edit/Line items/edit 2/td_AAACB2894G_mat-mdc-cell mdc-data-table__cell cdk-cell cell cdk-column-lineItem mat-column-lineItem left_alignment ng-star-inserted editable'))

WebUI.setText(findTestObject('Prepare Page Bulk Edit Edit/Line items/edit 2/input_AAACB2894G_ng-untouched ng-pristine n_a499d6'), 
    'testing2')

WebUI.verifyTextPresent('Save', false)

WebUI.click(findTestObject('Prepare Page Bulk Edit Edit/Corrected button/button_Passed  Total transactions - Failed transactions(0.00)_secondary_button'))

WebUI.verifyElementPresent(findTestObject('Prepare Page Bulk Edit Edit/Corrected button/div_Save_mat-mdc-dialog-surface mdc-dialog__35118c'), 
    0)

//WebUI.verifyElementClickable(findTestObject('Prepare Page Bulk Edit Edit/Popup save/button_submit'))
WebUI.click(findTestObject('Prepare Page Bulk Edit Edit/Corrected button/button_submit'))

WebUI.delay(5)

WebUI.verifyTextPresent('Excluded', false)

WebUI.verifyTextPresent('Processed', false)

WebUI.click(findTestObject('Prepare Page Bulk Edit Edit/Processed/span_(195)_dot_circle'))

WebUI.delay(7)

WebUI.click(findTestObject('Prepare Page Bulk Edit Edit/CheckBox/Page_PwC/div_(0)_mdc-checkbox'))

WebUI.click(findTestObject('Prepare Page Bulk Edit Edit/Exclude_Include/app-icon-button_Passed  Total transactions _e5c04d'))

WebUI.click(findTestObject('Prepare Page Bulk Edit Edit/Exclude_Include/button_submit'))

WebUI.click(findTestObject('Prepare Page Bulk Edit Edit/CheckBox/span_(0)_dot_circle'))

WebUI.click(findTestObject('Prepare Page Bulk Edit Edit/CheckBox/Page_PwC/div_(0)_mdc-checkbox'))

WebUI.click(findTestObject('Prepare Page Bulk Edit Edit/Include button/app-icon-button_Passed  Total transactions - Failed transactions(0.00)_mat-mdc-tooltip-trigger ng-star-inserted'))

WebUI.click(findTestObject('Prepare Page Bulk Edit Edit/Exclude_Include/button_submit'))

WebUI.click(findTestObject('Prepare Page Bulk Edit Edit/Processed/span_(195)_dot_circle'))

