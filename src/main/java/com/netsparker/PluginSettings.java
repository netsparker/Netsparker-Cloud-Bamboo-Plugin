package com.netsparker;

import com.atlassian.bamboo.bandana.PlanAwareBandanaContext;
import com.atlassian.bamboo.configuration.AdministrationConfigurationAccessor;
import com.atlassian.bamboo.configuration.AdministrationConfigurationPersister;
import com.atlassian.bamboo.ww2.BambooActionSupport;
import com.atlassian.bamboo.ww2.aware.permissions.GlobalAdminSecurityAware;
import com.atlassian.bandana.BandanaManager;

import com.atlassian.plugin.spring.scanner.annotation.imports.ComponentImport;
import com.netsparker.model.ScanRequestBase;
import com.netsparker.model.TaskDialogProperties;
import com.netsparker.utility.AppCommon;

import javax.inject.Inject;

public class PluginSettings extends BambooActionSupport implements GlobalAdminSecurityAware {

	private String apiUrl;
	private String apiToken;
	private String hideWebsiteList;

	@ComponentImport
	private final AdministrationConfigurationAccessor administrationConfigurationAccessor;

	@ComponentImport
	private final AdministrationConfigurationPersister administrationConfigurationPersister;

	@ComponentImport
	private final BandanaManager bandanaManager;

	@Inject
	public PluginSettings(AdministrationConfigurationAccessor administrationConfigurationAccessor,
						  AdministrationConfigurationPersister administrationConfigurationPersister,
						  BandanaManager bandanaManager) {
		this.administrationConfigurationAccessor = administrationConfigurationAccessor;
		this.administrationConfigurationPersister = administrationConfigurationPersister;
		this.bandanaManager = bandanaManager;

		setAdministrationConfigurationAccessor(administrationConfigurationAccessor);
		setAdministrationConfigurationPersister(administrationConfigurationPersister);
	}

	public String getApiUrl() {
		return apiUrl;
	}

	public void setApiUrl(String apiUrl) {
		this.apiUrl = apiUrl;
	}

	public String getApiToken() {
		return apiToken;
	}

	public void setApiToken(String apiToken) {
		this.apiToken = apiToken;
	}

	public String getHideWebsiteList() {
		return hideWebsiteList;
	}

	public void setHideWebsiteList(String hideWebsiteList) {
		this.hideWebsiteList = hideWebsiteList;
	}

	public String doEdit() {
		setApiUrl(getValue(ScanRequestBase.API_URL_Literal));
		setApiToken(getValue(ScanRequestBase.API_TOKEN_Literal));
		setHideWebsiteList(getValue(TaskDialogProperties.HIDE_WEBSITE_LIST_Literal));
		return INPUT;
	}

	public String doSave() {
		boolean hasError = false;
		if (!AppCommon.IsUrlValid(getApiUrl())) {
			hasError = true;
			addActionError("Please enter valid URL.");
		}
		if (AppCommon.IsNullOrEmpty(getApiToken())) {
			hasError = true;
			addActionError("API Token can't be empty.");
		}

		if (hasError) {
			return ERROR;
		}

		setValue(ScanRequestBase.API_URL_Literal, getApiUrl());
		setValue(ScanRequestBase.API_TOKEN_Literal, getApiToken());
		setValue(TaskDialogProperties.HIDE_WEBSITE_LIST_Literal, getHideWebsiteList());

		addActionMessage("Global settings updated.");
		return SUCCESS;
	}

	private String getValue(String key) {
		Object value = bandanaManager.getValue(PlanAwareBandanaContext.GLOBAL_CONTEXT, "com.netsparker:" + key);
		return (String) value;
	}

	private void setValue(String key, String value) {
		bandanaManager.setValue(PlanAwareBandanaContext.GLOBAL_CONTEXT, "com.netsparker:" + key, value);
	}
}
