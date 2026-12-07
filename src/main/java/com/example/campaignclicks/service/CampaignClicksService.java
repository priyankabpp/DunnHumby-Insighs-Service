package com.example.campaignclicks.service;
import com.example.campaignclicks.api.ClickMetricResponse;
import com.example.campaignclicks.repository.CampaignEventRepository;
import org.springframework.stereotype.Service;
import java.time.Instant;
@Service
public class CampaignClicksService {
 private final CampaignEventRepository repository;
 public CampaignClicksService(CampaignEventRepository repository) { this.repository=repository; }
 public ClickMetricResponse getClicks(String tenant,String campaign,Instant from,Instant to,String requestId) {
  if (tenant==null || tenant.isBlank()) throw new IllegalArgumentException("Tenant is required");
  if (campaign==null || campaign.isBlank()) throw new IllegalArgumentException("Campaign ID is required");
  if (from==null || to==null || !from.isBefore(to))
   throw new IllegalArgumentException("'from' must be earlier than 'to'");
  long count=repository.countUniqueCustomers(tenant,campaign,from,to);
  return new ClickMetricResponse(campaign,"clicks",count,"unique_customers",from,to,requestId);
 }
}