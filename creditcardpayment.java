public class CreditCardPayment extends Payment {
    @Override
    public void processPayment() {
        System.out.println("Проверка данных кредитной карты...");
        System.out.println("Обработка транзакции по кредитной карте...");
        System.out.println("Оплата кредитной картой прошла успешно.");
    }
}