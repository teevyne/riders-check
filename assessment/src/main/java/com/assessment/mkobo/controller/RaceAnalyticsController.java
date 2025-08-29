package com.assessment.mkobo.controller;

import com.assessment.mkobo.model.Result;
import com.assessment.mkobo.model.Rider;
import com.assessment.mkobo.service.RaceAnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/races")
@RequiredArgsConstructor
public class RaceAnalyticsController {

    private final RaceAnalyticsService raceAnalyticsService;

    @GetMapping("/{raceId}/top3")
    public List<Result> getTop3Fastest(@PathVariable Long raceId) {
        return raceAnalyticsService.getTop3FastestRiders(raceId);
    }

    @GetMapping("/{raceId}/dnf")
    public List<Rider> getRidersDidNotFinish(@PathVariable Long raceId) {
        return raceAnalyticsService.getRidersDidNotFinish(raceId);
    }

    @GetMapping("/{raceId}/not-participated")
    public List<Rider> getRidersNotInRace(@PathVariable Long raceId) {
        return raceAnalyticsService.getRidersNotInRace(raceId);
    }

    @GetMapping("/{raceId}/weather")
    public String getWeather(@PathVariable Long raceId) {
        return raceAnalyticsService.getWeatherForRace(raceId);
    }
}
