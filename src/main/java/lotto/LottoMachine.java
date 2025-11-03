package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//LottoMachine 클래스는 사용자의 구입 금액을 받아
//해당 금액만큼 로또를 자동 발행하는 역할을 담당
public class LottoMachine {
    private static final int LOTTO_PRICE = 1000;  // 로또 1장의 가격

    //사용자의 구입 금액을 입력받아 로또를 발행
    //@param purchaseAmount 사용자가 입력한 구입 금액
    //@return 발행된 Lotto 객체 리스트
    public List<Lotto> generateLottos(int purchaseAmount) {
        int count = calculateCount(purchaseAmount);
        System.out.println("");
        // 구매 가능한 로또 개수 계산
        System.out.println(count + "개를 구매했습니다.");

        List<Lotto> lottos = new ArrayList<>(); // 발행된 로또를 저장할 리스트
        for (int i = 0; i < count; i++) {
            // 1~45 사이에서 중복되지 않은 6개의 숫자 추출
            List<Integer> numbers = new ArrayList<>(Randoms.pickUniqueNumbersInRange(1, 45, 6));
            Collections.sort(numbers); // 오름차순 정렬
            lottos.add(new Lotto(numbers)); // Lotto 객체로 저장
        }

        return lottos; // 발행된 로또 전체 반환
    }

    private int calculateCount(int purchaseAmount) {
        return purchaseAmount / LOTTO_PRICE;
    }
}