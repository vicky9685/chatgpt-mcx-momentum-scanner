package com.example.mcx.domain;
import jakarta.persistence.*; import java.math.BigDecimal; import java.time.Instant;
@Entity @Table(name="signal_events",uniqueConstraints=@UniqueConstraint(name="uk_signal_dedupe",columnNames="dedupe_key"))
public class SignalEvent {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@Column(name="dedupe_key",nullable=false,length=128) private String dedupeKey;
@Column(nullable=false,length=80) private String symbol; @Column(nullable=false,length=20) private String direction;
@Enumerated(EnumType.STRING) @Column(nullable=false,length=24) private SignalState state;
@Column(nullable=false) private Integer confidence; @Column(nullable=false,precision=20,scale=8) private BigDecimal price;
@Column(precision=20,scale=8) private BigDecimal atr; @Column(length=2000) private String reason; @Column(length=100) private String candlePattern;
@Column(nullable=false) private Instant receivedAt; protected SignalEvent(){}
public SignalEvent(String k,String s,String d,SignalState st,Integer c,BigDecimal p,BigDecimal a,String r,String cp){dedupeKey=k;symbol=s;direction=d;state=st;confidence=c;price=p;atr=a;reason=r;candlePattern=cp;receivedAt=Instant.now();}
public Long getId(){return id;} public String getDedupeKey(){return dedupeKey;} public String getSymbol(){return symbol;} public String getDirection(){return direction;} public SignalState getState(){return state;} public Integer getConfidence(){return confidence;} public BigDecimal getPrice(){return price;} public BigDecimal getAtr(){return atr;} public String getReason(){return reason;} public String getCandlePattern(){return candlePattern;} public Instant getReceivedAt(){return receivedAt;}
}