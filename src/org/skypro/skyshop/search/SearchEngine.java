package org.skypro.skyshop.search;

import org.skypro.skyshop.exception.BestResultNotFound;
import java.util.LinkedList;
import java.util.List;

public class SearchEngine {

    private final List<Searchable> searchables = new LinkedList<>();

    public void add(Searchable searchable) {
        searchables.add(searchable);
    }

    public List<Searchable> search(String text) {

        List<Searchable> result = new LinkedList<>();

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