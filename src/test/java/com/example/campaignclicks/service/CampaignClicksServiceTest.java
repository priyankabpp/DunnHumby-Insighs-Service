package com.example.campaignclicks.service;
import com.example.campaignclicks.repository.CampaignEventRepository;
import org.junit.jupiter.api.Test;
import java.time.Instant;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
class CampaignClicksServiceTest {
 @Test void rejectsBadTimeRangeBeforeQuery() {
  CampaignEventRepository repo=mock(CampaignEventRepository.class);
  CampaignClicksService service=new CampaignClicksService(repo);
  Instant same=Instant.parse("2026-12-01T00:00:00Z");
  assertThrows(IllegalArgumentException.class,
   ()->service.getClicks("tenant","campaign",same,same,"req"));
  verifyNoInteractions(repo);
 }
}