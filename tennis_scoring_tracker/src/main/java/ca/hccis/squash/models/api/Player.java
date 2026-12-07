package ca.hccis.squash.models.api;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class Player {

    private int id;
    private String name;
    private String birthday;
    private String country;
    private String hand;
    private int ranking;
    private int rankingPoints;
    private String tour;
    private DataCompleteness dataCompleteness;
    private Integer archivePlayerId;
    private String backhand;
    private Integer itfRanking;
    private boolean isDoublesTeam;
    private String profileRestatedAt;
    private int profileVersion;
    private String rankingCheckedAt;

    public Integer getArchivePlayerId() {
        return archivePlayerId;
    }

    public void setArchivePlayerId(Integer archivePlayerId) {
        this.archivePlayerId = archivePlayerId;
    }

    public String getBackhand() {
        return backhand;
    }

    public void setBackhand(String backhand) {
        this.backhand = backhand;
    }

    public Integer getItfRanking() {
        return itfRanking;
    }

    public void setItfRanking(Integer itfRanking) {
        this.itfRanking = itfRanking;
    }

    public boolean isDoublesTeam() {
        return isDoublesTeam;
    }

    public void setDoublesTeam(boolean doublesTeam) {
        isDoublesTeam = doublesTeam;
    }

    public String getProfileRestatedAt() {
        return profileRestatedAt;
    }

    public void setProfileRestatedAt(String profileRestatedAt) {
        this.profileRestatedAt = profileRestatedAt;
    }

    public int getProfileVersion() {
        return profileVersion;
    }

    public void setProfileVersion(int profileVersion) {
        this.profileVersion = profileVersion;
    }

    public String getRankingCheckedAt() {
        return rankingCheckedAt;
    }

    public void setRankingCheckedAt(String rankingCheckedAt) {
        this.rankingCheckedAt = rankingCheckedAt;
    }

    public String getRankingMovement() {
        return rankingMovement;
    }

    public void setRankingMovement(String rankingMovement) {
        this.rankingMovement = rankingMovement;
    }

    public String getRankingStatus() {
        return rankingStatus;
    }

    public void setRankingStatus(String rankingStatus) {
        this.rankingStatus = rankingStatus;
    }

    private String rankingMovement;
    private String rankingStatus;



    public DataCompleteness getDataCompleteness() {
        return dataCompleteness;
    }

    public void setData_completeness(DataCompleteness data_completeness) {
        this.dataCompleteness = data_completeness;
    }

    public String getTour() {
        return tour;
    }

    public void setTour(String tour) {
        this.tour = tour;
    }

    public int getRankingPoints() {
        return rankingPoints;
    }

    public void setRankingPoints(int ranking_points) {
        this.rankingPoints = ranking_points;
    }

    public int getRanking() {
        return ranking;
    }

    public void setRanking(int ranking) {
        this.ranking = ranking;
    }

    public String getHand() {
        return hand;
    }

    public void setHand(String hand) {
        this.hand = hand;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getBirthday() {
        return birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}