package com.lastminute.recruitment.client;

import com.lastminute.recruitment.domain.WikiPage;
import com.lastminute.recruitment.domain.WikiReader;
import com.lastminute.recruitment.domain.error.WikiPageParseException;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Optional;

public class HtmlWikiClient implements WikiReader {

    @Override
    public Optional<WikiPage> read(String url) {
        String filename = extractFilename(url);

        InputStream inputStream = getClass().getResourceAsStream("/wikiscrapper/" + filename);

        if (inputStream == null) {
            return Optional.empty();
        }

        try {
            Document document = Jsoup.parse(inputStream, "UTF-8", "");
            return Optional.of(buildWikiPage(document));
        } catch (IOException e) {
            throw new WikiPageParseException(url, e);
        }
    }

    private WikiPage buildWikiPage(Document document) {
        return new WikiPage(document.title(),
                extractContent(document),
                extractSelfLink(document),
                extractLinks(document));
    }

    private List<String> extractLinks(Document document) {
        return document.select("ul.links a[href]").stream()
                .map(elem -> elem.attr("abs:href"))
                .toList();
    }

    private String extractSelfLink(Document document) {
        return document.select("meta").attr("selfLink");
    }

    private String extractContent(Document document) {
        return document.select("p.content").text();
    }

    private String extractFilename(String url) {
        String cleanUrl = url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
        String[] parts = cleanUrl.split("/");
        return parts[parts.length - 1] + ".html";
    }
}
