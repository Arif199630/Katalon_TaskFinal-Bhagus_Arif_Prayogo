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

Mobile.startApplication('C:\\Users\\User\\Downloads\\Todo_2.0_APKPure.apk', true)

Mobile.waitForElementPresent(findTestObject('IntroRed_Page/Createtask_text'), 30)

Mobile.verifyElementVisible(findTestObject('IntroRed_Page/Createtask_text'), 30)

Mobile.swipe(600, 838, 64, 955)

Mobile.waitForElementPresent(findTestObject('IntroPurple_Page/CreateCategory_text'), 30)

Mobile.verifyElementVisible(findTestObject('IntroPurple_Page/CreateCategory_text'), 30)

Mobile.swipe(600, 838, 64, 955)

Mobile.waitForElementPresent(findTestObject('IntroGreen_Page/Tapontask_text'), 30)

Mobile.verifyElementVisible(findTestObject('IntroGreen_Page/Tapontask_text'), 30)

Mobile.swipe(600, 838, 64, 955)

Mobile.waitForElementPresent(findTestObject('IntroBlue_Page/GETSTARTED_Button'), 30)

Mobile.verifyElementVisible(findTestObject('IntroBlue_Page/GETSTARTED_Button'), 30)

Mobile.tap(findTestObject('IntroBlue_Page/GETSTARTED_Button'), 0)

Mobile.waitForElementPresent(findTestObject('Dashboard_Page/Notasktoshow_text'), 30)

Mobile.verifyElementVisible(findTestObject('Dashboard_Page/Notasktoshow_text'), 30)

