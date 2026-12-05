package task3;

import java.util.Arrays;

public abstract class ArraySorter {
    private final int[] values;

    protected ArraySorter(int[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("Массив должен содержать хотя бы одно число.");
        }
        this.values = values.clone();
    }

    public abstract int[] sort();

    protected int[] copyValues() {
        return values.clone();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{values=" + Arrays.toString(values) + "}";
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        ArraySorter that = (ArraySorter) object;
        return Arrays.equals(values, that.values);
    }

    @Override
    public int hashCode() {
        return 31 * getClass().hashCode() + Arrays.hashCode(values);
    }
}
