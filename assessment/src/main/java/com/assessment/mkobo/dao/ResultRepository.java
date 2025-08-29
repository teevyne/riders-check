package com.assessment.mkobo.dao;

import com.assessment.mkobo.model.Race;
import com.assessment.mkobo.model.Result;
import com.assessment.mkobo.model.Rider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResultRepository extends JpaRepository<Result, Long> {
    List<Result> findByRace(Race race);
    List<Result> findByRaceAndStatus(Race race, String status);
    List<Result> findByRider(Rider rider);

    // Top 3 fastest riders by race (status must be FINISHED)
    @Query("SELECT r FROM Result r WHERE r.race = :race AND r.status = 'FINISHED' ORDER BY r.timeSeconds ASC")
    List<Result> findTop3ByRace(Race race);

    // Riders who did not finish a race
    @Query("SELECT r FROM Result r WHERE r.race = :race AND r.status <> 'FINISHED'")
    List<Result> findDidNotFinishByRace(Race race);

    // Riders who participated in a race
    @Query("SELECT r.rider FROM Result r WHERE r.race = :race")
    List<Rider> findRidersByRace(Race race);
}
