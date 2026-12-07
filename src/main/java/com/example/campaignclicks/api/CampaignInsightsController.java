package com.example.campaignclicks.api;
import com.example.campaignclicks.service.CampaignClicksService;
import com.example.campaignclicks.service.TenantIdResolver;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.UUID;
@RestController
@RequestMapping("/ad")
public class CampaignInsightsController {
 private final CampaignClicksService service;
 private final TenantIdResolver tenantResolver;
 public CampaignInsightsController(CampaignClicksService service, TenantIdResolver tenantResolver) {
  this.service=service; this.tenantResolver=tenantResolver;
 }
 @GetMapping("/{campaignId}/clicks")
 public ClickMetricResponse clicks(@PathVariable String campaignId,
  @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE_TIME) Instant from,
  @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE_TIME) Instant to,
  @RequestHeader(value="X-Tenant-Id", required=false) String tenant,
  @RequestHeader(value="X-Request-Id", required=false) String requestId) {
  return service.getClicks(tenantResolver.resolveTenantId(tenant), campaignId, from, to,
   requestId == null || requestId.isBlank() ? UUID.randomUUID().toString() : requestId);
 }
}