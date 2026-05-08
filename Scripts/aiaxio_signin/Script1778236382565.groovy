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

WebUI.navigateToUrl('https://aiaxio.com')

WebUI.click(findTestObject('Page_AIAXIO - AI Matched To Your Need/button_Sign In'))

WebUI.setText(findTestObject('Page_Sign In  AIAXIO/input_nameexample.com'), 'bhuiyanaman71@gmail.com')

WebUI.setEncryptedText(findTestObject('Page_Sign In  AIAXIO/input_password'), 'DwTTIjmC6TI9JMF5OjsWNA==')

WebUI.click(findTestObject('Page_Sign In  AIAXIO/button_inline-flex items-center justify-center g'))

WebUI.click(findTestObject('Page_Sign In  AIAXIO/button_Sign In'))

WebUI.click(findTestObject('Page_AIAXIO - AI Matched To Your Need/h1_AIAXIO-AI Matched To Your Need'))

WebUI.setText(findTestObject('Page_AIAXIO - AI Matched To Your Need/input_Search'), 'test')

WebUI.sendKeys(findTestObject('Page_AIAXIO - AI Matched To Your Need/input_Search'), Keys.chord(Keys.ENTER))

