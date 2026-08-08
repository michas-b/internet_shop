package org.skypro.skyshop.search;

import org.skypro.skyshop.product.Product;

import java.util.LinkedList;


public class SearchEngine implements Searchable {
    private final LinkedList<Searchable> arreySearchable;


    public SearchEngine() {
        this.arreySearchable = new LinkedList<>();
    }

    public LinkedList<Searchable> search(String query) {
        LinkedList<Searchable> resultSearch = new LinkedList<>();
        if (arreySearchable == null || query == null) {
            return resultSearch;
        } else {
            for (Searchable searchable : arreySearchable) {
                if (query.contains(searchable.getSearchTerm())) {
                    resultSearch.add(searchable);
                }
            }
        }
        return resultSearch;
    }

    public boolean addSearchable(Searchable searchableItem) {
        boolean result = false;
        try {
            this.arreySearchable.add(searchableItem);
            result = true;
        } catch (Exception e) {
            result = false;
        }
        return result;
    }

    public Searchable bestSearchable(String search) throws BestResultNotFound {
        int count;
        int index;
        int countBestResult = 0;
        Searchable bestResult = null;

        for (Searchable searchable : arreySearchable) {
            count = 0;
            index = 0;
            int indexSubString = searchable.getSearchTerm().indexOf(search, index);
            while (indexSubString != -1) {
                count++;
                index = indexSubString + search.length();
                indexSubString = searchable.getSearchTerm().indexOf(search, index);
            }
            if (count > countBestResult) {
                bestResult = searchable;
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


