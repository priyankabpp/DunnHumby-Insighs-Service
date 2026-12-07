package com.example.campaignclicks.config;
import com.example.campaignclicks.domain.CampaignEvent;
import com.example.campaignclicks.repository.CampaignEventRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import java.time.Instant;
import java.util.List;
@Configuration
@Profile("!postgres")
public class SampleDataLoader {
 @Bean CommandLineRunner sampleData(CampaignEventRepository repo) {
  return args -> {
   if (repo.count()>0) return;
   Instant a=Instant.parse("2026-12-01T10:00:00Z"), b=Instant.parse("2026-12-01T11:00:00Z");
   repo.saveAll(List.of(
    new CampaignEvent("retailer-abc","campaign-789","customer-1","AD_CLICK",a),
    new CampaignEvent("retailer-abc","campaign-789","customer-1","AD_CLICK",b),
    new CampaignEvent("retailer-abc","campaign-789","customer-2","AD_CLICK",a),
    new CampaignEvent("retailer-other","campaign-789","customer-3","AD_CLICK",a)));
  };
 }
}