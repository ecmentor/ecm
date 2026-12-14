
package com.aem.ecm.core.models;

import javax.annotation.PostConstruct;

import com.aem.ecm.core.services.KCalculateSum;
import com.aem.ecm.core.services.KCalculateLoyaltyTier;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.apache.sling.models.annotations.injectorspecific.OSGiService;

@Model(
        adaptables = Resource.class,
        resourceType = "ecm/components/content/k-calculate-component",
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class KCalculateComponentModel {

    @ValueMapValue
    private String text;

    @ValueMapValue
    private double numberOne;

    @ValueMapValue
    private double numberTwo;

    @OSGiService
    private KCalculateSum calculateSum;



    @OSGiService
    private KCalculateLoyaltyTier calculateLoyaltyTier;

    private double sum;
    private String loyaltyTier;

    @PostConstruct
    protected void init() {

        if (calculateSum != null) {
            sum = calculateSum.sum(numberOne, numberTwo);
        }

        if (calculateLoyaltyTier != null) {
            loyaltyTier = calculateLoyaltyTier.getLoyaltyTier(sum);
        }
    }

    public String getText() {
        return text;
    }

    public double getNumberOne() {
        return numberOne;
    }

    public double getNumberTwo() {
        return numberTwo;
    }

    public double getSum() {
        return sum;
    }

    public String getLoyaltyTier() {
        return loyaltyTier;
    }
    public KCalculateSum getCalculateSum() {
        return calculateSum;
    }

    public KCalculateLoyaltyTier getCalculateLoyaltyTier() {
        return calculateLoyaltyTier;
    }
}
