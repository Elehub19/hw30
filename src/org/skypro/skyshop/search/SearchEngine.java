package org.skypro.skyshop.search;

import org.skypro.skyshop.exception.BestResultNotFound;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class SearchEngine {

    private final Set<Searchable> searchables = new HashSet<>();

    public void add(Searchable searchable) {
        searchables.add(searchable);
    }

    public Set<Searchable> search(String text) {
        Set<Searchable> result = new TreeSet<>(new SearchableComparator());

        for (Searchable searchable : searchables) {
            if (searchable == null) {
                continue;
            }

            if (searchable.getSearchTerm().contains(text)) {
                result.add(searchable);
            }
        }

        return result;
    }

    public Searchable findBestResult(String search) throws BestResultNotFound {
        Searchable bestResult = null;
        int maxCount = 0;

        for (Searchable searchable : searchables) {
            if (searchable == null) {
                continue;
            }

            int countMatches = countMatches(searchable.getSearchTerm(), search);

            if (countMatches > maxCount) {
                maxCount = countMatches;
                bestResult = searchable;
            }
        }

        if (bestResult == null) {
            throw new BestResultNotFound(search);
        }

        return bestResult;
    }

    private int countMatches(String text, String search) {
        int count = 0;
        int index = 0;
        int foundIndex = text.indexOf(search, index);

        while (foundIndex != -1) {
            count++;
            index = foundIndex + search.length();
            foundIndex = text.indexOf(search, index);
        }

        return count;
    }
}
