package com.kalini.benefithub.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "benefithub")
public record BenefithubProperties(String displayName) {

}
