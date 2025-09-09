package com.myhotel.template.repositories;

import com.myhotel.template.entities.Guest;
import com.myhotel.template.projections.GuestEmailDomainGroupProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface GuestRepository extends JpaRepository<Guest, Long> {

    /**
     * This query retrieves the count of guests per email domain, ordered by count descending.
     */
    @Query(value = """
    SELECT
        SUBSTRING(email FROM POSITION('@' IN email) + 1) AS domain,
        COUNT(*) AS count
    FROM
        guests g
    GROUP BY
        domain
    ORDER BY
        count DESC;
    """, nativeQuery = true)
    List<GuestEmailDomainGroupProjection> findGroupedGuestEmailDomain();

}