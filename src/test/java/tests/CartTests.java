package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class CartTests extends BaseTest {

    @Test
    public void addItemToCartTest() {
        // Логинимся
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        // Переходим на страницу продуктов
        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertTrue(inventoryPage.isPageLoaded(), "Страница продуктов не загрузилась");

        // Проверяем, что корзина пуста
        int initialCartCount = inventoryPage.getCartItemCount();
        Assert.assertEquals(initialCartCount, 0, "Корзина должна быть пустой перед добавлением товара");

        // Добавляем товар в корзину
        inventoryPage.addFirstItemToCart();

        // Проверяем, что счётчик корзины изменился
        int updatedCartCount = inventoryPage.getCartItemCount();
        Assert.assertEquals(updatedCartCount, 1, "Счётчик корзины должен быть равен 1 после добавления товара");

        // Переходим в корзину
        inventoryPage.goToCart();

        // Проверяем URL корзины
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/cart.html"),
                "Ожидался переход на /cart.html, но текущий URL: " + currentUrl);

        System.out.println("Тест addItemToCartTest пройден успешно!");
    }
}