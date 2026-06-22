package org.skypro.skyshop.article;

import org.skypro.skyshop.search.Searchable;

public class Article implements Searchable {
    String articleName;
    String articleText;

    public Article(String articleName, String articleText) {
        if ((articleName == null || articleName.isBlank()) || (articleText == null || articleText.isBlank())) {
            throw new IllegalArgumentException("Артикул должен иметь название и текст");
        }
        this.articleName = articleName;
        this.articleText = articleText;
    }

    @Override
    public String toString() {
        return articleName + "\n" + articleText;
    }

    @Override
    public String getNameSearchable() {
        if (this.articleName == null || this.articleName.isBlank()) {
            return null;
        } else {
            return articleName;
        }
    }

    @Override
    public String getSearchTerm() {
        return this.getNameSearchable();
    }

    @Override
    public String getTypeSearchable() {
        return "ARTICLE";
    }

}
