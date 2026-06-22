package org.skypro.skyshop.search;

public interface Searchable {

    String getSearchTerm();

    String getTypeSearchable();

    String getNameSearchable();

    default String getStringRepresentation() {
        return this.getNameSearchable() + "-" + this.getTypeSearchable();
    }
}
