package lotto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ResultCalculator {
    // 로또별 등수 카운트
    public Map<Rank, Integer> calculateResults(List<Lotto> lottos, WinningNumbers winning) {
        Map<Rank, Integer> results = new HashMap<>();
        for (Lotto lotto : lottos) {
            Rank rank = getRank(lotto, winning);
            results.put(rank, results.getOrDefault(rank, 0) + 1);
        }
        return results;
    }

    private Rank getRank(Lotto lotto, WinningNumbers winning) {
        long matchCount = lotto.getNumbers().stream()
                .filter(winning.getWinningNumbers()::contains)
                .count();
        boolean hasBonus = lotto.getNumbers().contains(winning.getBonusNumber());
        return Rank.valueOf((int) matchCount, hasBonus);
    }

    // 수익률 계산 로직 추가
    public double calculateProfitRate(Map<Rank, Integer> results, int purchaseAmount) {
        long totalPrize = 0L;

        for (Map.Entry<Rank, Integer> entry : results.entrySet()) {
            Rank rank = entry.getKey();
            int count = entry.getValue();
            totalPrize += (long) rank.getPrize() * count; // 각 등수별 총 상금 누적
        }

        double rate = (double) totalPrize / purchaseAmount * 100;
        return Math.round(rate * 10.0) / 10.0; // 둘째 자리에서 반올림
    }
}