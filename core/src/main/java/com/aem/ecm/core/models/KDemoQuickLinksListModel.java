
package com.aem.ecm.core.models;

import java.util.List;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import com.aem.ecm.core.models.KDemoQuickLinkModel;

@Model(
        adaptables = Resource.class,
        resourceType = "ecm/components/k-demo-quicklinkslist",
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class KDemoQuickLinksListModel {

    @ValueMapValue
    private String title;



    public String getTitle() {
        return title;
    }

    @ChildResource
    private List<KDemoQuickLinkModel> links;

    public List<KDemoQuickLinkModel> getLinks() {
        return links;
    }
}
