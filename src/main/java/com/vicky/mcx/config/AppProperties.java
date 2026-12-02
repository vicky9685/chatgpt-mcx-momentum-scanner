package com.vicky.mcx.config;
import org.springframework.boot.context.properties.ConfigurationProperties;
@ConfigurationProperties(prefix="app")
public record AppProperties(String webhookSecret, String allowedSymbols, String telegramBotToken,
 String telegramChatId, String whatsappToken, String whatsappPhoneNumberId, String whatsappTo,
 String whatsappApiVersion) {}