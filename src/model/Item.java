package com.lostfound.model;

import java.sql.Date;
import java.sql.Timestamp;

public class Item {

    private int itemId;
    private int userId;

    private String itemName;
    private String description;
    private String itemType;
    private String location;
    private Date itemDate;
    private String photo;
    private String response;
    private String status;
    private String ownerName;
    private Timestamp createdAt;

    public Item() {
    }

    public Item(int itemId, int userId, String itemName,
                String description, String itemType,
                String location, Date itemDate, String photo,
                String response, String status, String ownerName,
                Timestamp createdAt) {

        this.itemId = itemId;
        this.userId = userId;
        this.itemName = itemName;
        this.description = description;
        this.itemType = itemType;
        this.location = location;
        this.itemDate = itemDate;
        this.photo = photo;
        this.response = response;
        this.status = status;
        this.ownerName = ownerName;
        this.createdAt = createdAt;
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getItemType() {
        return itemType;
    }

    public void setItemType(String itemType) {
        this.itemType = itemType;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Date getItemDate() {
        return itemDate;
    }

    public void setItemDate(Date itemDate) {
        this.itemDate = itemDate;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}