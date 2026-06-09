package com.assetmanagement.model;

public class Asset {
    private int id;
    private String name;
    private String type;
    private String status;  // e.g., 'Available', 'Assigned', 'Maintenance'
    private String assignedTo;

    // Constructor, getters, and setters
    public Asset(String name, String type, String status, String assignedTo) {
        this.name = name;
        this.type = type;
        this.status = status;
        this.assignedTo = assignedTo;
    }

    public Asset(int id,String name, String type, String status, String assignedTo) {
    	this.id = id;
        this.name = name;
        this.type = type;
        this.status = status;
        this.assignedTo = assignedTo;
    }
    
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getAssignedTo() {
		return assignedTo;
	}

	public void setAssignedTo(String assignedTo) {
		this.assignedTo = assignedTo;
	}

	@Override
	public String toString() {
		return "Asset [id=" + id + ", name=" + name + ", type=" + type + ", status=" + status + ", assignedTo="
				+ assignedTo + "]";
	}

    // Getters and Setters...
    
}
