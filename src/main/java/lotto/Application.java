package lotto;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView(); // 사용자 입력
        LottoMachine lottoMachine = new LottoMachine(); // 로또 발행
        OutputView outputView = new OutputView(); // 결과 출력

        int purchaseAmount = inputView.readPurchaseAmount(); // 구매 금액 입력
        List<Lotto> lottos = lottoMachine.generateLottos(purchaseAmount); // 로또 발행
        outputView.printLottos(lottos); // 발행 결과 출력

        List<Integer> winningNumbers = inputView.readWinningNumbers(); // 당첨 번호 입력
        int bonusNumber = inputView.readBonusNumber(winningNumbers);
        WinningNumbers winning = new WinningNumbers(winningNumbers, bonusNumber);
    }
}
