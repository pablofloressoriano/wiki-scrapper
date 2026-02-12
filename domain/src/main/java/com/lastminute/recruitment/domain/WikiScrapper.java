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

        Set<String> discoveredUrls = new HashSet<>();
        Queue<String> pendingUrls = new LinkedList<>();

        discoveredUrls.add(firstPage.getSelfLink());

        enqueueNewLinks(firstPage.getLinks(), discoveredUrls, pendingUrls);

        while (!pendingUrls.isEmpty()) {
            String nextLink = pendingUrls.poll();
            reader.read(nextLink).ifPresent(page -> {
                store.save(page);

                enqueueNewLinks(page.getLinks(), discoveredUrls, pendingUrls);
            });
        }
    }

    private void enqueueNewLinks(List<String> links, Set<String> discoveredUrls, Queue<String> pendingUrls) {
        links.forEach(url -> {
            if (!discoveredUrls.contains(url)) {
                discoveredUrls.add(url);
                pendingUrls.add(url);
            }
        });
    }
}
