package com.example.campaignclicks.domain;
import jakarta.persistence.*;
import java.time.Instant;
@Entity
@Table(name="campaign_event_fact", indexes=@Index(name="idx_click_tenant_campaign_time",
 columnList="tenant_id,campaign_id,event_type,event_time"))
public class CampaignEvent {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="tenant_id",nullable=false) private String tenantId;
 @Column(name="campaign_id",nullable=false) private String campaignId;
 @Column(name="customer_id",nullable=false) private String customerId;
 @Column(name="event_type",nullable=false) private String eventType;
 @Column(name="event_time",nullable=false) private Instant eventTime;
 protected CampaignEvent() {}
 public CampaignEvent(String tenantId,String campaignId,String customerId,String eventType,Instant eventTime) {
  this.tenantId=tenantId; this.campaignId=campaignId; this.customerId=customerId;
  this.eventType=eventType; this.eventTime=eventTime;
 }
}