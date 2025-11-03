package lotto;

import java.util.List;
import java.util.Map;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView(); // 사용자 입력
        LottoMachine lottoMachine = new LottoMachine(); // 로또 발행
        OutputView outputView = new OutputView(); // 결과 출력

        int purchaseAmount = inputView.readPurchaseAmount(); // 구매 금액 입력
        List<Lotto> lottos = lottoMachine.generateLottos(purchaseAmount); // 로또 발행
        outputView.printLottos(lottos); // 발행 결과 출력

        List<Integer> winningNumbers = inputView.readWinningNumbers(); // 당첨 번호 입력
        int bonusNumber = inputView.readBonusNumber(winningNumbers); // 보너스 번호 입력
        WinningNumbers winning = new WinningNumbers(winningNumbers, bonusNumber); // 당첨 번호 객체 생성

        ResultCalculator calculator = new ResultCalculator(); //결과 계산기 생성
        Map<Rank, Integer> results = calculator.calculateResults(lottos, winning); // 당첨 결과 계산

        System.out.println("\n당첨 통계");
        System.out.println("---");

        // MISS는 제외하고 출력
        for (Rank rank : Rank.values()) {
            if (rank == Rank.MISS) continue;
            System.out.printf("%d개 일치%s (%s원) - %d개%n",
                    rank.getMatchCount(),
                    rank == Rank.SECOND ? ", 보너스 볼 일치" : "",
                    String.format("%,d", rank.getPrize()),
                    results.getOrDefault(rank, 0));
        }

        // 수익률 계산 및 출력
        double profitRate = calculator.calculateProfitRate(results, purchaseAmount);
        System.out.printf("총 수익률은 %.1f%%입니다.%n", profitRate);
    }
}
