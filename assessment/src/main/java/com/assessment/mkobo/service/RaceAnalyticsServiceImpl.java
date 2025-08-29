package com.assessment.mkobo.service;

import com.assessment.mkobo.dao.RaceRepository;
import com.assessment.mkobo.dao.ResultRepository;
import com.assessment.mkobo.dao.RiderRepository;
import com.assessment.mkobo.model.Race;
import com.assessment.mkobo.model.Result;
import com.assessment.mkobo.model.Rider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RaceAnalyticsServiceImpl implements RaceAnalyticsService {

    private final ResultRepository resultRepository;
    private final RiderRepository riderRepository;
    private final RaceRepository raceRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public Race saveRace(Race race) {
        return raceRepository.save(race);
    }

    @Override
    public Optional<Race> getRaceById(Long id) {
        return raceRepository.findById(id);
    }

    @Override
    public List<Race> getAllRaces() {
        return raceRepository.findAll();
    }

    @Override
    public List<Result> getTop3FastestRiders(Long raceId) {
        Race race = raceRepository.findById(raceId)
                .orElseThrow(() -> new RuntimeException("Race not found"));
        return resultRepository.findTop3ByRace(race).stream()
                .limit(3) // safeguard in case query returns more
                .collect(Collectors.toList());
    }

    @Override
    public List<Rider> getRidersDidNotFinish(Long raceId) {
        Race race = raceRepository.findById(raceId)
                .orElseThrow(() -> new RuntimeException("Race not found"));
        return resultRepository.findDidNotFinishByRace(race).stream()
                .map(Result::getRider)
                .collect(Collectors.toList());
    }

    @Override
    public List<Rider> getRidersNotInRace(Long raceId) {
        Race race = raceRepository.findById(raceId)
                .orElseThrow(() -> new RuntimeException("Race not found"));

        List<Rider> allRiders = riderRepository.findAll();
        List<Rider> participated = resultRepository.findRidersByRace(race);

        return allRiders.stream()
                .filter(r -> !participated.contains(r))
                .collect(Collectors.toList());
    }

    @Override
    public String getWeatherForRace(Long raceId) {
        Race race = raceRepository.findById(raceId)
                .orElseThrow(() -> new RuntimeException("Race not found"));

        String apiKey = "YOUR_OPENWEATHER_API_KEY"; // <-- put in config
        String url = String.format(
                "https://api.openweathermap.org/data/2.5/weather?lat=%f&lon=%f&appid=%s&units=metric",
                race.getLatitude(), race.getLongitude(), apiKey
        );

        return restTemplate.getForObject(url, String.class);
    }
}
