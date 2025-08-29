package com.assessment.mkobo.service;

import com.assessment.mkobo.dao.RaceRepository;
import com.assessment.mkobo.dao.RiderRepository;
import com.assessment.mkobo.model.Race;
import com.assessment.mkobo.model.Rider;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RaceAnalyticsServiceImplTest {

    @Mock
    private RaceRepository raceRepository;

    @Mock
    private RiderRepository riderRepository;

    @InjectMocks
    private RaceAnalyticsServiceImpl raceService;

    private Rider rider;
    private Race race;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        race = new Race();
        race.setId(1L);
        race.setLocation("Lagos");
        race.setStartTime(LocalDateTime.now());

        MockitoAnnotations.openMocks(this);
        rider = new Rider();
        rider.setId(1L);
        rider.setFirstName("Tolulope");
        rider.setFirstName("Ji");
        rider.setId(100L);
    }

    @Test
    void testGetRaceById() {
        when(raceRepository.findById(1L)).thenReturn(Optional.of(race));

        Optional<Race> result = raceService.getRaceById(1L);

        assertNotNull(result);
        assertEquals("Lagos", result.get().getLocation());
        verify(raceRepository, times(1)).findById(1L);
    }

    @Test
    void testGetAllRaces() {
        when(raceRepository.findAll()).thenReturn(Arrays.asList(race));

        List<Race> result = raceService.getAllRaces();

        assertEquals(1, result.size());
        verify(raceRepository, times(1)).findAll();
    }

    @Test
    void testSaveRace() {
        when(raceRepository.save(race)).thenReturn(race);

        Race result = raceService.saveRace(race);

        assertNotNull(result);
        assertEquals("Lagos", result.getLocation());
        verify(raceRepository, times(1)).save(race);
    }

    @Test
    void testGetRiderById() {
        when(riderRepository.findById(1L)).thenReturn(Optional.of(rider));

        Optional<Rider> result = riderRepository.findById(1L);

        assertNotNull(result);
        assertEquals("Tolulope", result.get().getFirstName());
        verify(riderRepository, times(1)).findById(1L);
    }

    @Test
    void testGetAllRiders() {
        when(riderRepository.findAll()).thenReturn(Arrays.asList(rider));

        List<Rider> result = riderRepository.findAll();

        assertEquals(1, result.size());
        verify(riderRepository, times(1)).findAll();
    }

    @Test
    void testSaveRider() {
        when(riderRepository.save(rider)).thenReturn(rider);

        Rider result = riderRepository.save(rider);

        assertEquals("Tolulope", result.getFirstName());
        verify(riderRepository, times(1)).save(rider);
    }
}
