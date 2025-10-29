package com.test1;

public class FileBasedControlGenericPipeline {
	private long ctrlGenericPipelineCode;
	private String modularData;
	private String dataReqion;
	private String ctrlGenericPipelineTeam;
	private String contact;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public FileBasedControlGenericPipeline() {

	}

	public FileBasedControlGenericPipeline(long ctrlGenericPipelineCode, String modularData, String dataReqion,
			String ctrlGenericPipelineTeam, String contact, String creationDate, String modifiedDate,
			String entityState) {
		super();
		this.ctrlGenericPipelineCode = ctrlGenericPipelineCode;
		this.modularData = modularData;
		this.dataReqion = dataReqion;
		this.ctrlGenericPipelineTeam = ctrlGenericPipelineTeam;
		this.contact = contact;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public long getCtrlGenericPipelineCode() {
		return ctrlGenericPipelineCode;
	}

	public void setCtrlGenericPipelineCode(long ctrlGenericPipelineCode) {
		this.ctrlGenericPipelineCode = ctrlGenericPipelineCode;
	}

	public String getModularData() {
		return modularData;
	}

	public void setModularData(String modularData) {
		this.modularData = modularData;
	}

	public String getDataReqion() {
		return dataReqion;
	}

	public void setDataReqion(String dataReqion) {
		this.dataReqion = dataReqion;
	}

	public String getCtrlGenericPipelineTeam() {
		return ctrlGenericPipelineTeam;
	}

	public void setCtrlGenericPipelineTeam(String ctrlGenericPipelineTeam) {
		this.ctrlGenericPipelineTeam = ctrlGenericPipelineTeam;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public String getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
