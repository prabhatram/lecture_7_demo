import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.time.temporal.ChronoUnit;

public class Lecture7Practice {
    
    char ch1 = 'A'; // This does not work with Collections
    Character ch2 = 'B'; // This works with Collections

    int num1 = 3; // This does not work with Collections
    Integer num2 = 5; // This works with Collections
    
    public void testCharacterMethods(){

        
        System.out.println(ch2.getClass()); // To check what class the variable ch1 belongs
        System.out.println(ch2.getClass().getSimpleName()); // To check what class the variable ch1 belongs in simple name

        System.out.println(Character.isDigit(ch1)); // To check if the character is a digit
        System.out.println(Character.isLetter(ch1)); // To check if the character is a letter
        System.out.println(Character.isWhitespace(ch1)); // To check if the character is a whitespace
        System.out.println(Character.isUpperCase(ch1)); // To check if the character is an uppercase letter
        System.out.println(Character.isLowerCase(ch1)); // To check if the character is a lowercase letter
        System.out.println(Character.toUpperCase(ch1)); // To convert the character to uppercase
        System.out.println(Character.toLowerCase(ch1)); // To convert the character to lowercase
        

    }

    public void testIntegerMethods(){
        
        System.out.println(num2.getClass().getSimpleName()); // To check what class the variable num2 belongs in simple name 

        String age = "23";
        
        System.out.println(Integer.parseInt(age)); // To convert a string to an integer
        System.out.println(Integer.valueOf(num1)); // To convert a primitive integer to an Integer object
        System.out.println(Integer.compare(num1, num2)); // To compare two integers
        System.out.println(Integer.sum(num1, num2)); // To get the sum of two integers
        System.out.println(Integer.max(num1, num2)); // To get the maximum of two integers
        System.out.println(Integer.min(num1, num2)); // To get the minimum of two integers

    }

    public void LocalDateMethods(){
        LocalDate date = LocalDate.now();
        System.out.println(date);

        LocalDate specificdate = LocalDate.of(2025, 10, 25);
        
        System.out.println("Specific date: " + specificdate);
        System.out.println("Year: " + date.getYear());
        System.out.println("Month: " + date.getMonth());
        System.out.println("Day of month: " + date.getDayOfMonth());
        System.out.println("Day of week: " + date.getDayOfWeek());
        System.out.println("Day of year: " + date.getDayOfYear());  
        System.out.println("Is leap year: " + date.isLeapYear());
        System.out.println("Add two days: " + date.plusDays(2));
        System.out.println("Subtract two days: " + date.minusDays(2));
        System.out.println("Add two months: " + date.plusMonths(2));
        System.out.println("Subtract two months: " + date.minusMonths(2));  
        System.out.println("Add two years: " + date.plusYears(2));
        System.out.println("Subtract two years: " + date.minusYears(2));
    }

    public void LocalTimeMethods(){
        LocalTime time = LocalTime.now();
        System.out.println(time);

        LocalTime specificTime = LocalTime.of(10, 30, 45);
        System.out.println("Specific time: " + specificTime);

        System.out.println("Hour: " + time.getHour());
        System.out.println("Minute: " + time.getMinute());
        System.out.println("Second: " + time.getSecond());
        System.out.println("Nano: " + time.getNano());
        System.out.println("Add two hours: " + time.plusHours(2));
        System.out.println("Subtract two hours: " + time.minusHours(2));
        System.out.println("Add two minutes: " + time.plusMinutes(2));
        System.out.println("Subtract two minutes: " + time.minusMinutes(2));
        System.out.println("Add two seconds: " + time.plusSeconds(2));
        System.out.println("Subtract two seconds: " + time.minusSeconds(2));
    }

    public void LocalDateTimeMethods(){

        // LocalDateTime class is a combination of LocalDate and LocalTime classes

        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println(dateTime);

        LocalDateTime specificDateTime = LocalDateTime.of(2025, 10, 25, 10, 30, 45);
        System.out.println("Specific date and time: " + specificDateTime);

        System.out.println("Year: " + dateTime.getYear());
        System.out.println("Month: " + dateTime.getMonth());
        System.out.println("Day of month: " + dateTime.getDayOfMonth()); // To get the day of the month from the dateTime object, we can use the getDayOfMonth() method. This method returns an integer value representing the day of the month (1-31) for the given dateTime object. For example, if the dateTime object represents October 25, 2025, then dateTime.getDayOfMonth() will return 25.
        System.out.println("Day of week: " + dateTime.getDayOfWeek()); // To get the day of the week from the dateTime object, we can use the getDayOfWeek() method. This method returns a DayOfWeek enum value representing the day of the week for the given dateTime object. For example, if the dateTime object represents October 25, 2025, which is a Saturday, then dateTime.getDayOfWeek() will return DayOfWeek.SATURDAY.
        System.out.println("Day of year: " + dateTime.getDayOfYear()); // To get the day of the year from the dateTime object, we can use the getDayOfYear() method. This method returns an integer value representing the day of the year (1-365 or 1-366 for leap years) for the given dateTime object. For example, if the dateTime object represents October 25, 2025, which is the 298th day of the year, then dateTime.getDayOfYear() will return 298.
        System.out.println("Hour: " + dateTime.getHour());
        System.out.println("Minute: " + dateTime.getMinute());
        System.out.println("Second: " + dateTime.getSecond());
        System.out.println("Nano: " + dateTime.getNano());
        System.out.println("Add two hours: " + dateTime.plusHours(2));
        System.out.println("Subtract two hours: " + dateTime.minusHours(2));
        System.out.println("Add two minutes: " + dateTime.plusMinutes(2));
        System.out.println("Subtract two minutes: " + dateTime.minusMinutes(2));
        System.out.println("Add two seconds: " + dateTime.plusSeconds(2));
        System.out.println("Subtract two seconds: " + dateTime.minusSeconds(2));    
        System.out.println("Add two days: " + dateTime.plusDays(2));
        System.out.println("Subtract two days: " + dateTime.minusDays(2));
        System.out.println("Add two months: " + dateTime.plusMonths(2));
        System.out.println("Subtract two months: " + dateTime.minusMonths(2));
        System.out.println("Add two years: " + dateTime.plusYears(2));
        System.out.println("Subtract two years: " + dateTime.minusYears(2));

    }

