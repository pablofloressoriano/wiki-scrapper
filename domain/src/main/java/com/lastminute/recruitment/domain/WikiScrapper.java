package com.lastminute.recruitment.domain;

import com.lastminute.recruitment.domain.error.WikiPageNotFound;

public class WikiScrapper {

    private final WikiReader reader;
    private final WikiPageStore store;

    public WikiScrapper(WikiReader reader, WikiPageStore store) {
        this.reader = reader;
        this.store = store;
    }

    public void scrap(String link) {
        WikiPage page = reader.read(link)
                .orElseThrow(() -> new WikiPageNotFound(link));

        store.save(page);
    }
}
