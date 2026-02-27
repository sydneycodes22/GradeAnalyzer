package GradeAnalyzer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GradeAnalyzer {
    private List<Double> grades = new ArrayList<>();

    public void loadFile(Path path) throws IOException {
        String all = new String(Files.readAllBytes(path));

        this.grades = Arrays.stream(all.split("[,\\s]+")) // split by comma or whitespace
                .filter(s -> !s.trim().isEmpty())
                .map(Double::parseDouble)
                .collect(Collectors.toList());
    }

    public List<Double> getGrades() {
        return Collections.unmodifiableList(grades);
    }

    public double getMean() {
        return grades.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
    }

    public double getStandardDeviation() {
        double mean = getMean();
        return Math.sqrt(grades.stream()
                .mapToDouble(g -> Math.pow(g - mean, 2))
                .average()
                .orElse(0.0));
    }

    public String getLetterGrade(double es) {
        double m = getMean();
        double s = getStandardDeviation();
        if (Double.isNaN(m) || Double.isNaN(s)) return "?";

        if (es > m + 1.5 * s) return "A";
        if (es > m + 0.5 * s && es < m + 1.5 * s) return "B";
        if (es > m - 0.5 * s && es < m + 0.5 * s) return "C";
        if (es > m - 1.5 * s && es < m - 0.5 * s) return "D";
        return "F";
    }

    public Map<String, Long> getDistribution() {
        return grades.stream()
                .map(this::getLetterGrade)
                .collect(Collectors.groupingBy(x -> x, Collectors.counting()));
    }
}
