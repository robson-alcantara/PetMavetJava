/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package petmavet.model;

import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author robson
 */
public class Sale {
    
    private int id;    
    private int itemsTotalQuantity;
    private double totalValue;
    private Double discountRate;
    private Double discountValue;
    private double valueToPay;
    private boolean active;    
    private double usedUnityQuantity;
    private ArrayList<SaleItem> saleItems;
    
    public Sale() {
        saleItems = new ArrayList<SaleItem>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getItemsTotalQuantity() {
        return itemsTotalQuantity;
    }

    public void setItemsTotalQuantity(int itemsTotalQuantity) {
        this.itemsTotalQuantity = itemsTotalQuantity;
    }

    public double getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(double totalValue) {
        this.totalValue = totalValue;
    }

    public Double getDiscountRate() {
        return discountRate;
    }

    public void setDiscountRate(Double discountRate) {
        this.discountRate = discountRate;
    }

    public Double getDiscountValue() {
        return discountValue;
    }

    public void setDiscountValue(Double discountValue) {
        this.discountValue = discountValue;
    }

    public double getValueToPay() {
        return valueToPay;
    }

    public void setValueToPay(double valueToPay) {
        this.valueToPay = valueToPay;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public double getUsedUnityQuantity() {
        return usedUnityQuantity;
    }

    public void setUsedUnityQuantity(double usedUnityQuantity) {
        this.usedUnityQuantity = usedUnityQuantity;
    }

    public ArrayList<SaleItem> getSaleItems() {
        return saleItems;
    }

    public void setSaleItems(ArrayList<SaleItem> saleItems) {
        this.saleItems = saleItems;
    }    
}
