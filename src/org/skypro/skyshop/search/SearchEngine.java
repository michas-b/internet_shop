package org.skypro.skyshop.search;

import java.util.*;


public class SearchEngine implements Searchable {
    private Set<Searchable> setSearchable = new HashSet<>();

    public SearchEngine() {
        this.setSearchable = new HashSet<>();
    }

    public boolean addSearchable(Searchable searchableItem) {
        boolean result = false;
        try {
            if (!setSearchable.contains(searchableItem)) {
                this.setSearchable.add(searchableItem);
                result = true;
            }
        } catch (Exception e) {
            result = false;
        }
        return result;
    }

    public TreeSet<Searchable> search(String query) {
        TreeSet<Searchable> resultSearch = new TreeSet<>((s1, s2) -> {
            int searchableLength = Integer.compare(s2.getNameSearchable().length(), s1.getNameSearchable().length());
            if (searchableLength == 0) {
               return s1.getNameSearchable().compareTo(s2.getNameSearchable());
            }
            else {
            return searchableLength;
            }
        });
        if (this.setSearchable == null || query == null) {
            return resultSearch;
        } else {
            for (Searchable searchableItem : this.setSearchable) {
                if (searchableItem.getNameSearchable().equals(query)) {
                    resultSearch.add(searchableItem);
                }
            }
        }
        return resultSearch;
    }

    public Searchable bestSearchable(String search) throws BestResultNotFound {
        int count;
        int index;
        int countBestResult = 0;
        Searchable bestResult = null;

        for (Searchable searchableItem : this.setSearchable) {
            count = 0;
            index = 0;
            int indexSubString = searchableItem.getSearchTerm().indexOf(search, index);
            while (indexSubString != -1) {
                count++;
                index = indexSubString + search.length();
                indexSubString = searchableItem.getSearchTerm().indexOf(search, index);
            }
            if (count > countBestResult) {
                bestResult = searchableItem;
                countBestResult++;
            }
        }
        if (bestResult == null) {
            throw new BestResultNotFound("По запросу [" + search + "] не найдено совпадений");
        } else {
            return bestResult;
        }
    }

    @Override
    public String getSearchTerm() {
        return "";
    }

    @Override
    public String getTypeSearchable() {
        return "";
    }

    @Override
    public String getNameSearchable() {
        return "";
    }

    @Override
    public String getStringRepresentation() {
        return Searchable.super.getStringRepresentation();
    }


}


