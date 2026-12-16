package com.netsparker.model;

public class TaskDialogProperties {

    public static final String HIDE_WEBSITE_LIST_Literal = "netsparkerCloudHideWebsiteList";
    public final String HideWebsiteList;

    public TaskDialogProperties(String hideWebsiteList) {
        this.HideWebsiteList = hideWebsiteList;
    }

    public TaskDialogProperties() {
        this.HideWebsiteList = null;
    }
}