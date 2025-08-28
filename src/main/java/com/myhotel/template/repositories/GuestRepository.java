package com.myhotel.template.repositories;

import com.myhotel.template.entities.Guest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface GuestRepository extends JpaRepository<Guest, Long> {

    @Query(value = """
        SELECT 
            SUBSTRING(g.email, LOCATE('@', g.email) + 1) AS domain,
            COUNT(*) AS count
        FROM guests g
        GROUP BY SUBSTRING(g.email, LOCATE('@', g.email) + 1)
        ORDER BY COUNT(*) DESC
        """, nativeQuery = true)
    List<Object[]> countGuestsByEmailDomain();
}
