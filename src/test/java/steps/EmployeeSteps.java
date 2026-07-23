package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import pages.EmployeePage;
import utils.UIActions;

import static utils.DriverFactory.getDriver;
import static utils.Logger.INFO;
import static utils.ScreenshotUtil.takeScreenshot;

/**
 * Step definitions para testes de Funcionários (Employee)
 */
public class EmployeeSteps {

    private WebDriver driver;
    private EmployeePage employeePage;
    private UIActions uiActions;

    @Given("o usuário está logado na plataforma OrangeHRM")
    public void oUsuárioEstáLogadoNaPlataformaOrangeHRM() {
        driver = getDriver();
        employeePage = new EmployeePage(driver);
        uiActions = new UIActions(driver);

        INFO("✓ Usuário logado automaticamente via Hook");
        takeScreenshot(driver, "step_usuario_logado");
    }

    @And("acessa o menu {string}")
    public void acessaOMenu(String menuName) {
        employeePage.clickMenuPim();
        INFO("✓ Menu PIM acessado");
        takeScreenshot(driver, "step_clique_no_botão_PIM");
    }

    @And("clica na opção Add Employee")
    public void clicaNaOpcaoAddEmployee() {
        employeePage.clickMenuAddEmployee();
        INFO("✓ Opção 'Add Employee' clicada");
        takeScreenshot(driver, "step_clique_no_botão_Add_Employee");
    }

    @And("preenche os campos com os valores {}, {}, {}")
    public void preencheOsCamposComOsValores(String firstName, String middleName, String lastName) {
        employeePage.fillFirstName(firstName);
        employeePage.fillMiddleName(middleName);
        employeePage.fillLastName(lastName);
        INFO("✓ Campos nome preenchidos: " + firstName + " " + middleName + " " + lastName);
        takeScreenshot(driver, "step_preenchimento_dos_campos");
    }

    @And("preenche o campo Employee ID com o valor {}")
    public void preencheOCampoEmployeeIDComOValor(String employeeID) {
        employeePage.fillEmployeeId(employeeID);
        INFO("✓ Employee ID preenchido: " + employeeID);
        takeScreenshot(driver, "step_preenchimento_employee_id");
    }

    @And("ativa a opção {string}")
    public void ativaAOpcao(String optionName) {
        employeePage.clickToggleSwitchCreateLoginDetails();
        INFO("✓ Opção '" + optionName + "' ativada");
        takeScreenshot(driver, "step_opcao_ativada");
    }

    @And("informa as credenciais passando os valores: {string}, {string}, {string}.")
    public void informaAsCredenciaisPassandoOsValores(String username, String password, String confirmPassword) {
        employeePage.fillUsername(username);
        employeePage.fillPassword(password);
        employeePage.fillConfirmPassword(confirmPassword);
        INFO("✓ Credenciais preenchidas para usuário: " + username);
        takeScreenshot(driver, "step_preenchimento_das_credenciais");
    }

    @And("faz o upload da foto com contida no caminho {string}")
    public void fazOUploadDaFotoComContidaNoCaminho(String photo) {
        employeePage.clickUploadIcon();
        employeePage.uploadPhoto(photo);
        INFO("✓ Upload de foto iniciado: " + photo);
        takeScreenshot(driver, "step_upload_da_foto");

        // Aguarda o upload ser processado
        uiActions.waitForElementInvisible(org.openqa.selenium.By.xpath("//div[contains(@class, 'upload-progress')]"));
        uiActions.pressEscape();
        INFO("✓ Upload de foto concluído");
    }

    @And("clica em {string}")
    public void clicaEm(String buttonName) {
        employeePage.clickBtnSave();
        INFO("✓ Botão '" + buttonName + "' clicado");
        takeScreenshot(driver, "step_clicando_no_botão_Salvar");
    }

    @Then("o sistema deve exibir uma mensagem de sucesso no rodapé")
    public void oSistemaDeveExibirUmaMensagemDeSucessoNoRodape() {
        employeePage.verifyMensageSucess();
        INFO("✓ Mensagem de sucesso validada");
        takeScreenshot(driver, "step_mensagem_sucesso_validada");
    }
}