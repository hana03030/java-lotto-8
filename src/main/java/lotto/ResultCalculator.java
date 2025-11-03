package lotto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ResultCalculator {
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
}