package br.com.teste;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void preencherUsuario(String usuario) {
        driver.findElement(By.id("usuario")).sendKeys(usuario);
    }

    public void preencherSenha(String senha) {
        driver.findElement(By.id("senha")).sendKeys(senha);
    }

    public void clicarEntrar() {
        driver.findElement(By.id("btnEntrar")).click();
    }

    public String obterMensagemErro() {
        try {
            return driver.findElement(By.id("mensagemErro")).getText();
        } catch (Exception e) {
            return "";
        }
    }
}
