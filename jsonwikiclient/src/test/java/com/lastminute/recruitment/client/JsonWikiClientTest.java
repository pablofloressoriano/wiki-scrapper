package com.lastminute.recruitment.client;

import com.lastminute.recruitment.domain.WikiPage;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class JsonWikiClientTest {
    @Test
    void shouldExtractHtmlData() {
        JsonWikiClient client = new JsonWikiClient();
        String urlToScrap = "http://wikiscrapper.test/site2";
        Optional<WikiPage> result = client.read(urlToScrap);

        assertTrue(result.isPresent());
        assertEquals("Site 2", result.get().getTitle());
        assertEquals("http://wikiscrapper.test/site2", result.get().getSelfLink());
        assertEquals("Content 2", result.get().getContent());
        assertEquals(List.of(
                "http://wikiscrapper.test/site4",
                "http://wikiscrapper.test/site5"
        ), result.get().getLinks());
    }

    @Test
    void shouldReturnVoidOptionalWhenHtmlDoesNotExist() {
        JsonWikiClient client = new JsonWikiClient();
        String urlToScrap = "http://wikiscrapper.test/inexistent";
        Optional<WikiPage> result = client.read(urlToScrap);

        assertTrue(result.isEmpty());
    }
}