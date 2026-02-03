package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTests extends BaseTest {

    @Test
    public void positiveLoginTest() {
        LoginPage loginPage = new LoginPage(driver);

        Assert.assertTrue(loginPage.isPageLoaded(), "Страница логина не загрузилась");
        loginPage.login("standard_user", "secret_sauce");

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/inventory.html"),
                "Ожидался переход на /inventory.html, но текущий URL: " + currentUrl);

        System.out.println("Тест positiveLoginTest пройден успешно!");
    }

    @Test
    public void negativeLoginTest_LockedUser() {
        LoginPage loginPage = new LoginPage(driver);

        // Логинимся с заблокированным пользователем
        loginPage.login("locked_out_user", "secret_sauce");

        // Получаем текст ошибки
        String errorText = loginPage.getErrorMessage();

        // Проверяем, что ошибка содержит нужный текст
        Assert.assertTrue(errorText.contains("Epic sadface: Sorry, this user has been locked out"),
                "Ожидалось сообщение о блокировке пользователя, но получено: " + errorText);

        System.out.println("Тест negativeLoginTest_LockedUser пройден успешно!");
    }

    @Test
    public void negativeLoginTest_WrongPassword() {
        LoginPage loginPage = new LoginPage(driver);

        // Логинимся с неправильным паролем
        loginPage.login("standard_user", "wrong_password");

        String errorText = loginPage.getErrorMessage();

        // Проверяем сообщение об ошибке
        Assert.assertTrue(errorText.contains("Epic sadface: Username and password do not match"),
                "Ожидалось сообщение о неверном пароле, но получено: " + errorText);

        System.out.println("Тест negativeLoginTest_WrongPassword пройден успешно!");
    }

    @Test
    public void negativeLoginTest_EmptyCredentials() {
        LoginPage loginPage = new LoginPage(driver);

        // Оставляем поля пустыми и кликаем Login
        loginPage.clickLoginButton();

        String errorText = loginPage.getErrorMessage();

        // Проверяем сообщение об ошибке
        Assert.assertTrue(errorText.contains("Epic sadface: Username is required"),
                "Ожидалось сообщение о пустом логине, но получено: " + errorText);

        System.out.println("Тест negativeLoginTest_EmptyCredentials пройден успешно!");
    }
}