package org.skypro.skyshop.article;

import org.skypro.skyshop.search.Searchable;

import java.util.Objects;

public class Article implements Searchable {
    private final String articleName;
    private final String articleText;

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
        return this.articleName;
    }

    @Override
    public String getTypeSearchable() {
        return "ARTICLE";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Article article = (Article) o;
        return Objects.equals(articleName, article.articleName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(articleName);
    }
}
