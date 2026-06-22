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
        for (int i = 0; i < 4; i++) {
            if (query == null || query.trim().isEmpty()) {
                resultSearch[i] = null;
            }
            else if (query.contains(this.arreySearchable[i].getSearchTerm())) {
                resultSearch[i] = this.arreySearchable[i];
            }
        }
        return resultSearch;
    }

    public boolean addSearchable(Searchable searchableItem) {
        if (searchableItem == null) {
            return false;
        }
        for (int i = 0; i <= this.arreySearchable.length - 1; i++) {
            if (this.arreySearchable[i] == null) {
                this.arreySearchable[i] = searchableItem;
                break;
            }
        }
        return true;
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


