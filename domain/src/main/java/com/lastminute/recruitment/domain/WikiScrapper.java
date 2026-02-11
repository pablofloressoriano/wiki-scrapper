package com.lastminute.recruitment.domain;

public class WikiScrapper {

    private final WikiReader reader;
    private final WikiPageStore store;

    public WikiScrapper(WikiReader reader, WikiPageStore store) {
        this.reader = reader;
        this.store = store;
    }

    public void scrap(String link) {
        reader.read(link).ifPresent(store::save);
        //If read returns empty, return 404
    }
}
