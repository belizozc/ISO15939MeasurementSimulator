public class ScoreCalculator {

    public static double calculateMetricScore(Metric metric) {
        double min = metric.getMinValue();
        double max = metric.getMaxValue();
        double value = metric.getValue();

        double score;

        if (metric.getDirection().equalsIgnoreCase("Higher")) {
            score = 1 + ((value - min) / (max - min)) * 4;
        } else {
            score = 5 - ((value - min) / (max - min)) * 4;
        }

        if (score < 1) {
            score = 1;
        }

        if (score > 5) {
            score = 5;
        }

        return Math.round(score * 2.0) / 2.0;
    }

    public static double calculateDimensionScore(Dimension dimension) {
        double totalWeightedScore = 0;
        double totalCoefficient = 0;

        for (Metric metric : dimension.getMetrics()) {
            double metricScore = calculateMetricScore(metric);
            totalWeightedScore += metricScore * metric.getCoefficient();
            totalCoefficient += metric.getCoefficient();
        }

        if (totalCoefficient == 0) {
            return 0;
        }

        return Math.round((totalWeightedScore / totalCoefficient) * 10.0) / 10.0;
    }

    public static String getQualityLabel(double score) {
        if (score >= 4.5) {
            return "Excellent";
        } else if (score >= 3.5) {
            return "Good";
        } else if (score >= 2.5) {
            return "Needs Improvement";
        } else {
            return "Poor";
        }
    }
}