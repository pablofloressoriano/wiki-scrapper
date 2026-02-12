package com.lastminute.recruitment.client;

import com.lastminute.recruitment.domain.WikiPage;
import org.junit.jupiter.api.Test;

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
        assertEquals(result.get().getTitle(), "Site 1");
        assertEquals(result.get().getSelfLink(), "http://wikiscrapper.test/site1");
        assertEquals(result.get().getContent(), "Content1");
        assertEquals(result.get().getLinks(), Collections.emptyList());


    }

    @Test
    void shouldReturnVoidOptionalWhenHtmnlDoesNotExist() {
        HtmlWikiClient client = new HtmlWikiClient();
        String urlToScrap = "http://wikiscrapper.test/inexistent";
        Optional<WikiPage> result = client.read(urlToScrap);

        assertTrue(result.isEmpty());
    }
}