package com.test1;

public class ControlGenericPipeline {
	private long ctrlGenericPipelineCode;
	private String ctrlGenericPipelineName;
	private String ctrlGenericPipelineDesc;
	private String remarks;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public ControlGenericPipeline() {

	}

	public ControlGenericPipeline(long ctrlGenericPipelineCode, String ctrlGenericPipelineName,
			String ctrlGenericPipelineDesc, String remarks, String creationDate, String modifiedDate,
			String entityState) {
		super();
		this.ctrlGenericPipelineCode = ctrlGenericPipelineCode;
		this.ctrlGenericPipelineName = ctrlGenericPipelineName;
		this.ctrlGenericPipelineDesc = ctrlGenericPipelineDesc;
		this.remarks = remarks;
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

	public String getCtrlGenericPipelineName() {
		return ctrlGenericPipelineName;
	}

	public void setCtrlGenericPipelineName(String ctrlGenericPipelineName) {
		this.ctrlGenericPipelineName = ctrlGenericPipelineName;
	}

	public String getCtrlGenericPipelineDesc() {
		return ctrlGenericPipelineDesc;
	}

	public void setCtrlGenericPipelineDesc(String ctrlGenericPipelineDesc) {
		this.ctrlGenericPipelineDesc = ctrlGenericPipelineDesc;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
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
