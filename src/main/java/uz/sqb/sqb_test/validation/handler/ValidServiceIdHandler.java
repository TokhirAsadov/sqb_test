package uz.sqb.sqb_test.validation.handler;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import uz.sqb.sqb_test.repository.WorkerServiceRepository;
import uz.sqb.sqb_test.validation.ValidServiceId;

public class ValidServiceIdHandler implements ConstraintValidator<ValidServiceId, Long> {

    private final WorkerServiceRepository serviceRepository;

    public ValidServiceIdHandler(WorkerServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }


    @Override
    public boolean isValid(Long serviceId, ConstraintValidatorContext constraintValidatorContext) {
        return serviceRepository.existsById(serviceId);
    }
}
