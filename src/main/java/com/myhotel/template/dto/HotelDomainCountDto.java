package com.myhotel.template.dto;

import java.util.ArrayList;
import java.util.List;

public class HotelDomainCountDto {
    public Long idHotel;
    public String nameHotel;
    public List<DomainCountDTO> domains = new ArrayList<>();

    public HotelDomainCountDto(Long idHotel, String nameHotel) {
        this.idHotel = idHotel;
        this.nameHotel = nameHotel;
    }

    // equals/hashCode solo por idHotel y nameHotel (necesario para groupingBy con objeto)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof HotelDomainCountDto)) return false;
        HotelDomainCountDto that = (HotelDomainCountDto) o;
        return idHotel.equals(that.idHotel) && nameHotel.equals(that.nameHotel);
    }

    @Override
    public int hashCode() {
        return idHotel.hashCode() + nameHotel.hashCode();
    }
}
