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
}