package FEBPROJECT.src.dinesh;
import java.util.*;
public class bankprocesss {
    public static int[] solution(int[] balances, String[] requests) {
        int[] result = Arrays.copyOf(balances, balances.length);
        TreeMap<Long, List<int[]>> cashbackMap = new TreeMap<>(); // key: cashback timestamp, value: list of [accountIndex, cashbackAmount]
        int n = requests.length;

        for (int reqIndex = 0; reqIndex < n; reqIndex++) {
            String[] parts = requests[reqIndex].split(" ");
            String type = parts[0];
            long timestamp = Long.parseLong(parts[1]);
            int holderId = Integer.parseInt(parts[2]) - 1; // Convert to 0-based index
            int amount = Integer.parseInt(parts[3]);

            // Apply all due cashback entries before this timestamp
            while (!cashbackMap.isEmpty() && cashbackMap.firstKey() <= timestamp) {
                Map.Entry<Long, List<int[]>> entry = cashbackMap.pollFirstEntry();
                for (int[] cashback : entry.getValue()) {
                    int acc = cashback[0];
                    int cash = cashback[1];
                    result[acc] += cash;
                }
            }

            // Check for invalid account
            if (holderId < 0 || holderId >= result.length) {
                return new int[] { -(reqIndex + 1) };
            }

            if (type.equals("deposit")) {
                result[holderId] += amount;

            } else if (type.equals("withdraw")) {
                if (result[holderId] < amount) {
                    return new int[] { -(reqIndex + 1) }; // Invalid withdrawal
                }

                result[holderId] -= amount;
                int cashbackAmount = (int)(amount * 0.02); // Cashback is 2% rounded down
                long cashbackTime = timestamp + 86400; // 24 hours = 86400 seconds

                // Queue the cashback
                cashbackMap.computeIfAbsent(cashbackTime, k -> new ArrayList<>())
                        .add(new int[] { holderId, cashbackAmount });
            }
        }

        return result;
    }

    // Sample test
    public static void main(String[] args) {
        int[] balances = {1000, 1500};
        String[] requests = {
                "withdraw 1613327630 2 480",
                "withdraw 1613327644 2 800",
                "withdraw 1614105244 1 100",
                "deposit 1614108844 2 200",
                "withdraw 1614108845 2 150"
        };

        System.out.println(Arrays.toString(solution(balances, requests))); // Output: [900, 295]
    }
}



