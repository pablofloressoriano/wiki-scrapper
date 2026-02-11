package com.lastminute.recruitment.domain;

import com.lastminute.recruitment.domain.error.WikiPageNotFound;

import java.util.*;

public class WikiScrapper {

    private final WikiReader reader;
    private final WikiPageStore store;

    public WikiScrapper(WikiReader reader, WikiPageStore store) {
        this.reader = reader;
        this.store = store;
    }

    public void scrap(String link) {
        WikiPage firstPage = reader.read(link)
                .orElseThrow(() -> new WikiPageNotFound(link));

        store.save(firstPage);

        Set<String> visitedUrls = new HashSet<>();
        Queue<String> urlsToVisit = new LinkedList<>();

        visitedUrls.add(firstPage.getSelfLink());

        firstPage.getLinks().forEach(url -> {
            if (!visitedUrls.contains(url)) {
                visitedUrls.add(url);
                urlsToVisit.add(url);
            }
        });

        while (!urlsToVisit.isEmpty()) {
            String nextLink = urlsToVisit.poll();
            reader.read(nextLink).ifPresent(page -> {
                store.save(page);

                page.getLinks().forEach(url -> {
                    if (!visitedUrls.contains(url)) {
                        visitedUrls.add(url);
                        urlsToVisit.add(url);
                    }
                });
            });
        }
    }
}
