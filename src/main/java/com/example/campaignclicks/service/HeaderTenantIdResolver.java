package com.example.campaignclicks.service;
import org.springframework.stereotype.Component;
@Component
public class HeaderTenantIdResolver implements TenantIdResolver {
 public String resolveTenantId(String tenantHeader) {
  if (tenantHeader==null || tenantHeader.isBlank())
   throw new IllegalArgumentException("X-Tenant-Id header is required for local demo");
  return tenantHeader.trim();
 }
}