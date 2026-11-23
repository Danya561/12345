package lab6_1;

public class SearchNum {
    private final int[] numbers;

    public SearchNum(int[] numbers) {
        this.numbers = numbers;
    }



    private int findPlace(int query) {
        int left = 0;
        int right = numbers.length;
        while (left < right) {
            int middle = left + (right - left) / 2;
            if (numbers[middle] < query) {
                left = middle + 1;
            } else {
                right = middle;
            }
        }
        return left;
    }

    public int findClosest(int query) {
        int place = findPlace(query);
        if (place == 0) {
            return numbers[0];
        }
        if (place == numbers.length) {
            return numbers[numbers.length - 1];
        }
        long diffLeft = (long) query - numbers[place - 1];
        long diffRight = (long) numbers[place] - query;
        if (diffLeft <= diffRight) {
            return numbers[place - 1];
        }
        return numbers[place];
    }
}