public class RabbitProblem {

    public int calculateRabbits(int totalMonths) {
        if (totalMonths == 0) return 0;
        if (totalMonths == 1) return 1;

        int currentMonth = 1;
        int previousMonth = 0;
        int rabbitPairs = 0;

        for (int month = 2; month <= totalMonths; month++) {
            rabbitPairs = currentMonth + previousMonth;
            previousMonth = currentMonth;
            currentMonth = rabbitPairs;
        }

        return rabbitPairs;
    }
}