/**
* Simple LTU Airport AD Management System.
* LTU username: danvon-5
**/

import java.util.Scanner;

public class Main {

    public static final Scanner SCANNER = new Scanner(System.in);

    public static void main(final String[] args) {

        final int maxFlights = 100;

        String[] arrivalFlightNumbers = new String[maxFlights];
        String[] arrivalOrigins = new String[maxFlights];
        String[] arrivalScheduledTimes = new String[maxFlights];
        String[] arrivalActualTimes = new String[maxFlights];
        int arrivalCount = 0;

        String[] departureFlightNumbers = new String[maxFlights];
        String[] departureDestinations = new String[maxFlights];
        String[] departureScheduledTimes = new String[maxFlights];
        String[] departureActualTimes = new String[maxFlights];
        int departureCount = 0;

        String option = "";

        while (!option.equals("q")) {

            printMenu();

            System.out.print("> Enter your option: ");
            option = SCANNER.nextLine();

            if (option.equals("1")) {
                arrivalCount = registerScheduledArrival(
                        arrivalFlightNumbers, arrivalOrigins,
                        arrivalScheduledTimes, arrivalCount,
                        departureFlightNumbers, departureCount
                );
            } else if (option.equals("2")) {
                departureCount = registerScheduledDeparture(
                        departureFlightNumbers, departureDestinations,
                        departureScheduledTimes, departureCount,
                        arrivalFlightNumbers, arrivalCount
                );
            } else if (option.equals("3")) {
                registerActualArrival(arrivalFlightNumbers, arrivalOrigins, arrivalActualTimes, arrivalCount);
            } else if (option.equals("4")) {
                registerActualDeparture(departureFlightNumbers, departureDestinations, departureActualTimes, departureCount);
            } else if (option.equals("5")) {
                printSummary(
                        arrivalFlightNumbers, arrivalOrigins,
                        arrivalScheduledTimes, arrivalActualTimes, arrivalCount,
                        departureFlightNumbers, departureDestinations,
                        departureScheduledTimes, departureActualTimes, departureCount
                );
            } else if (!option.equals("q")) {
                System.out.println("Invalid option");
            }
        }
    }

    public static void printMenu() {
        System.out.println("# LTU Airport AD Management System");
        System.out.println("1. Register the scheduled arrival");
        System.out.println("2. Register the scheduled departure");
        System.out.println("3. Register the actual arrival of a flight");
        System.out.println("4. Register the actual departure of a flight");
        System.out.println("5. Print operations summary");
        System.out.println("q. End program");
    }

    public static int registerScheduledArrival(
            final String[] flightNumbers, final String[] origins,
            final String[] arrivalTimes, final int count,
            final String[] departureFlightNumbers, final int departureCount) {

        System.out.print("> Enter flight number: ");
        String flightNumber = SCANNER.nextLine();

        if (!isValidFlightNumber(flightNumber)) {
            System.out.println("Invalid flight number format");
            return count;
        }

        if (flightExists(flightNumbers, count, flightNumber)
                || flightExists(departureFlightNumbers, departureCount, flightNumber)) {
            System.out.println("Flight number already exists");
            return count;
        }

        System.out.print("> Enter airport of origin: ");
        String origin = SCANNER.nextLine();

        System.out.print("> Enter scheduled time of arrival: ");
        String time = SCANNER.nextLine();

        if (!isValidTime(time)) {
            System.out.println("Invalid time format");
            return count;
        }

        flightNumbers[count] = flightNumber;
        origins[count] = origin;
        arrivalTimes[count] = time;

        System.out.println(
                "Arrival of flight " + flightNumber
                + " from " + origin
                + " is scheduled for " + time + "."
        );

        return count + 1;
    }

    public static int registerScheduledDeparture(
            final String[] flightNumbers, final String[] destinations,
            final String[] departureTimes, final int count,
            final String[] arrivalFlightNumbers, final int arrivalCount) {

        System.out.print("> Enter flight number: ");
        String flightNumber = SCANNER.nextLine();

        if (!isValidFlightNumber(flightNumber)) {
            System.out.println("Invalid flight number format");
            return count;
        }

        if (flightExists(flightNumbers, count, flightNumber)
                || flightExists(arrivalFlightNumbers, arrivalCount, flightNumber)) {
            System.out.println("Flight number already exists");
            return count;
        }

        System.out.print("> Enter destination airport: ");
        String destination = SCANNER.nextLine();

        System.out.print("> Enter scheduled time of arrival: ");
        String time = SCANNER.nextLine();

        if (!isValidTime(time)) {
            System.out.println("Invalid time format");
            return count;
        }

        flightNumbers[count] = flightNumber;
        destinations[count] = destination;
        departureTimes[count] = time;

        System.out.println(
                "Departure of flight " + flightNumber
                + " to " + destination
                + " is scheduled for " + time + "."
        );

        return count + 1;
    }

