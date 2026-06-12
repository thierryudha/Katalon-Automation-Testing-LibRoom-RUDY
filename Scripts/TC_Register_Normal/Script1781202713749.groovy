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

WebUI.click(findTestObject('Page_Rudy Ruang Study/a_Login'))

WebUI.click(findTestObject('Page_Masuk - Rudy Ruang Study/a_Daftar'))

WebUI.selectOptionByValue(findTestObject('Page_Pilih Role - Rudy Ruang Study/select_Daftar sebagai'), 'mahasiswa', false)

WebUI.click(findTestObject('Page_Pilih Role - Rudy Ruang Study/button_Lanjut'))

WebUI.setText(findTestObject('Page_Daftar Mahasiswa - Rudy Ruang Study/input_Masukkan NIM'), '2407411036')

WebUI.setText(findTestObject('Page_Daftar Mahasiswa - Rudy Ruang Study/input_Masukkan Nama Lengkap'), 'Joan Mir')

WebUI.setText(findTestObject('Page_Daftar Mahasiswa - Rudy Ruang Study/input_Contoh_ 08123456789'), '083636363636')

WebUI.setText(findTestObject('Page_Daftar Mahasiswa - Rudy Ruang Study/input_emailcontoh.com'), 'joanmirtes@gmail.com')

WebUI.selectOptionByValue(findTestObject('Page_Daftar Mahasiswa - Rudy Ruang Study/select_Jurusan'), 'Teknik Mesin', false)

WebUI.selectOptionByValue(findTestObject('Page_Daftar Mahasiswa - Rudy Ruang Study/select_Program Studi'), 'Teknik Mesin', 
    false)

WebUI.click(findTestObject('Page_Daftar Mahasiswa - Rudy Ruang Study/input_Buat Password'))

WebUI.setEncryptedText(findTestObject('Page_Daftar Mahasiswa - Rudy Ruang Study/input_Buat Password'), '8SQVv/p9jVRHBNVLPYOwjA==')

WebUI.click(findTestObject('Page_Daftar Mahasiswa - Rudy Ruang Study/input_Ulangi Password'))

WebUI.setEncryptedText(findTestObject('Page_Daftar Mahasiswa - Rudy Ruang Study/input_Ulangi Password'), '8SQVv/p9jVRHBNVLPYOwjA==')

WebUI.click(findTestObject('Page_Daftar Mahasiswa - Rudy Ruang Study/label_Pilih File'))

WebUI.uploadFile(findTestObject('Page_Daftar Mahasiswa - Rudy Ruang Study/input_Pilih File'), 'C:\\testing\\contohruangan.png')

WebUI.click(findTestObject('Page_Daftar Mahasiswa - Rudy Ruang Study/button_Daftar'))

WebUI.click(findTestObject('Page_Daftar Mahasiswa - Rudy Ruang Study/button_confirmYes'))

WebUI.click(findTestObject('Page_Daftar Mahasiswa - Rudy Ruang Study/a_Mengerti'))

