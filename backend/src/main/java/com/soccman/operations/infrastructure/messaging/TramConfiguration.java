package com.soccman.operations.infrastructure.messaging;

import io.eventuate.tram.spring.jdbckafka.TramJdbcKafkaConfiguration;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("tram")
@Import(TramJdbcKafkaConfiguration.class)
public class TramConfiguration {}
