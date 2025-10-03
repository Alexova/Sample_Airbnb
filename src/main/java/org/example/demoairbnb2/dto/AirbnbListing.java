package org.example.demoairbnb2.dto;

public class AirbnbListing {

    public enum Fields {
        ID("id"),
        OBJECT_ID("_id"),
        LISTING_URL("listingUrl"),
        NAME("name"),
        SUMMARY("summary"),
        SPACE("space"),
        DESCRIPTION("description"),
        NEIGHBORHOOD_OVERVIEW("neighborhoodOverview"),
        NOTES("notes"),
        TRANSIT("transit"),
        ACCESS("access"),
        INTERACTION("interaction"),
        HOUSE_RULES("houseRules"),
        PROPERTY_TYPE("propertyType"),
        ROOM_TYPE("roomType"),
        BED_TYPE("bedType"),
        MINIMUM_NIGHTS("minimumNights"),
        MAXIMUM_NIGHTS("maximumNights"),
        CANCELLATION_POLICY("cancellationPolicy"),
        LAST_SCRAPED("lastScraped"),
        CALENDAR_LAST_SCRAPED("calendarLastScraped"),
        FIRST_REVIEW("firstReview"),
        LAST_REVIEW("lastReview"),
        ACCOMMODATES("accommodates"),
        BEDROOMS("bedrooms"),
        BEDS("beds");

        private final String field;

        Fields(String field) {
            this.field = field;
        }

        public String getField() {
            return field;
        }
    }

    private String id;
    private String listingUrl;
    private String name;
    private String summary;
    private String space;
    private String description;
    private String neighborhoodOverview;
    private String notes;
    private String transit;
    private String access;
    private String interaction;
    private String houseRules;
    private String propertyType;
    private String roomType;
    private String bedType;
    private int minimumNights;
    private int maximumNights;
    private String cancellationPolicy;
    private String lastScraped;
    private String calendarLastScraped;
    private String firstReview;
    private String lastReview;
    private int accommodates;
    private int bedrooms;
    private int beds;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getListingUrl() {
        return listingUrl;
    }

    public void setListingUrl(String listingUrl) {
        this.listingUrl = listingUrl;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getSpace() {
        return space;
    }

    public void setSpace(String space) {
        this.space = space;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getNeighborhoodOverview() {
        return neighborhoodOverview;
    }

    public void setNeighborhoodOverview(String neighborhoodOverview) {
        this.neighborhoodOverview = neighborhoodOverview;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getTransit() {
        return transit;
    }

    public void setTransit(String transit) {
        this.transit = transit;
    }

    public String getAccess() {
        return access;
    }

    public void setAccess(String access) {
        this.access = access;
    }

    public String getInteraction() {
        return interaction;
    }

    public void setInteraction(String interaction) {
        this.interaction = interaction;
    }

    public String getHouseRules() {
        return houseRules;
    }

    public void setHouseRules(String houseRules) {
        this.houseRules = houseRules;
    }

    public String getPropertyType() {
        return propertyType;
    }

    public void setPropertyType(String propertyType) {
        this.propertyType = propertyType;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public String getBedType() {
        return bedType;
    }

    public void setBedType(String bedType) {
        this.bedType = bedType;
    }

    public int getMinimumNights() {
        return minimumNights;
    }

    public void setMinimumNights(int minimumNights) {
        this.minimumNights = minimumNights;
    }

    public int getMaximumNights() {
        return maximumNights;
    }

    public void setMaximumNights(int maximumNights) {
        this.maximumNights = maximumNights;
    }

    public String getCancellationPolicy() {
        return cancellationPolicy;
    }

    public void setCancellationPolicy(String cancellationPolicy) {
        this.cancellationPolicy = cancellationPolicy;
    }

    public String getLastScraped() {
        return lastScraped;
    }

    public void setLastScraped(String lastScraped) {
        this.lastScraped = lastScraped;
    }

    public String getCalendarLastScraped() {
        return calendarLastScraped;
    }

    public void setCalendarLastScraped(String calendarLastScraped) {
        this.calendarLastScraped = calendarLastScraped;
    }

    public String getFirstReview() {
        return firstReview;
    }

    public void setFirstReview(String firstReview) {
        this.firstReview = firstReview;
    }

    public String getLastReview() {
        return lastReview;
    }

    public void setLastReview(String lastReview) {
        this.lastReview = lastReview;
    }

    public int getAccommodates() {
        return accommodates;
    }

    public void setAccommodates(int accommodates) {
        this.accommodates = accommodates;
    }

    public int getBedrooms() {
        return bedrooms;
    }

    public void setBedrooms(int bedrooms) {
        this.bedrooms = bedrooms;
    }

    public int getBeds() {
        return beds;
    }

    public void setBeds(int beds) {
        this.beds = beds;
    }


}
