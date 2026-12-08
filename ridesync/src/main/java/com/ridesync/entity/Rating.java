package com.ridesync.entity;

public class Rating {
    private int ratingId;
    private int tripId;
    private int stars;
    private String comment;
    public Rating() {}
    public Rating(int ratingId, int tripId, int stars, String comment) {
        this.ratingId = ratingId; this.tripId = tripId; setStars(stars); this.comment = comment;
    }
    public int getRatingId() { return ratingId; }
    public void setRatingId(int ratingId) { this.ratingId = ratingId; }
    public int getTripId() { return tripId; }
    public void setTripId(int tripId) { this.tripId = tripId; }
    public int getStars() { return stars; }
    public void setStars(int stars) {
        if (stars < 1 || stars > 5) throw new IllegalArgumentException("Stars must be between 1 and 5.");
        this.stars = stars;
    }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    @Override public String toString() { return "Rating{id=" + ratingId + ", tripId=" + tripId + ", stars=" + stars + "}"; }
}
