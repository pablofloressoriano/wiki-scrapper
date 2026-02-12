package com.lastminute.recruitment.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lastminute.recruitment.domain.WikiPage;
import com.lastminute.recruitment.domain.WikiReader;
import com.lastminute.recruitment.domain.error.WikiPageParseException;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Optional;

public class JsonWikiClient implements WikiReader {

    private final ObjectMapper objectMapper;

    public JsonWikiClient() {
        this.objectMapper = new ObjectMapper();
    }

    @Override
    public Optional<WikiPage> read(String url) {
        String filename = extractFilename(url);
        InputStream inputStream = getClass().getResourceAsStream("/wikiscrapper/" + filename);

        if (inputStream == null) {
            return Optional.empty();
        }

        try {
            WikiPageDto dto = objectMapper.readValue(inputStream, WikiPageDto.class);
            WikiPage page = convertToWikiPage(dto);
            return Optional.of(page);
        } catch (IOException e) {
            throw new WikiPageParseException(url, e);
        }
    }

    private String extractFilename(String url) {
        String cleanUrl = url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
        String[] parts = cleanUrl.split("/");
        return parts[parts.length - 1] + ".json";
    }

    private WikiPage convertToWikiPage(WikiPageDto dto) {
        return new WikiPage(
                dto.getTitle(),
                dto.getContent(),
                dto.getSelfLink(),
                dto.getLinks()
        );
    }

    private static class WikiPageDto {
        private String title;
        private String content;
        private String selfLink;
        private List<String> links;

        public String getTitle() { return title; }

        public String getContent() { return content; }

        public String getSelfLink() { return selfLink; }

        public List<String> getLinks() { return links; }
    }
}
