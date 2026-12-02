
package mk.ukim.finki.wp.lab.service.impl;

import mk.ukim.finki.wp.lab.model.Registration;
import mk.ukim.finki.wp.lab.model.Workshop;
import mk.ukim.finki.wp.lab.repository.RegistrationRepository;
import mk.ukim.finki.wp.lab.repository.WorkshopRepository;
import mk.ukim.finki.wp.lab.service.RegistrationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistrationServiceImpl implements RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final WorkshopRepository workshopRepository;

    public RegistrationServiceImpl(
            RegistrationRepository registrationRepository,
            WorkshopRepository workshopRepository) {

        this.registrationRepository = registrationRepository;
        this.workshopRepository = workshopRepository;
    }


    @Override
    @Transactional
    public Registration register(String workshopTitle,
                                 String participantName,
                                 String participantEmail,
                                 int numberOfSeats) {

        if (workshopTitle == null || workshopTitle.isBlank()) {
            throw new IllegalArgumentException("Workshop is required");
        }

        if (participantName == null || participantName.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }

        if (participantEmail == null || participantEmail.isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }

        if (numberOfSeats <= 0) {
            throw new IllegalArgumentException("Invalid number of seats");
        }

        Workshop workshop = workshopRepository.findByTitle(workshopTitle)
                .orElseThrow(() ->
                        new IllegalArgumentException("Workshop not found"));

        if (numberOfSeats > workshop.getCapacity()) {
            throw new IllegalArgumentException("Not enough free seats");
        }

        workshop.setCapacity(workshop.getCapacity() - numberOfSeats);
        workshopRepository.save(workshop);

        Registration registration = new Registration();
        registration.setWorkshop(workshop);
        registration.setParticipantName(participantName);
        registration.setParticipantEmail(participantEmail);
        registration.setNumberOfSeats(numberOfSeats);

        return registrationRepository.save(registration);
    }

}
