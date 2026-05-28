package re.edu.hackathon.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import re.edu.hackathon.dto.request.GamingGearsPatchDto;
import re.edu.hackathon.dto.request.GamingGearsRequestDto;
import re.edu.hackathon.dto.response.GamingGearResponseDto;
import re.edu.hackathon.service.GamingGearsService;

@RestController
@RequestMapping("/api/v1/gears")
@RequiredArgsConstructor
public class GamingGearsController {

    private final GamingGearsService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GamingGearResponseDto create(@Valid @RequestBody GamingGearsRequestDto request) {
        return service.create(request);
    }

    @GetMapping
    public Page<GamingGearResponseDto> getAll(
            @RequestParam(required = false) String search,
            @PageableDefault(size = 5, sort = "id", direction = Sort.Direction.DESC) Pageable pageable) {
        return service.getAll(search, pageable);
    }

    @PutMapping("/{id}")
    public GamingGearResponseDto update(@PathVariable Long id, @Valid @RequestBody GamingGearsRequestDto request) {
        return service.update(id, request);
    }

    @PatchMapping("/{id}")
    public GamingGearResponseDto patch(@PathVariable Long id, @Valid @RequestBody GamingGearsPatchDto request) {
        return service.patch(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}