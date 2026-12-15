package ex1;

public class Matcher {
    public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {
        clipValues(actual, clipLimit);
        if (expected.length != actual.length) {
            return false;
        }
        return allValuesClose(expected, actual, delta);
    }

    private void clipValues(int[] values, int limit) {
        for (int i = 0; i < values.length; i++) {
            values[i] = Math.min(values[i], limit);
        }
    }

    private boolean allValuesClose(int[] expected, int[] actual, int delta) {
        for (int i = 0; i < expected.length; i++) {
            if (Math.abs(expected[i] - actual[i]) > delta) {
                return false;
            }
        }
        return true;
    }
}
