public class PayPalPayment extends Payment implements Refundable {
    @Override
    public void processPayment() {
        System.out.println("Вход в аккаунт PayPal...");
        System.out.println("Проверка баланса PayPal...");
        System.out.println("Обработка транзакции через PayPal...");
        System.out.println("Оплата через PayPal прошла успешно.");
    }

    @Override
    public void refund() {
        System.out.println("Инициация возврата через PayPal...");
        System.out.println("Возврат средств на аккаунт клиента выполнен.");
    }
}