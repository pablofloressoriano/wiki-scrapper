package com.lastminute.recruitment.client;

import com.lastminute.recruitment.domain.WikiPage;
import com.lastminute.recruitment.domain.error.WikiPageParseException;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Node;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class HtmlWikiClient {
    // this should have a method that returns a Html representation of a Wikipedia page

    public Optional<WikiPage> read(String url) {
        Optional<WikiPage> result = Optional.empty();
        String filename = extractFilename(url);

        InputStream inputStream = getClass().getResourceAsStream("/wikiscrapper/" + filename);

        if (inputStream == null) {
            return Optional.empty();
        }

        try {
            Document document = Jsoup.parse(inputStream, "UTF-8", "");
            return Optional.of(buildWikiPage(document));
        } catch (IOException e) {
            throw new WikiPageParseException(url, e.getMessage());
        }
    }

    private WikiPage buildWikiPage(Document document) {
        String title = document.title();
        String content = document.select("p.content").text();
        String selfLink = document.select("meta").attr("selfLink");

        List<String> links = document.select("ul.links a[href]").stream()
                .map(elem -> elem.attr("abs:href"))
                .toList();

        return new WikiPage(title, content, selfLink, links);
    }

    private String extractFilename(String url) {
        String cleanUrl = url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
        String[] parts = cleanUrl.split("/");
        return parts[parts.length - 1] + ".html";
    }
}
