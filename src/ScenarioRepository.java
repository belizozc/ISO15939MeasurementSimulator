import java.util.ArrayList;
import java.util.HashMap;

public class ScenarioRepository {

    private HashMap<String, ArrayList<Scenario>> scenarioMap;

    public ScenarioRepository() {
        scenarioMap = new HashMap<>();
        createScenarios();
    }

    private void createScenarios() {
        ArrayList<Scenario> educationScenarios = new ArrayList<>();

        Scenario scenarioC = new Scenario("Education", "Scenario C - Team Alpha");

        Dimension usability = new Dimension("Usability", 25);
        usability.addMetric(new Metric("SUS score", 50, "Higher", 0, 100, "points", 89));
        usability.addMetric(new Metric("Onboarding time", 50, "Lower", 0, 60, "min", 5));

        Dimension performance = new Dimension("Performance Efficiency", 20);
        performance.addMetric(new Metric("Video start time", 50, "Lower", 0, 15, "sec", 4));
        performance.addMetric(new Metric("Concurrent exams", 50, "Higher", 0, 600, "users", 480));

        Dimension accessibility = new Dimension("Accessibility", 20);
        accessibility.addMetric(new Metric("WCAG compliance", 50, "Higher", 0, 100, "%", 78));
        accessibility.addMetric(new Metric("Screen reader score", 50, "Higher", 0, 100, "%", 74));

        Dimension reliability = new Dimension("Reliability", 20);
        reliability.addMetric(new Metric("Uptime", 50, "Higher", 95, 100, "%", 98));
        reliability.addMetric(new Metric("MTTR", 50, "Lower", 0, 120, "min", 50));

        Dimension functional = new Dimension("Functional Suitability", 15);
        functional.addMetric(new Metric("Feature completion", 50, "Higher", 0, 100, "%", 82));
        functional.addMetric(new Metric("Assignment submit rate", 50, "Higher", 0, 100, "%", 88));

        scenarioC.addDimension(usability);
        scenarioC.addDimension(performance);
        scenarioC.addDimension(accessibility);
        scenarioC.addDimension(reliability);
        scenarioC.addDimension(functional);

        Scenario scenarioD = new Scenario("Education", "Scenario D - Team Beta");

        Dimension usabilityD = new Dimension("Usability", 25);
        usabilityD.addMetric(new Metric("SUS score", 50, "Higher", 0, 100, "points", 65));
        usabilityD.addMetric(new Metric("Onboarding time", 50, "Lower", 0, 60, "min", 35));

        Dimension performanceD = new Dimension("Performance Efficiency", 20);
        performanceD.addMetric(new Metric("Video start time", 50, "Lower", 0, 15, "sec", 8));
        performanceD.addMetric(new Metric("Concurrent exams", 50, "Higher", 0, 600, "users", 350));

        Dimension reliabilityD = new Dimension("Reliability", 30);
        reliabilityD.addMetric(new Metric("Uptime", 50, "Higher", 95, 100, "%", 97));
        reliabilityD.addMetric(new Metric("MTTR", 50, "Lower", 0, 120, "min", 75));

        scenarioD.addDimension(usabilityD);
        scenarioD.addDimension(performanceD);
        scenarioD.addDimension(reliabilityD);

        educationScenarios.add(scenarioC);
        educationScenarios.add(scenarioD);

        ArrayList<Scenario> healthScenarios = new ArrayList<>();

        Scenario scenarioA = new Scenario("Health", "Scenario A - Hospital Portal");

        Dimension security = new Dimension("Security", 30);
        security.addMetric(new Metric("Access control score", 50, "Higher", 0, 100, "%", 92));
        security.addMetric(new Metric("Incident count", 50, "Lower", 0, 20, "incidents", 4));

        Dimension reliabilityH = new Dimension("Reliability", 25);
        reliabilityH.addMetric(new Metric("System uptime", 50, "Higher", 95, 100, "%", 99));
        reliabilityH.addMetric(new Metric("Recovery time", 50, "Lower", 0, 120, "min", 25));

        Dimension usabilityH = new Dimension("Usability", 20);
        usabilityH.addMetric(new Metric("Patient satisfaction", 50, "Higher", 0, 100, "%", 85));
        usabilityH.addMetric(new Metric("Appointment time", 50, "Lower", 0, 30, "min", 12));

        scenarioA.addDimension(security);
        scenarioA.addDimension(reliabilityH);
        scenarioA.addDimension(usabilityH);

        Scenario scenarioB = new Scenario("Health", "Scenario B - Clinic System");

        Dimension efficiency = new Dimension("Efficiency", 30);
        efficiency.addMetric(new Metric("Average response time", 50, "Lower", 0, 10, "sec", 6));
        efficiency.addMetric(new Metric("Daily processed records", 50, "Higher", 0, 1000, "records", 620));

        Dimension maintainability = new Dimension("Maintainability", 25);
        maintainability.addMetric(new Metric("Code quality score", 50, "Higher", 0, 100, "%", 70));
        maintainability.addMetric(new Metric("Bug count", 50, "Lower", 0, 50, "bugs", 18));

        Dimension satisfaction = new Dimension("User Satisfaction", 20);
        satisfaction.addMetric(new Metric("Doctor satisfaction", 50, "Higher", 0, 100, "%", 76));
        satisfaction.addMetric(new Metric("Patient complaints", 50, "Lower", 0, 100, "complaints", 35));

        scenarioB.addDimension(efficiency);
        scenarioB.addDimension(maintainability);
        scenarioB.addDimension(satisfaction);

        healthScenarios.add(scenarioA);
        healthScenarios.add(scenarioB);

        scenarioMap.put("Education", educationScenarios);
        scenarioMap.put("Health", healthScenarios);
    }

    public ArrayList<Scenario> getScenariosByMode(String mode) {
        return scenarioMap.get(mode);
    }
}