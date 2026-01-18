import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {


    public static void main(String[] args) {


            AthleteDAO.addAthlete();
            AthleteDAO.getAthletes();
            AthleteDAO.updateExperience();
            AthleteDAO.deleteAthlete();




        Sport sport = new Sport("Water Polo", "Team sport", 11);

        SportsClub club = new SportsClub(
                "Dostyq Swimming Pool",
                "Mangilik el street, 6",
                "+7(7132)41-60-69"
        );

        List<Athlete> athletes = new ArrayList<>();

        athletes.add(new ProfessionalAthlete(
                "Aidos Zholmyrzayev", "Man",
                "Water Polo", 17, 176, 85, 10.5f
        ));

        athletes.add(new ProfessionalAthlete(
                "Islam Bazarbai", "Man",
                "Water Polo", 17, 174, 67, 5.6f
        ));

        System.out.println(sport);
        System.out.println(club);

        System.out.println("\n--- ALL ATHLETES ---");
        athletes.forEach(System.out::println);

        System.out.println("\n--- FILTER: experience > 6 ---");
        athletes.stream()
                .filter(a -> a.getExperienceYears() > 6)
                .forEach(System.out::println);

        System.out.println("\n--- SORT BY HEIGHT ---");
        athletes.sort(Comparator.comparingInt(Athlete::getHeight));
        athletes.forEach(System.out::println);

        System.out.println("\n--- SEARCH BY NAME ---");
        athletes.stream()
                .filter(a -> a.getFullname().equalsIgnoreCase("Islam Bazarbai"))
                .forEach(System.out::println);


    }


}



