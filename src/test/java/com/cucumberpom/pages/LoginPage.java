package com.cucumberpom.pages;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.cucumberpom.base.BaseTest;

public class LoginPage extends BaseTest {
	
	@FindBy(css = "input[name=\"username\"]" )
	WebElement userName;
	@FindBy(css = "input[name=\"password\"]" )
	WebElement password;
	@FindBy(css = "button[type=submit]" )
	WebElement botonLogin;
	
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
	public LoginPage() {
		PageFactory.initElements(driver, this);		
	}
	public void sistemaVarificaQueElUsuarioEsteEnElHomePage() throws InterruptedException {
		try {
			WebElement loginTitulo = wait.until(ExpectedConditions.visibilityOfElementLocated(
			By.cssSelector("h5[class='oxd-text oxd-text--h5 orangehrm-login-title']")));
			String textoLogin = loginTitulo.getText();
			String ExpectedTitle = "Login";
			Assert.assertEquals(ExpectedTitle, textoLogin);
			
			
		} catch (Exception e) {
			System.out.println("Options not available");
		}
		
	}
		
	public void usuarioIngresaLasCredenciales()throws InterruptedException{
		String user = prop.getProperty("userName");
		String password = prop.getProperty("password");
		doLogin(user, password);
	 }
	
	public void doLogin(String usuario, String contrasena) throws InterruptedException {
		wait.until(ExpectedConditions.visibilityOf(userName)).sendKeys(usuario);
		wait.until(ExpectedConditions.visibilityOf(password)).sendKeys(contrasena);
		botonLogin.click();
		
	}

}
