package re.edu.hackathon.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import re.edu.hackathon.dto.request.GamingGearsPatchDto;
import re.edu.hackathon.dto.request.GamingGearsRequestDto;
import re.edu.hackathon.dto.response.GamingGearResponseDto;

public interface GamingGearsService {
    GamingGearResponseDto create(GamingGearsRequestDto request);
    Page<GamingGearResponseDto> getAll(String search, Pageable pageable);
    GamingGearResponseDto update(Long id, GamingGearsRequestDto request);
    GamingGearResponseDto patch(Long id, GamingGearsPatchDto request);
    void delete(Long id);
}