package com.example.dto;

import dev.langchain4j.model.output.structured.Description;

import java.util.List;

public record StudyPlan(
        @Description("Title of the study plan")
        String planTitle,
        @Description("Number of days in the study plan")
        Integer numberOfDays,
        Integer hoursPerDay,
        List<DayPlan> dayPlan
) {
}
