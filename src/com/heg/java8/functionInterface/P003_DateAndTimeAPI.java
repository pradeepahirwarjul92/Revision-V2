package com.heg.java8.functionInterface;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class P003_DateAndTimeAPI {
	public static void main(String[] args) {

		System.out.println("\nQ1. Find the current date using LocalDate");
		LocalDate date = LocalDate.now();
		System.out.println(date);

		System.out.println("\nQ2. Find the current time using LocalTime");
		LocalTime time = LocalTime.now();
		System.out.println(time);

		System.out.println("\nQ3. Calculate the difference between two dates");
		LocalDate start = LocalDate.of(2020, 1, 1);
		LocalDate end = LocalDate.of(2025, 1, 1);

		Period p = Period.between(start, date);
		System.out.println(p);
		System.out.println(p.getYears());
		System.out.println(p.getMonths());
		System.out.println(p.getDays());

		long days = ChronoUnit.DAYS.between(start, end);
		System.out.println(days);

		System.out.println("\nQ4. Add days and months to a date");
		LocalDate date1 = LocalDate.of(2025, 1, 10);

		LocalDate newDate = date1.plusDays(5);
		System.out.println(newDate);

		LocalDate newMonth = date1.plusMonths(2);
		System.out.println(newMonth);

		System.out.println("\nQ5. Format a date into a String");

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
		String result = date.format(formatter);
		System.out.println(result);
		System.out.println("Remember: DateTimeFormatter formats a date into a String.");

		System.out.println("\nQ6. Convert String into LocalDate");
		String strDate = "13-11-2026";
		DateTimeFormatter formatterV1 = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		LocalDate dateResult = LocalDate.parse(strDate, formatterV1);
		System.out.println(dateResult);

		System.out.println("\nQ7. Find the day of the week");
		System.out.println(date.getDayOfWeek());

		System.out.println("\nQ8. Calculate employee experience using joining date");
		LocalDate joiningDate = LocalDate.of(2022, 1, 12);

		LocalDate currentDate = LocalDate.now();

		Period experience = Period.between(joiningDate, currentDate);

		System.out.println("Years: " + experience.getYears());

		System.out.println("Months: " + experience.getMonths());

		System.out.println("Days: " + experience.getDays());

	}

}