    public static void registerActualArrival(
            final String[] flightNumbers, final String[] origins,
            final String[] actualTimes, final int count) {

        System.out.print("> Enter flight number for arriving flight: ");
        String flightNumber = SCANNER.nextLine();

        int index = findFlightIndex(flightNumbers, count, flightNumber);
        if (index == -1) {
            System.out.println("Flight number does not exist");
            return;
        }

        System.out.print("> Enter actual time of arrival: ");
        String time = SCANNER.nextLine();

        if (!isValidTime(time)) {
            System.out.println("Invalid time format");
            return;
        }

        actualTimes[index] = time;
        System.out.println("Flight " + flightNumber + " from " + origins[index] + " has arrived at " + time + ".");
    }

    public static void registerActualDeparture(
            final String[] flightNumbers, final String[] destinations,
            final String[] actualTimes, final int count) {

        System.out.print("> Enter flight number for departing flight: ");
        String flightNumber = SCANNER.nextLine();

        int index = findFlightIndex(flightNumbers, count, flightNumber);
        if (index == -1) {
            System.out.println("Flight number does not exist");
            return;
        }

        System.out.print("> Enter actual time of departure: ");
        String time = SCANNER.nextLine();

        if (!isValidTime(time)) {
            System.out.println("Invalid time format");
            return;
        }

        actualTimes[index] = time;
        System.out.println("Flight " + flightNumber + " to " + destinations[index] + " has departed at " + time + ".");
    }

    public static void printSummary(
            final String[] arrFlights, final String[] arrOrigins,
            final String[] arrScheduled, final String[] arrActual, final int arrCount,
            final String[] depFlights, final String[] depDestinations,
            final String[] depScheduled, final String[] depActual, final int depCount) {

        int[] arrOrder = sortByTime(arrScheduled, arrCount);
        int[] depOrder = sortByTime(depScheduled, depCount);

        System.out.println("LTU Airport operations summary:");
        System.out.println("Arrivals:");
        System.out.println("Flight     From            STA        ATA        ");
        for (int i = 0; i < arrCount; i++) {
            int idx = arrOrder[i];
            String actual = arrActual[idx] != null ? arrActual[idx] : "";
            String line = String.format("%-11s%-16s%-11s%s", arrFlights[idx], arrOrigins[idx], arrScheduled[idx], actual).stripTrailing();
            System.out.println(line);
        }

        System.out.println("Departures:");
        System.out.println("Flight     To              STD        ATD");
        for (int i = 0; i < depCount; i++) {
            int idx = depOrder[i];
            String actual = depActual[idx] != null ? depActual[idx] : "";
            String line = String.format("%-11s%-16s%-11s%s", depFlights[idx], depDestinations[idx], depScheduled[idx], actual).stripTrailing();
            System.out.println(line);
        }

        int totalFlights = arrCount + depCount;
        int delayedFlights = 0;

        for (int i = 0; i < arrCount; i++) {
            if (arrActual[i] != null && timeToMinutes(arrActual[i]) > timeToMinutes(arrScheduled[i])) {
                delayedFlights++;
            }
        }
        for (int i = 0; i < depCount; i++) {
            if (depActual[i] != null && timeToMinutes(depActual[i]) > timeToMinutes(depScheduled[i])) {
                delayedFlights++;
            }
        }

        System.out.println("Total number of flights: " + totalFlights);
        System.out.println("Total number of delayed flights: " + delayedFlights);
    }

    public static int[] sortByTime(final String[] times, final int count) {
        int[] order = new int[count];
        for (int i = 0; i < count; i++) {
            order[i] = i;
        }
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (timeToMinutes(times[order[j]]) > timeToMinutes(times[order[j + 1]])) {
                    int temp = order[j];
                    order[j] = order[j + 1];
                    order[j + 1] = temp;
                }
            }
        }
        return order;
    }

    public static int timeToMinutes(final String time) {
        int hours = Integer.parseInt(time.substring(0, 2));
        int minutes = Integer.parseInt(time.substring(3, 5));
        return hours * 60 + minutes;
    }

    public static boolean isValidFlightNumber(final String flightNumber) {
        if (flightNumber.length() != 5) {
            return false;
        }
        char first = flightNumber.charAt(0);
        char second = flightNumber.charAt(1);
        if (!Character.isUpperCase(first) || !Character.isUpperCase(second)) {
            return false;
        }
        for (int i = 2; i < 5; i++) {
            if (!Character.isDigit(flightNumber.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isValidTime(final String time) {
        if (time.length() != 5) {
            return false;
        }
        if (time.charAt(2) != ':') {
            return false;
        }
        String hoursString = time.substring(0, 2);
        String minutesString = time.substring(3, 5);
        int hours;
        int minutes;
        try {
            hours = Integer.parseInt(hoursString);
            minutes = Integer.parseInt(minutesString);
        } catch (NumberFormatException e) {
            return false;
        }
        return hours >= 0 && hours <= 23 && minutes >= 0 && minutes <= 59;
    }

    public static boolean flightExists(
            final String[] flightNumbers, final int count, final String flightNumber) {
        return findFlightIndex(flightNumbers, count, flightNumber) != -1;
    }

    public static int findFlightIndex(
            final String[] flightNumbers, final int count, final String flightNumber) {
        for (int i = 0; i < count; i++) {
            if (flightNumbers[i].equals(flightNumber)) {
                return i;
            }
        }
        return -1;
    }
}