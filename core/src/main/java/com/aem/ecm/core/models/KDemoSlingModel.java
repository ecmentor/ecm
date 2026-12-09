package com.aem.ecm.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import javax.annotation.PostConstruct;

@Model(
        adaptables = Resource.class,
        resourceType = "ecm/components/k-demo-sling-model",
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class KDemoSlingModel {

    @ValueMapValue
    private String pageName;

    @ValueMapValue
    private String pagePath;

    private String description;

    @PostConstruct
    protected void init() {
        description = "The " + pageName + " is " + pagePath;
    }

    public String getPageName() {
        return pageName;
    }

    public String getPagePath() {
        return pagePath;
    }

    public String getDescription() {
        return description;
    }
}