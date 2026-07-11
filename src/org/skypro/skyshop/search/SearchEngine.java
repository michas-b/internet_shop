package org.skypro.skyshop.search;

public class SearchEngine implements Searchable {
    private final Searchable[] arreySearchable;

    public SearchEngine(int sizeSearchable) {
        if (sizeSearchable <= 0) {
            throw new IllegalArgumentException("Размер массива должен быть больше 0");
        }
        this.arreySearchable = new Searchable[sizeSearchable];
    }

    public Searchable[] search(String query) {
        Searchable[] resultSearch = new Searchable[5];
        int countResult = 0;
        for (int i = 0; i < this.arreySearchable.length; i++) {
            if (query == null || query.trim().isEmpty() || this.arreySearchable[i] == null) {
                resultSearch[countResult] = null;
            } else if (query.contains(this.arreySearchable[i].getSearchTerm())) {
                resultSearch[countResult] = this.arreySearchable[i];
                countResult++;
                if (countResult == 5) {
                    break;
                }
            }
        }
        return resultSearch;
    }

    public boolean addSearchable(Searchable searchableItem) {
        boolean result = false;
        if (searchableItem == null) {
            return false;
        }
        for (int i = 0; i <= this.arreySearchable.length - 1; i++) {
            if (this.arreySearchable[i] == null) {
                this.arreySearchable[i] = searchableItem;
                result = true;
                break;
            }
        }
        return result;
    }

    public Searchable bestSearchable(String search) throws BestResultNotFound {
        int count;
        int index;
        int countBestResult = 0;
        int indexBestResult = 0;

        for (int i = 0; i < this.arreySearchable.length; i++) {

            if (search == null || this.arreySearchable[i] == null) {
                continue;
            } else {
                count = 0;
                index = 0;
                int indexSubString = this.arreySearchable[i].getSearchTerm().indexOf(search, index);
                while (indexSubString != -1) {
                    count++;
                    index = indexSubString + search.length();
                    indexSubString = this.arreySearchable[i].getSearchTerm().indexOf(search, index);
                }
                if (count > countBestResult) {
                    indexBestResult = i;
                    countBestResult++;
                }
            }
        }
        if (indexBestResult == 0) {
            throw new BestResultNotFound("По запросу [" + search + "] не найдено совпадений");
        } else {
            return this.arreySearchable[indexBestResult];
        }
    }

    //тест
    public void printSearchable() {
        for (int i = 0; i < this.arreySearchable.length; i++) {
            System.out.println("[ " + this.arreySearchable[i].getSearchTerm() + "]");
        }
    }

    //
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


