package br.com.teste;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TesteLogin {
    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("http://127.0.0.1:5500/index.html");
        loginPage = new LoginPage(driver);
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void testLoginValido() {
        loginPage.digitarUsuario("admin");
        loginPage.digitarSenha("12345");
        loginPage.clicarLogin();

        assertEquals("Login bem-sucedido!", loginPage.obterMensagemSucesso());
    }

    @Test
    public void testUsuarioInexistente() {
        loginPage.digitarUsuario("usuarioErrado");
        loginPage.digitarSenha("12345");
        loginPage.clicarLogin();

        assertEquals("Usuário inexistente!", loginPage.obterMensagemErro());
    }

    @Test
    public void testSenhaIncorreta() {
        loginPage.digitarUsuario("admin");
        loginPage.digitarSenha("senhaErrada");
        loginPage.clicarLogin();

        assertEquals("Senha incorreta!", loginPage.obterMensagemErro());
    }

    @Test
    public void testCamposVazios() {
        loginPage.digitarUsuario("");
        loginPage.digitarSenha("");
        loginPage.clicarLogin();

        assertEquals("Preencha todos os campos!", loginPage.obterMensagemErro());
    }
}