    public void PeriodMethods(){
        LocalDate starDate = LocalDate.of(2025, 10, 25);
        LocalDate enDate = LocalDate.now();

        Period period = Period.between(starDate, enDate);
        System.out.println("Period between two dates: " + period.getYears() + " years " + period.getMonths() + " months " + period.getDays() + " days");
    }

    public void DurationMethods(){
        LocalTime startTime = LocalTime.of(10, 30, 45);
        LocalTime endTime = LocalTime.now();

        Duration duration = Duration.between(startTime, endTime);
        System.out.println("Duration between two times: " + duration.toDays() + " days " + duration.toHours() + " hours " + duration.toMinutes() + " minutes," + duration.toSeconds() + " seconds " + duration.toMillis() + " milliseconds");
        System.out.println("Duration between two times: " + duration.toDays() + " days " + duration.toHours() + " hours " + duration.toMinutesPart() + " minutes, " + duration.toSecondsPart() + " seconds " + duration.toMillisPart() + " milliseconds");

    }   

    public void ChronoUnitMethods(){
        LocalDate startDate = LocalDate.of(2024, 10, 25);
        LocalDate endDate = LocalDate.now();

        LocalTime startTime = LocalTime.of(10, 30, 45);
        LocalTime endTime = LocalTime.now();

        long daysBetween = ChronoUnit.DAYS.between(startDate, endDate);
        long monthsBetween = ChronoUnit.MONTHS.between(startDate, endDate);
        long yearsBetween = ChronoUnit.YEARS.between(startDate, endDate);

        long hoursBetween = ChronoUnit.HOURS.between(startTime, endTime);
        long minutesBetween = ChronoUnit.MINUTES.between(startTime, endTime);
        long secondsBetween = ChronoUnit.SECONDS.between(startTime, endTime);

        System.out.println("Days between two dates: " + daysBetween);
        System.out.println("Months between two dates: " + monthsBetween);
        System.out.println("Years between two dates: " + yearsBetween);

        System.out.println("Hours between two times: " + hoursBetween);
        System.out.println("Minutes between two times: " + minutesBetween);
        System.out.println("Seconds between two times: " + secondsBetween);
    }

    public void dateAndTimeMethods(){
        LocalDate date = LocalDate.now();
        System.out.println(date);

        LocalDate specificdate = LocalDate.of(2025, 10, 25);
        System.out.println("Specific date: " + specificdate);


        LocalTime time = LocalTime.now();
        System.out.println(time);

        LocalTime specificTime = LocalTime.of(10, 30, 45);
        System.out.println("Specific time: " + specificTime);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String formattedDate = date.format(formatter);
        System.out.println("Formatted date: " + formattedDate); 

        System.out.println("Year: " + date.getYear());
        System.out.println("Month: " + date.getMonth());
        System.out.println("Day of month: " + date.getDayOfMonth());
        System.out.println("Day of week: " + date.getDayOfWeek());
        System.out.println("Day of year: " + date.getDayOfYear());  
        System.out.println("Is leap year: " + date.isLeapYear());
        System.out.println("Add two days: " + date.plusDays(2));
        System.out.println("Subtract two days: " + date.minusDays(2));
        System.out.println("Add two months: " + date.plusMonths(2));
        System.out.println("Subtract two months: " + date.minusMonths(2));  
        System.out.println("Add two years: " + date.plusYears(2));
        System.out.println("Subtract two years: " + date.minusYears(2));
    }


    public void scannerDemo(){
        Scanner input = new Scanner(System.in);

        System.out.println("Enter your age: ");
        int age = input.nextInt();
        input.nextLine();
        
        System.out.println("Enter your name: ");
        String name = input.nextLine();

        System.out.println("Your name is: " + name + " and your age is: " + age);

        input.close();
    }


}
