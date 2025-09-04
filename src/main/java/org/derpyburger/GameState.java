package org.derpyburger;

public class GameState {

    public boolean pattySquashed = false;
    public String seasoning = "";
    public int[] flips = {0};
    public int[] pattySquashes = {0};
    public boolean hasBacon = false;
    public boolean sesameSeeds = false;
    public int sauceBlobs = 0;
    public int points = 0;
    public String failReason = "";

    public void reset() {
        pattySquashed = false;
        pattySquashes[0] = 0;
        seasoning = "";
        hasBacon = false;
        sesameSeeds = false;
        sauceBlobs = 0;
        flips[0] = 0;
        points = 0;
        failReason = "";
    }

    public int scorePercent(int points) {
        return (points*10);
    }
    }

