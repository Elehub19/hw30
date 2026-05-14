package org.skypro.skyshop.search;

public class SearchEngine {

    private final Searchable[] searchables;
    private int count = 0;

    public SearchEngine(int size) {
        this.searchables = new Searchable[size];
    }

    public void add(Searchable searchable) {
        if (count >= searchables.length) {
            return;
        }
        searchables[count++] = searchable;
    }

    public Searchable[] search(String text) {
        Searchable[] result = new Searchable[5];
        int foundCount = 0;

        for (int i = 0; i < count; i++) {
            Searchable searchable = searchables[i];

            if (searchable == null) {
                continue;
            }

            if (searchable.getSearchTerm().contains(text)) {
                result[foundCount++] = searchable;

                if (foundCount >= 5) {
                    break;
                }
            }
        }
        return result;
    }

    public Searchable findBestResult(String search) throws BestResultNotFound {
        Searchable bestResult = null;
        int maxCount = 0;

        for (int i = 0; i < searchables.length; i++) {
            Searchable searchable = searchables[i];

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