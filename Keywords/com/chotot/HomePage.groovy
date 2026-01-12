package com.chotot
import static com.kms.katalon.core.model.FailureHandling.OPTIONAL
import static com.kms.katalon.core.model.FailureHandling.STOP_ON_FAILURE

import java.awt.RenderingHints.Key

import org.openqa.selenium.Keys

import com.common.page.BasePage
import com.fw.lib.BaseActions
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable

public class HomePage extends BasePage {
	HomePage clickButtonXacNhan(String text) {
		BaseActions.click(webButton(text))
	}

	HomePage inputSearch(String label = 'Tìm sản phẩm...',String text) {
		BaseActions.setText(webSearch(label), text)
		BaseActions.sendKeys(webSearch(label),  Keys.chord(Keys.ENTER))
	}
	
	HomePage clickCategory(String categoryName) {
		BaseActions.waitForPageLoad(GlobalVariable.LongTime)
		BaseActions.waitForElementPresent(webLabelValue(categoryName), GlobalVariable.MediumTime, STOP_ON_FAILURE)
		BaseActions.click(webLabelValue(categoryName))
	}


	def verifyDirecPage(String url) {
		BaseActions.waitForElementNotPresent(webLabel("Tìm kiếm"), GlobalVariable.ShortTime, OPTIONAL)
		WebUI.delay(3)
		BaseActions.waitForPageLoad(GlobalVariable.LongTime)
		println "aaaaaaaaaaa: " + BaseActions.getUrl()
		BaseActions.verifyEqual(BaseActions.getUrl().contains(url), true);
		return this
	}
}
