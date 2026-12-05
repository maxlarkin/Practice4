package task3;

import java.util.Arrays;

public class BubbleSorter extends ArraySorter {
    private final boolean ascending;

    public BubbleSorter(int[] values, boolean ascending) {
        super(values);
        this.ascending = ascending;
    }

    @Override
    public int[] sort() {
        int[] result = copyValues();
        for (int end = result.length - 1; end > 0; end--) {
            boolean swapped = false;
            for (int i = 0; i < end; i++) {
                boolean outOfOrder = ascending
                        ? result[i] > result[i + 1]
                        : result[i] < result[i + 1];
                if (outOfOrder) {
                    int temporary = result[i];
                    result[i] = result[i + 1];
                    result[i + 1] = temporary;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        return result;
    }

    @Override
    public String toString() {
        return "BubbleSorter{values=" + Arrays.toString(copyValues())
                + ", ascending=" + ascending + "}";
    }

    @Override
    public boolean equals(Object object) {
        return super.equals(object) && ascending == ((BubbleSorter) object).ascending;
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + Boolean.hashCode(ascending);
    }
}
