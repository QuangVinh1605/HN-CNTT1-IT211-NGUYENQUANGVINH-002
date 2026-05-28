package re.edu.hackathon.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import re.edu.hackathon.dto.request.GamingGearsPatchDto;
import re.edu.hackathon.dto.request.GamingGearsRequestDto;
import re.edu.hackathon.dto.response.GamingGearResponseDto;
import re.edu.hackathon.entity.GamingGears;
import re.edu.hackathon.exception.ResourceNotFoundException;
import re.edu.hackathon.repository.GamingGearsRepository;
import re.edu.hackathon.service.GamingGearsService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GamingGearsServiceImpl implements GamingGearsService {

    private final GamingGearsRepository repository;

    private GamingGearResponseDto convertToDto(GamingGears gear) {
        GamingGearResponseDto dto = new GamingGearResponseDto();
        dto.setId(gear.getId());
        dto.setProductName(gear.getProductName());
        dto.setSerialCode(gear.getSerialCode());
        dto.setPrice(gear.getPrice());
        dto.setType(gear.getType());
        return dto;
    }

    @Override
    @Transactional
    public GamingGearResponseDto create(GamingGearsRequestDto request) {
        GamingGears gear = new GamingGears();
        gear.setProductName(request.getProductName());
        gear.setSerialCode(request.getSerialCode());
        gear.setPrice(request.getPrice());
        gear.setType(request.getType());
        gear.setIsDeleted(false);
        return convertToDto(repository.save(gear));
    }

    @Override
    public Page<GamingGearResponseDto> getAll(String search, Pageable pageable) {
        List<GamingGears> all = repository.findAll();

        var stream = all.stream().filter(g -> !g.getIsDeleted());

        if (search != null && !search.trim().isEmpty()) {
            String lower = search.toLowerCase();
            stream = stream.filter(g ->
                    g.getProductName().toLowerCase().contains(lower) ||
                            g.getSerialCode().toLowerCase().contains(lower)
            );
        }

        List<GamingGears> filtered = stream.collect(Collectors.toList());

        int start = (int) pageable.getOffset();
        int end = Math.min(start + pageable.getPageSize(), filtered.size());
        List<GamingGears> pageContent = filtered.subList(start, end);

        return new PageImpl<>(
                pageContent.stream().map(this::convertToDto).collect(Collectors.toList()),
                pageable,
                filtered.size()
        );
    }

    @Override
    @Transactional
    public GamingGearResponseDto update(Long id, GamingGearsRequestDto request) {
        GamingGears gear = repository.findById(id)
                .filter(g -> !g.getIsDeleted())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy GamingGear với id:" + id));
        gear.setProductName(request.getProductName());
        gear.setSerialCode(request.getSerialCode());
        gear.setPrice(request.getPrice());
        gear.setType(request.getType());
        return convertToDto(repository.save(gear));
    }

    @Override
    @Transactional
    public GamingGearResponseDto patch(Long id, GamingGearsPatchDto request) {
        GamingGears gear = repository.findById(id)
                .filter(g -> !g.getIsDeleted())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy GamingGear với id:" + id));
        if (request.getProductName() != null) gear.setProductName(request.getProductName());
        if (request.getSerialCode() != null) gear.setSerialCode(request.getSerialCode());
        if (request.getPrice() != null) gear.setPrice(request.getPrice());
        if (request.getType() != null) gear.setType(request.getType());
        return convertToDto(repository.save(gear));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        GamingGears gear = repository.findById(id)
                .filter(g -> !g.getIsDeleted())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy GamingGear với id:" + id));
        gear.setIsDeleted(true);
        repository.save(gear);
    }
}