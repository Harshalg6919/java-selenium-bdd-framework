package com.harshalg.automation.api.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Booking {

    @JsonProperty("firstname")
    private String firstname;

    @JsonProperty("lastname")
    private String lastname;

    @JsonProperty("totalprice")
    private Integer totalprice;

    @JsonProperty("depositpaid")
    private Boolean depositpaid;

    @JsonProperty("bookingdates")
    private BookingDates bookingdates;

    @JsonProperty("additionalneeds")
    private String additionalneeds;

    public Booking() {}

    public String getFirstname() { return firstname; }
    public void setFirstname(String firstname) { this.firstname = firstname; }

    public String getLastname() { return lastname; }
    public void setLastname(String lastname) { this.lastname = lastname; }

    public Integer getTotalprice() { return totalprice; }
    public void setTotalprice(Integer totalprice) { this.totalprice = totalprice; }

    public Boolean getDepositpaid() { return depositpaid; }
    public void setDepositpaid(Boolean depositpaid) { this.depositpaid = depositpaid; }

    public BookingDates getBookingdates() { return bookingdates; }
    public void setBookingdates(BookingDates bookingdates) { this.bookingdates = bookingdates; }

    public String getAdditionalneeds() { return additionalneeds; }
    public void setAdditionalneeds(String additionalneeds) { this.additionalneeds = additionalneeds; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final Booking b = new Booking();

        public Builder firstname(String v)       { b.firstname = v; return this; }
        public Builder lastname(String v)        { b.lastname = v; return this; }
        public Builder totalprice(Integer v)     { b.totalprice = v; return this; }
        public Builder depositpaid(Boolean v)    { b.depositpaid = v; return this; }
        public Builder bookingdates(BookingDates v) { b.bookingdates = v; return this; }
        public Builder additionalneeds(String v) { b.additionalneeds = v; return this; }

        public Booking build() { return b; }
    }
}
