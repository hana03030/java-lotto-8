package lotto;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        int purchaseAmount = inputView.readPurchaseAmount();

        // 이후 단계에서 LottoMachine을 통해 로또 발행 예정
        System.out.println("구입 금액: " + purchaseAmount + "원");
    }
}
