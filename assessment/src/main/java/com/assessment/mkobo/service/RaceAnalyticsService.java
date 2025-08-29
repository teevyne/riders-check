package com.assessment.mkobo.service;

import com.assessment.mkobo.model.Race;
import com.assessment.mkobo.model.Result;
import com.assessment.mkobo.model.Rider;

import java.util.List;
import java.util.Optional;

public interface RaceAnalyticsService {
    Race saveRace(Race race);

    Optional<Race> getRaceById(Long id);

    List<Race> getAllRaces();

    List<Result> getTop3FastestRiders(Long raceId);

    List<Rider> getRidersDidNotFinish(Long raceId);

    List<Rider> getRidersNotInRace(Long raceId);

    String getWeatherForRace(Long raceId);
}
