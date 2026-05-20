package org.skypro.skyshop.search;

import org.skypro.skyshop.exception.BestResultNotFound;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class SearchEngine {

    private final Map<String, Searchable> searchables = new HashMap<>();

    public void add(Searchable searchable) {
        searchables.put(searchable.getName(), searchable);
    }

    public Map<String, Searchable> search(String text) {

        Map<String, Searchable> result = new TreeMap<>();

        for (Searchable searchable : searchables.values()) {

            if (searchable == null) {
                continue;
            }

            if (searchable.getSearchTerm().contains(text)) {
                result.put(searchable.getName(), searchable);
            }
        }

        return result;
    }

    public Searchable findBestResult(String search) throws BestResultNotFound {

        Searchable bestResult = null;
        int maxCount = 0;

        for (Searchable searchable : searchables.values()) {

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
