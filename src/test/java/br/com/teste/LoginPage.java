package br.com.teste;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void digitarUsuario(String usuario) {
        WebElement campoUsuario = driver.findElement(By.id("username"));
        campoUsuario.clear();
        campoUsuario.sendKeys(usuario);
    }

    public void digitarSenha(String senha) {
        WebElement campoSenha = driver.findElement(By.id("password"));
        campoSenha.clear();
        campoSenha.sendKeys(senha);
    }

    public void clicarLogin() {
        driver.findElement(By.id("btnLogin")).click();
    }

    public String obterMensagemErro() {
        WebElement mensagemErro = driver.findElement(By.id("mensagemErro"));
        return mensagemErro.getText();
    }

    public String obterMensagemSucesso() {
        WebElement mensagemSucesso = driver.findElement(By.id("mensagemSucesso"));
        return mensagemSucesso.getText();
    }
}
