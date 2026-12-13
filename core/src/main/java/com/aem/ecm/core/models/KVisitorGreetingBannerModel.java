package com.aem.ecm.core.models;

import com.day.cq.wcm.api.Page;
import com.day.cq.wcm.api.PageManager;
import com.day.cq.wcm.api.WCMMode;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.RequestAttribute;
import org.apache.sling.models.annotations.injectorspecific.ScriptVariable;
import org.apache.sling.models.annotations.injectorspecific.Self;
import org.apache.sling.models.annotations.injectorspecific.SlingObject;

import javax.annotation.PostConstruct;

@Model(
        adaptables = SlingHttpServletRequest.class,
        resourceType = KVisitorGreetingBannerModel.RESOURCE_TYPE,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class KVisitorGreetingBannerModel {

    public static final String RESOURCE_TYPE =
            "ecm/components/k-visitor-greeting-banner";

    public static final String DEBUG_MESSAGE =
            "[DEBUG] Rendered via SlingHttpServletRequest model";

    /*
     * Because this model is request-adaptable,
     * @Self injects the original SlingHttpServletRequest.
     */
    @Self
    private SlingHttpServletRequest request;

    /*
     * Sling objects derived from the current request.
     */
    @SlingObject
    private Resource resource;

    /*
     * Value supplied when the model is instantiated from HTL
     * or set as a request attribute (defaults to "direct").
     */
    @RequestAttribute
    private String requestSource;

    /*
     * Values supplied through the HTL/Sling bindings.
     */
    @ScriptVariable
    private Page currentPage;

    @ScriptVariable
    private PageManager pageManager;

    private String greeting;
    private String debugMessage;

    @PostConstruct
    private void init() {

        /*
         * There is no standard injector-specific
         * @RequestParameter annotation.
         */
        String visitorName = request != null ? request.getParameter("visitorName") : null;

        if (visitorName != null && !visitorName.trim().isEmpty()) {
            greeting = "Welcome back, " + visitorName.trim() + "!";
        } else {
            greeting = "Welcome, Guest!";
        }

        if (requestSource == null || requestSource.trim().isEmpty()) {
            requestSource = "direct";
        } else {
            requestSource = requestSource.trim();
        }

        WCMMode mode = request != null ? WCMMode.fromRequest(request) : null;
        if (mode == WCMMode.EDIT) {
            debugMessage = DEBUG_MESSAGE;
        }
    }

    public String getGreeting() {
        return greeting;
    }

    public String getRequestSource() {
        return requestSource;
    }

    public String getDebugMessage() {
        return debugMessage;
    }

    public String getResourcePath() {
        return resource != null ? resource.getPath() : "";
    }

    public String getCurrentPageTitle() {
        if (currentPage == null) {
            return "";
        }

        if (currentPage.getTitle() != null && !currentPage.getTitle().trim().isEmpty()) {
            return currentPage.getTitle().trim();
        }

        return currentPage.getName();
    }

    public String getContainingPagePath() {
        if (pageManager == null || resource == null) {
            return "";
        }
        Page containingPage = pageManager.getContainingPage(resource);

        return containingPage != null
                ? containingPage.getPath()
                : "";
    }
}