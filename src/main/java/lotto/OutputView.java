package lotto;

import java.util.List;
import lotto.Lotto;

public class OutputView {
    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers()); // 로또 번호 리스트 출력
        }
    }
}
