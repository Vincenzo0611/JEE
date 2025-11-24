package org.example.entity.footballer;

import org.example.entity.footballer.dto.FootballerDto;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FootballerMapper {
    public static FootballerDto toDto(Footballer footballer) {
        if (footballer == null) return null;
        return FootballerDto.builder()
                .id(footballer.getId())
                .name(footballer.getName())
                .surname(footballer.getSurname())
                .age(footballer.getAge())
                .username(footballer.getOwner().getUsername())
                .build();
    }

    public static List<FootballerDto> toDtoList(List<Footballer> footballers) {
        return footballers.stream()
                .map(FootballerMapper::toDto)
                .collect(Collectors.toList());
    }
}
