package com.spring.microservices.orderorchestrator.service;

import java.util.List;

public interface Workflow {

    List<WorkflowStep> getSteps();

}
