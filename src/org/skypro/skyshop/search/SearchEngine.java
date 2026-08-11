package org.skypro.skyshop.search;

import java.util.Map;
import java.util.TreeMap;


public class SearchEngine implements Searchable {
    private Map<String, Searchable> mapSearchable = new TreeMap<>();

    public SearchEngine() {
        this.mapSearchable = new TreeMap<>();
    }

    public boolean addSearchable(Searchable searchableItem) {
        boolean result = false;
        try {
            mapSearchable.put(searchableItem.getNameSearchable(), searchableItem);
            result = true;
        } catch (Exception e) {
            result = false;
        }
        return result;
    }

    public TreeMap<String, Searchable> search(String query) {
        TreeMap<String, Searchable> resultSearch = new TreeMap<>();
        if (this.mapSearchable == null || query == null) {
            return resultSearch;
        } else {
            resultSearch.computeIfAbsent(query, k -> mapSearchable.get(k));
        }
        return resultSearch;
    }

    public Searchable bestSearchable(String search) throws BestResultNotFound {
        int count;
        int index;
        int countBestResult = 0;
        Searchable bestResult = null;

        for (Map.Entry<String, Searchable> searchableMap : mapSearchable.entrySet()) {
            count = 0;
            index = 0;
            int indexSubString = searchableMap.getValue().getSearchTerm().indexOf(search, index);
            while (indexSubString != -1) {
                count++;
                index = indexSubString + search.length();
                indexSubString = searchableMap.getValue().getSearchTerm().indexOf(search, index);
            }
            if (count > countBestResult) {
                bestResult = searchableMap.getValue();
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


