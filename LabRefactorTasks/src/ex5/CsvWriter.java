package ex5;

public class CsvWriter {
    public void write(String[][] lines) {
        for (String[] row : lines) {
            System.out.println(formatRow(row));
        }
    }

    private String formatRow(String[] fields) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < fields.length; i++) {
            if (i > 0) {
                result.append(',');
            }
            result.append(formatField(fields[i]));
        }
        return result.toString();
    }

    private String formatField(String field) {
        if (!field.contains(",") && !field.contains("\"")) {
            return field;
        }
        return "\"" + field.replace("\"", "\"\"") + "\"";
    }
}
