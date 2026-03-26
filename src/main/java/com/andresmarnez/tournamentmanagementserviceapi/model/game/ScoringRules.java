package com.andresmarnez.tournamentmanagementserviceapi.model.game;

/**
 * CEDH Competitive Commander scoring rules.
 * A pod has exactly 4 players. Valid outcomes:
 *   - One winner (WIN) and three losers (LOSS)
 *   - All four players draw (DRAW)
 */
public final class ScoringRules {

    public static final int WIN_POINTS  = 5;
    public static final int DRAW_POINTS = 1;
    public static final int LOSS_POINTS = 0;

    public static final int POD_SIZE = 4;

    private ScoringRules() {}

    public static int pointsFor(GameOutcome outcome) {
        return switch (outcome) {
            case WIN  -> WIN_POINTS;
            case DRAW -> DRAW_POINTS;
            case LOSS -> LOSS_POINTS;
        };
    }
}
