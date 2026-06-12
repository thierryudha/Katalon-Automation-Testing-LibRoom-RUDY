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

WebUI.navigateToUrl('http://localhost/pblperpustakaan/')

WebUI.click(findTestObject('Page_Rudy Ruang Study/a_Login (13)'))

WebUI.setText(findTestObject('Page_Masuk - Rudy Ruang Study/input_Masukkan NIM_NIP (11)'), 'adminrudy1')

WebUI.setEncryptedText(findTestObject('Page_Masuk - Rudy Ruang Study/input_Masukkan Password (11)'), '8SQVv/p9jVSetdAvTyxx2PheOO0VNNcN')

WebUI.click(findTestObject('Page_Masuk - Rudy Ruang Study/button_submit (11)'))

WebUI.click(findTestObject('Page_Dashboard Admin - Rudy/a_Data Akun (10)'))

WebUI.setText(findTestObject('Page_Data Akun User - Rudy/input_Cari nama atau NIM_NIP akun (3)'), 'Thierry')

WebUI.click(findTestObject('Page_Data Akun User - Rudy/button_Terapkan (7)'))

WebUI.click(findTestObject('Page_Data Akun User - Rudy/button_Ubah Status (1)'))

WebUI.click(findTestObject('Page_Data Akun User - Rudy/label_Ditolak'))

WebUI.setText(findTestObject('Page_Data Akun User - Rudy/textarea_Masukkan alasan'), 'Kamu Ditolak')

WebUI.click(findTestObject('Page_Data Akun User - Rudy/button_Simpan (1)'))

