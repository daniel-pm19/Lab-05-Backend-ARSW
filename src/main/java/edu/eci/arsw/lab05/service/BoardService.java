package edu.eci.arsw.lab05.service;

import edu.eci.arsw.lab05.dto.BoardState;
import edu.eci.arsw.lab05.dto.DrawPointRequest;
import edu.eci.arsw.lab05.dto.StrokePoint;
import edu.eci.arsw.lab05.dto.UserSession;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BoardService {

    private static final String[] COLORS = {
            "#e63946", "#1d3557", "#2a9d8f", "#f4a261", "#8338ec",
            "#ff006e", "#3a86ff", "#06d6a0", "#ef476f", "#118ab2"
    };

    private final ConcurrentHashMap<String, UserSession> sessions = new ConcurrentHashMap<>();
    private final List<StrokePoint> strokes = new ArrayList<>();
    private final AtomicInteger colorIndex = new AtomicInteger();
    private final AtomicLong pointId = new AtomicLong();
    private final AtomicLong version = new AtomicLong();

    public UserSession join() {
        String userId = "user-" + System.currentTimeMillis() + "-" + pointId.incrementAndGet();
        String color = COLORS[colorIndex.getAndIncrement() % COLORS.length];
        UserSession session = new UserSession(userId, color);
        sessions.put(userId, session);
        return session;
    }

    public synchronized StrokePoint addPoint(DrawPointRequest request) {
        UserSession session = requireSession(request.userId());
        StrokePoint strokePoint = new StrokePoint(
                pointId.incrementAndGet(),
                session.userId(),
                session.color(),
                request.x(),
                request.y(),
                request.radius()
        );
        strokes.add(strokePoint);
        version.incrementAndGet();
        return strokePoint;
    }

    public synchronized BoardState getState() {
        return new BoardState(version.get(), List.copyOf(strokes));
    }

    public synchronized BoardState clear(String userId) {
        requireSession(userId);
        strokes.clear();
        version.incrementAndGet();
        return getState();
    }

    private UserSession requireSession(String userId) {
        UserSession session = sessions.get(userId);
        if (session == null) {
            throw new IllegalArgumentException("Unknown user: " + userId);
        }
        return session;
    }
}
