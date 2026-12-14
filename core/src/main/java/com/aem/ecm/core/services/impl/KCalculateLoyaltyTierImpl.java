package com.aem.ecm.core.services.impl;

import com.aem.ecm.core.services.KCalculateLoyaltyTier;
import org.osgi.service.component.annotations.Component;

@Component(service = KCalculateLoyaltyTier.class)
public class KCalculateLoyaltyTierImpl implements KCalculateLoyaltyTier{

    @Override
    public String getLoyaltyTier(double sum) {

        if (sum > 100) {
            return "Gold Loyalty Tier";
        } else if (sum < 100) {
            return "Silver Loyalty Tier";
        } else {
            return "No tier assigned";
        }
    }
}
