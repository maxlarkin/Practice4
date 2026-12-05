package task3;

import java.util.Arrays;

public class SelectionSorter extends ArraySorter {
    private final boolean ascending;

    public SelectionSorter(int[] values, boolean ascending) {
        super(values);
        this.ascending = ascending;
    }

    @Override
    public int[] sort() {
        int[] result = copyValues();
        for (int start = 0; start < result.length - 1; start++) {
            int selected = start;
            for (int i = start + 1; i < result.length; i++) {
                boolean better = ascending
                        ? result[i] < result[selected]
                        : result[i] > result[selected];
                if (better) {
                    selected = i;
                }
            }
            int temporary = result[start];
            result[start] = result[selected];
            result[selected] = temporary;
        }
        return result;
    }

    @Override
    public String toString() {
        return "SelectionSorter{values=" + Arrays.toString(copyValues())
                + ", ascending=" + ascending + "}";
    }

    @Override
    public boolean equals(Object object) {
        return super.equals(object) && ascending == ((SelectionSorter) object).ascending;
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + Boolean.hashCode(ascending);
    }
}
