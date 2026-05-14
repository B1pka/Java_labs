package lab3;

/**
 * Пользовательское исключение для контроля принадлежности элемента массива интервалу.
 */
public class IntervalException extends Exception {
    private final int index;
    private final double value;
    private final double min;
    private final double max;

    public IntervalException(int index, double value, double min, double max) {
        super("Элемент массива с индексом " + index + " равен " + value
                + " и не принадлежит интервалу [" + min + "; " + max + "]");
        this.index = index;
        this.value = value;
        this.min = min;
        this.max = max;
    }

    public int getIndex() {
        return index;
    }

    public double getValue() {
        return value;
    }

    public double getMin() {
        return min;
    }

    public double getMax() {
        return max;
    }
}
