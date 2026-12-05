package com.heg.binarySearch;

public class P022_AllocateMinimumPages {

	public static int allocateMinimumPages(int[] pages, int students) {

		if (pages.length == 0 || students <= 0 || students > pages.length) {
			return -1;
		}
		int minPages = 0;
		int maxPages = 0;

		for (int i = 0; i < pages.length; i++) {
			minPages = Math.max(minPages, pages[i]);
			maxPages += pages[i];
		}

		int answer = maxPages;

		while (minPages <= maxPages) {
			int maxPagesAllowed = minPages + (maxPages - minPages) / 2;
			int studentsRequired = 1;
			int pagesAllocated = 0;

			// Check how many students are required
			for (int i = 0; i < pages.length; i++) {
				if (pagesAllocated + pages[i] <= maxPagesAllowed) {
					pagesAllocated += pages[i];

				} else {
					studentsRequired++;
					pagesAllocated = pages[i];
				}
			}

			if (studentsRequired <= students) {
				answer = maxPagesAllowed;
				maxPages = maxPagesAllowed - 1;
			} else {
				minPages = maxPagesAllowed + 1;
			}
		}
		return answer;
	}

	public static void main(String[] args) {
		int[] pages = { 12, 34, 67, 90 };
		int students = 2;
		int result = allocateMinimumPages(pages, students);
		System.out.println("\nMinimum pages allocated: " + result);
	}

}
