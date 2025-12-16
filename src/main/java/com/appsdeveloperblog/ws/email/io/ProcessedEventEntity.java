package com.appsdeveloperblog.ws.email.io;

import java.io.Serializable;

import jakarta.persistence.*;

@Entity
@Table(name = "processed-events")
public class ProcessedEventEntity implements Serializable {
    private static final long serialVersionID = 3687553269742697084L;

    @Id
    @GeneratedValue
    private long id;

    @Column(nullable = false, unique = true)
    private String messageId;

    @Column(nullable = false)
    private String productId;

    public ProcessedEventEntity(String productId, String messageId) {
        this.productId = productId;
        this.messageId = messageId;
    }

    public ProcessedEventEntity() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getMessageId() {
        return messageId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }
}
