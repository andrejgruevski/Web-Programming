
package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Instructor;
import mk.ukim.finki.wp.lab.model.Workshop;
import mk.ukim.finki.wp.lab.repository.InstructorRepository;
import mk.ukim.finki.wp.lab.repository.WorkshopRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataHolder {

    private final InstructorRepository instructorRepository;
    private final WorkshopRepository workshopRepository;

    public DataHolder(InstructorRepository instructorRepository,
                      WorkshopRepository workshopRepository) {
        this.instructorRepository = instructorRepository;
        this.workshopRepository = workshopRepository;
    }

    @PostConstruct
    public void init() {

        // Prvo gi zacuvuvame instruktorite
        if (instructorRepository.count() == 0) {

            instructorRepository.saveAll(List.of(
                    createInstructor("Andrej", "Gruevski", "andrej@gmail.com", "Expertise 1"),
                    createInstructor("Marija", "Spasenoska", "marija@gmail.com", "Expertise 2"),
                    createInstructor("Marko", "Alchevski", "marko@gmail.com", "Expertise 3")
            ));
        }

        // Gi pronajduvame instruktorite od bazata
        List<Instructor> instructors = instructorRepository.findAll();

        Instructor andrej = instructors.stream()
                .filter(i -> i.getEmail().equals("andrej@gmail.com"))
                .findFirst()
                .orElseThrow();

        Instructor marija = instructors.stream()
                .filter(i -> i.getEmail().equals("marija@gmail.com"))
                .findFirst()
                .orElseThrow();

        Instructor marko = instructors.stream()
                .filter(i -> i.getEmail().equals("marko@gmail.com"))
                .findFirst()
                .orElseThrow();

        // Gi zacuvuvame rabotilnicite samo ako tabelata e prazna
        if (workshopRepository.count() == 0) {

            workshopRepository.saveAll(List.of(
                    createWorkshop("Rabotilnica 1", "Kategorija 1", 1200, 20, andrej),
                    createWorkshop("Rabotilnica 2", "Kategorija 2", 1500, 15, marija),
                    createWorkshop("Rabotilnica 3", "Kategorija 3", 2000, 10, marko),
                    createWorkshop("Rabotilnica 4", "Kategorija 4", 1000, 12, andrej),
                    createWorkshop("Rabotilnica 5", "Kategorija 5", 800, 0, marija),
                    createWorkshop("Rabotilnica 6", "Kategorija 6", 1800, 25, marko),
                    createWorkshop("Rabotilnica 7", "Kategorija 7", 2200, 8, andrej),
                    createWorkshop("Rabotilnica 8", "Kategorija 8", 2500, 5, marija),
                    createWorkshop("Rabotilnica 9", "Kategorija 9", 3000, 10, marko),
                    createWorkshop("Rabotilnica 10", "Kategorija 10", 1700, 18, andrej)
            ));
        }
    }

    private Instructor createInstructor(String name, String surname,
                                        String email, String expertise) {

        Instructor instructor = new Instructor();
        instructor.setName(name);
        instructor.setSurname(surname);
        instructor.setEmail(email);
        instructor.setExpertise(expertise);

        return instructor;
    }

    private Workshop createWorkshop(String title, String category,
                                    double price, int capacity,
                                    Instructor instructor) {

        Workshop workshop = new Workshop();
        workshop.setTitle(title);
        workshop.setCategory(category);
        workshop.setPrice(price);
        workshop.setCapacity(capacity);
        workshop.setInstructor(instructor);

        return workshop;
    }
}
