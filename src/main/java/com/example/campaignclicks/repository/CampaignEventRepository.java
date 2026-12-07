package com.example.campaignclicks.repository;
import com.example.campaignclicks.domain.CampaignEvent;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.time.Instant;
public interface CampaignEventRepository extends JpaRepository<CampaignEvent,Long> {
 @Query("select count(distinct e.customerId) from CampaignEvent e where e.tenantId=:tenant "
  +"and e.campaignId=:campaign and e.eventType='AD_CLICK' and e.eventTime>=:from and e.eventTime<:to")
 long countUniqueCustomers(@Param("tenant") String tenant,@Param("campaign") String campaign,
  @Param("from") Instant from,@Param("to") Instant to);
}