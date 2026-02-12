package com.example.travel_api.service;

import com.example.travel_api.entity.Destination;
import com.example.travel_api.repository.DestinationRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class DestinationService {

    private final DestinationRepository destinationRepository;

    // 전체 조회
    @Cacheable(value="destinations")
    public List<Destination> getAllDestination() {
        log.info("전체 여행지 조회 - DB 조회");

        try {
            Thread.sleep(1000);
        } catch(InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return destinationRepository.findAll();
    }

    // single find
    @Cacheable(value = "destinations", key = "#id")
    public Destination getDestination(Long id) {
        log.info("destination: {}", id);

        try {
            Thread.sleep(1000);
        } catch(InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return destinationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("여행지를 찾을수 없습니다"));
    }

    @Transactional
    public Destination createDestination(Destination destination) {
        log.info("created destination: ", destination.getName());
        return destinationRepository.save(destination);
    }

    // edit destination
    @CachePut(value = "destinations", key = "#id")
    @Transactional
    public Destination updateDestination(Long id, Destination updateData) {
        log.info("여행지 수정 - ID: {}", id);
        Destination destination = getDestination(id);
        destination.setName(updateData.getName());
        destination.setCountry(updateData.getCountry());
        destination.setDescription(updateData.getDescription());
        destination.setRating(updateData.getRating());
        return destinationRepository.save(destination);
    }

    // 삭제
    @CacheEvict(value = "destinations", allEntries = true)
    @Transactional
    public void deleteDestination(Long id) {
        log.info("여행지 삭제 - ID: {}", id);
        destinationRepository.deleteById(id);
    }

    // 국가로 검색
    public List<Destination> getDestinationsByCountry(String country) {
        log.info("국가별 여행지 조회 - {}", country);
        return destinationRepository.findByCountry(country);
    }

    // 키워드 검색
    public List<Destination> searchDestinations(String keyword) {
        log.info("여행지 검색 - 키워드: {}", keyword);
        return destinationRepository.findByNameContaining(keyword);
    }

    // 평점 높은 순
    public List<Destination> getTopRatedDestinations() {
        log.info("평점 높은 여행지 조회");
        return destinationRepository.findAllOrderByRatingDesc();
    }
}

