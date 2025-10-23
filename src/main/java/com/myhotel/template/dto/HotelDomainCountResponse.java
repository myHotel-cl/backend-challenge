package com.myhotel.template.dto;

public class HotelDomainCountResponse {
    public Long hotelId;
    public String hotelName;
    public String domain;
    public Long count;

    public HotelDomainCountResponse(Long hotelId, String hotelName, String domain, Long count) {
        this.hotelId = hotelId;
        this.hotelName = hotelName;
        this.domain = domain;
        this.count = count;
    }

    public Long getHotelId() {
        return hotelId;
    }

    public void setHotelId(Long hotelId) {
        this.hotelId = hotelId;
    }

    public String getHotelName() {
        return hotelName;
    }

    public void setHotelName(String hotelName) {
        this.hotelName = hotelName;
    }

    public String getDomain() {
        return domain;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public Long getCount() {
        return count;
    }

    public void setCount(Long count) {
        this.count = count;
    }
}
