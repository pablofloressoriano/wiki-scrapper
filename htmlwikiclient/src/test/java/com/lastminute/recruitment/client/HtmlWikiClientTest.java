package com.lastminute.recruitment.client;

import com.lastminute.recruitment.domain.WikiPage;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
class HtmlWikiClientTest {

    @Test
    void shouldReturnWikipageWhenHtmlExists() {
        HtmlWikiClient client = new HtmlWikiClient();
        String urlToScrap = "http://wikiscrapper.test/site1";
        Optional<WikiPage> result = client.read(urlToScrap);

        assertTrue(result.isPresent());
    }

    @Test
    void shouldExtractHtmlData() {
        HtmlWikiClient client = new HtmlWikiClient();
        String urlToScrap = "http://wikiscrapper.test/site2";
        Optional<WikiPage> result = client.read(urlToScrap);

        assertTrue(result.isPresent());
        assertEquals("Site 2", result.get().getTitle());
        assertEquals("http://wikiscrapper.test/site2", result.get().getSelfLink());
        assertEquals("Content 2", result.get().getContent());
        assertEquals(result.get().getLinks(),
                Arrays.asList("http://wikiscrapper.test/site4","http://wikiscrapper.test/site5"));
    }

    @Test
    void shouldReturnVoidOptionalWhenHtmlDoesNotExist() {
        HtmlWikiClient client = new HtmlWikiClient();
        String urlToScrap = "http://wikiscrapper.test/inexistent";
        Optional<WikiPage> result = client.read(urlToScrap);

        assertTrue(result.isEmpty());
    }
}