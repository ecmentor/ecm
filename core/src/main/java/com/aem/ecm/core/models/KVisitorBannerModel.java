package com.aem.ecm.core.models;

import javax.annotation.PostConstruct;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.models.annotations.Default;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.Self;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
        adaptables = SlingHttpServletRequest.class,
        resourceType = "ecm/components/k-visitor-banner",
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class KVisitorBannerModel {

    @Self
    private SlingHttpServletRequest request;

    @ValueMapValue
    @Default(values = "Welcome")
    private String defaultGreeting;

    private String greeting;

    @PostConstruct
    private void init() {

        String visitorName = request.getParameter("visitorName");

        if (defaultGreeting == null || defaultGreeting.trim().isEmpty()) {
            defaultGreeting = "Welcome";
        }

        if (visitorName != null && !visitorName.trim().isEmpty()) {
            greeting = defaultGreeting + " " + visitorName.trim() + "!";
        } else {
            greeting = defaultGreeting + " Guest!";
        }
    }

    public String getGreeting() {
        return greeting;
    }
}