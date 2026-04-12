package edu.eci.arsw.lab05.dto;

import java.util.List;

public record BoardState(long version, List<StrokePoint> strokes) {
}
