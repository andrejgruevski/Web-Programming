package mk.finki.ukim.wp.aud.bootstrap;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import java.util.*;
import mk.finki.ukim.wp.aud.model.Category;
@Component
public class DataHolder {

    public static List<Category> categories = new ArrayList<>();

    @PostConstruct
    public void init() {
        categories = new ArrayList<>();

        categories.add(new Category("Books", "Books category"));
        categories.add(new Category("Movies", "Movies category"));
    }

}
