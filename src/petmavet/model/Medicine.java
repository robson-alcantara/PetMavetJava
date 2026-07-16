/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package petmavet.model;

/**
 *
 * @author Robson
 */
public class Medicine {
    private int id;
    private String name;
    private String activePrinciple;
    private int pharmacologicalGroupId;
    private int pharmacologicalClassId;
    private int presentationId;
    private int laboratoryId;
    private boolean generic;
    private boolean requiresPrescrition;
    private double unityQuantity;
    private double activePrincipleQuantity;
    private int unityId;
    private int userId;
    private String description;
    
    public Medicine() {
        id = -1;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getActivePrinciple() {
        return activePrinciple;
    }

    public void setActivePrinciple(String activePrinciple) {
        this.activePrinciple = activePrinciple;
    }

    public int getPharmacologicalGroupId() {
        return pharmacologicalGroupId;
    }

    public void setPharmacologicalGroupId(int pharmacologicalGroupId) {
        this.pharmacologicalGroupId = pharmacologicalGroupId;
    }

    public int getPharmacologicalClassId() {
        return pharmacologicalClassId;
    }

    public void setPharmacologicalClassId(int pharmacologicalClassId) {
        this.pharmacologicalClassId = pharmacologicalClassId;
    }

    public int getPresentationId() {
        return presentationId;
    }

    public void setPresentationId(int presentationId) {
        this.presentationId = presentationId;
    }

    public int getLaboratoryId() {
        return laboratoryId;
    }

    public void setLaboratoryId(int laboratoryId) {
        this.laboratoryId = laboratoryId;
    }

    public boolean isGeneric() {
        return generic;
    }

    public void setGeneric(boolean generic) {
        this.generic = generic;
    }

    public boolean isRequiresPrescrition() {
        return requiresPrescrition;
    }

    public void setRequiresPrescrition(boolean requiresPrescrition) {
        this.requiresPrescrition = requiresPrescrition;
    }

    public double getUnityQuantity() {
        return unityQuantity;
    }

    public void setUnityQuantity(double unityQuantity) {
        this.unityQuantity = unityQuantity;
    }

    public double getActivePrincipleQuantity() {
        return activePrincipleQuantity;
    }

    public void setActivePrincipleQuantity(double activePrincipleQuantity) {
        this.activePrincipleQuantity = activePrincipleQuantity;
    }    

    public int getUnityId() {
        return unityId;
    }

    public void setUnityId(int unityId) {
        this.unityId = unityId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }  

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    
    
}
