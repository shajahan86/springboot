package com.mf.response;

public class DataResponse {

    private int id;
    private String documentId;
    private String schemeId;
    private String infoDocumentUrl;
    private String summaryPdfUrl;
    private String summaryXlsUrl;
    private String summaryXmlUrl;
    private String createdAt;
    private String updatedAt;
    private String publishedAt;
    private String locale;
    
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getDocumentId() {
		return documentId;
	}
	public void setDocumentId(String documentId) {
		this.documentId = documentId;
	}
	public String getSchemeId() {
		return schemeId;
	}
	public void setSchemeId(String schemeId) {
		this.schemeId = schemeId;
	}
	public String getInfoDocumentUrl() {
		return infoDocumentUrl;
	}
	public void setInfoDocumentUrl(String infoDocumentUrl) {
		this.infoDocumentUrl = infoDocumentUrl;
	}
	public String getSummaryPdfUrl() {
		return summaryPdfUrl;
	}
	public void setSummaryPdfUrl(String summaryPdfUrl) {
		this.summaryPdfUrl = summaryPdfUrl;
	}
	public String getSummaryXlsUrl() {
		return summaryXlsUrl;
	}
	public void setSummaryXlsUrl(String summaryXlsUrl) {
		this.summaryXlsUrl = summaryXlsUrl;
	}
	public String getSummaryXmlUrl() {
		return summaryXmlUrl;
	}
	public void setSummaryXmlUrl(String summaryXmlUrl) {
		this.summaryXmlUrl = summaryXmlUrl;
	}
	public String getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}
	public String getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(String updatedAt) {
		this.updatedAt = updatedAt;
	}
	public String getPublishedAt() {
		return publishedAt;
	}
	public void setPublishedAt(String publishedAt) {
		this.publishedAt = publishedAt;
	}
	public String getLocale() {
		return locale;
	}
	public void setLocale(String locale) {
		this.locale = locale;
	}
}
