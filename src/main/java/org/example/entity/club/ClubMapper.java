package org.example.entity.club;

import org.example.entity.club.dto.ClubDto;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ClubMapper {
    public static ClubDto toDto(Club club) {
        if (club == null) return null;
        return ClubDto.builder()
                .id(club.getId())
                .name(club.getName())
                .league(club.getLeague())
                .build();
    }

    public static List<ClubDto> toDtoList(List<Club> clubs) {
        return clubs.stream()
                .map(ClubMapper::toDto)
                .collect(Collectors.toList());
    }
}
