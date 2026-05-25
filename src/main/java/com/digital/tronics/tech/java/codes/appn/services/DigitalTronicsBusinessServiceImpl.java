package com.digital.tronics.tech.java.codes.appn.services;

import com.digital.tronics.tech.java.codes.appn.functional.interfaces.DigitalTronicsFunctionalInterfacesCodes;
import com.digital.tronics.tech.java.codes.appn.functional.programs.DigitalTronicsFunctionProgrammingCodes;
import com.digital.tronics.tech.java.codes.appn.lambdas.DigitalTronicsLambdas;
import com.digital.tronics.tech.java.codes.appn.stream.apis.DigitalTronicsStreamApis;
import com.digital.tronics.tech.java.codes.appn.universal.javaEight.features.DigitalTronicsUniversalJavaEightFeatures;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DigitalTronicsBusinessServiceImpl implements DigitalTronicsBusinessService {

    @Autowired
    private DigitalTronicsUniversalJavaEightFeatures digitalTronicsUniversalJavaEightFeatures;

    @Autowired
    private DigitalTronicsLambdas digitalTronicsLambdas;

    @Autowired
    private DigitalTronicsFunctionalInterfacesCodes digitalTronicsFunctionalInterfacesCodes;

    @Autowired
    private DigitalTronicsFunctionProgrammingCodes digitalTronicsFunctionProgrammingCodes;

    @Autowired
    private DigitalTronicsStreamApis digitalTronicsStreamApis;


}
