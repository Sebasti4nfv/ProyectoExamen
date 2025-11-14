package com.smartbuild.app;

public class ProjectRiskAnalyzer {

    public String analyzeRisk(int delayDays, double extraCost) {
        if (delayDays > 10 || extraCost > 1000) {
            return "ALTO";
        }
        return "BAJISIMO";
    }
}