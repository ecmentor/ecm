
package com.aem.ecm.core.services.impl;

import com.aem.ecm.core.services.KCalculateSum;

import org.osgi.service.component.annotations.Component;

@Component(service = KCalculateSum.class)
public class KCalculateSumImpl implements KCalculateSum {

    @Override
    public double sum(double numberOne, double numberTwo) {

        return numberOne + numberTwo;

    }
}
