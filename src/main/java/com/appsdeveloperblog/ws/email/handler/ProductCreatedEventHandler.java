package com.appsdeveloperblog.ws.email.handler;

import com.appsdeveloperblog.ws.core.ProductCreatedEvent;
import com.appsdeveloperblog.ws.email.error.NonRetryableException;
import com.appsdeveloperblog.ws.email.io.ProcessedEventEntity;
import com.appsdeveloperblog.ws.email.io.ProcessedEventRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@KafkaListener(topics = "product-created-events-topic")
public class ProductCreatedEventHandler {

    private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());

    private ProcessedEventRepository processedEventRepository;

    public ProductCreatedEventHandler(ProcessedEventRepository processedEventRepository) {
        this.processedEventRepository = processedEventRepository;
    }

    @KafkaHandler
    public void handle(@Payload  ProductCreatedEvent productCratedEvent) {
        try {
            LOGGER.info("Received new Event: " + productCratedEvent.getTitle() + " with product id: " + productCratedEvent.getProductId()) ;
        } catch (Exception e) {
            LOGGER.error(e.getMessage());
        }
        // LOGGER.info("Received new Event: " + productCratedEvent.getTitle() + " with product id: " + productCratedEvent.getProductId()) ;
//        ProcessedEventEntity existingRecord = processedEventRepository.findByMessageId(messageId);
//        if(existingRecord != null) {
//            LOGGER.info("Found a duplicate message id: {}", existingRecord.getMessageId());
//            return;
//        }
//        try {
//            processedEventRepository.save(new ProcessedEventEntity(messageId, productCratedEvent.getProductId()));
//        } catch (DataIntegrityViolationException ex) {
//            throw new NonRetryableException(ex.getCause());
//        }
    }
}
