package com.puzzle.game.components;

import com.puzzle.game.components.Grid;
import java.util.Comparator;

public class Heuristics implements Comparator<Grid> {

    private Grid endState;
    private int heuristic;
    private String algorithm;

    public Heuristics(int h, String algorithm, Grid endState) {
        this.endState = endState;
        this.algorithm = algorithm;
        this.heuristic = h;
    }

    @Override
    public int compare(Grid s1, Grid s2) {
        double destimate1;
        double destimate2;

        if (algorithm.equals("bf")) {
            destimate1 = 0;
            destimate2 = 0;
            if (heuristic == 0) { // for Euclidian distance
                for (int stY = 0; stY < endState.getWidth(); stY++) {
                    for (int stX = 0; stX < endState.getHeight(); stX++) {
                        int value1 = s1.getGrid()[stY][stX];
                        int value2 = s2.getGrid()[stY][stX];
                        for (int enY = 0; enY < endState.getWidth(); enY++) {
                            for (int enX = 0; enX < endState.getHeight(); enX++) {
                                if (value1 != 0 && value1 == endState.getGrid()[enY][enX]) {
                                    destimate1 = destimate1
                                            + Math.sqrt(Math.pow(stX - enX, 2) + Math.pow(stY - enY, 2));
                                }
                                if (value2 != 0 && value2 == endState.getGrid()[enY][enX]) {
                                    destimate2 = destimate2
                                            + Math.sqrt(Math.pow(stX - enX, 2) + Math.pow(stY - enY, 2));
                                }
                            }
                        }
                    }
                }
            } else if (heuristic == 1) { // for Manhattan distance
                for (int stY = 0; stY < endState.getWidth(); stY++) {
                    for (int stX = 0; stX < endState.getHeight(); stX++) {
                        int value1 = s1.getGrid()[stY][stX];
                        int value2 = s2.getGrid()[stY][stX];
                        for (int enY = 0; enY < endState.getWidth(); enY++) {
                            for (int enX = 0; enX < endState.getHeight(); enX++) {
                                if (value1 != 0 && value1 == endState.getGrid()[enY][enX]) {
                                    destimate1 = destimate1 + Math.abs(stX - enX) + Math.abs(stY - enY);
                                }
                                if (value2 != 0 && value2 == endState.getGrid()[enY][enX]) {
                                    destimate2 = destimate2 + Math.abs(stX - enX) + Math.abs(stY - enY);
                                }
                            }
                        }
                    }
                }
            } else {
                throw new IllegalArgumentException("Invalid heuristic distance.");
            }
        } else if (algorithm.equals("astar") || algorithm.equals("sma")) {
            if (heuristic == 0) { // for Euclidian distance
                destimate1 = s1.getParent().getDistance(); // get distance from start node to parent
                destimate2 = s2.getParent().getDistance(); // get distance from start node to parent

                // calculate euclidian distance from parent to current
                for (int stY = 0; stY < endState.getWidth(); stY++) {
                    for (int stX = 0; stX < endState.getHeight(); stX++) {
                        int value1 = s1.getGrid()[stY][stX];
                        int value2 = s2.getGrid()[stY][stX];
                        for (int enY = 0; enY < endState.getWidth(); enY++) {
                            for (int enX = 0; enX < endState.getHeight(); enX++) {
                                if (value1 != 0 && value1 == s1.getParent().getGrid()[enY][enX]) {
                                    destimate1 += Math.sqrt(Math.pow(stX - enX, 2) + Math.pow(stY - enY, 2));
                                }
                                if (value2 != 0 && value2 == s2.getParent().getGrid()[enY][enX]) {
                                    destimate2 += Math.sqrt(Math.pow(stX - enX, 2) + Math.pow(stY - enY, 2));
                                }
                            }
                        }
                    }
                }
                // update distance for current
                s1.setDistance(destimate1);
                s2.setDistance(destimate2);
            } else if (heuristic == 1) { // for Manhattan distance
                destimate1 = s1.getParent().getDistance(); // get distance from start node to parent
                destimate2 = s2.getParent().getDistance(); // get distance from start node to parent

                // calculate manhattan distance from parent to current
                for (int stY = 0; stY < endState.getWidth(); stY++) {
                    for (int stX = 0; stX < endState.getHeight(); stX++) {
                        int value1 = s1.getGrid()[stY][stX];
                        int value2 = s2.getGrid()[stY][stX];
                        for (int enY = 0; enY < endState.getWidth(); enY++) {
                            for (int enX = 0; enX < endState.getHeight(); enX++) {
                                if (value1 != 0 && value1 == s1.getParent().getGrid()[enY][enX]) {
                                    destimate1 += Math.abs(stX - enX) + Math.abs(stY - enY);
                                }
                                if (value2 != 0 && value2 == s2.getParent().getGrid()[enY][enX]) {
                                    destimate2 += Math.abs(stX - enX) + Math.abs(stY - enY);
                                }
                            }
                        }
                    }
                }
                // update distance for current
                s1.setDistance(destimate1);
                s2.setDistance(destimate2);
            } else {
                throw new IllegalArgumentException("Invalid heuristic distance.");
            }

        } else {
            throw new IllegalArgumentException("Unsupported algorithm: " + algorithm);
        }

        return Double.compare(destimate1, destimate2);
    }
}
