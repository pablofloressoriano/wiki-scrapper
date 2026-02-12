package com.lastminute.recruitment.rest;

import com.lastminute.recruitment.domain.WikiScrapper;
import com.lastminute.recruitment.domain.error.WikiPageNotFound;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WikiScrapperResourceTest {
    @Mock
    private WikiScrapper wikiScrapper;

    @Test
    void shouldReturn200WhenScrapSucceeds() {
        WikiScrapperResource resource = new WikiScrapperResource(wikiScrapper);
        String link = "http://wikiscrapper.test/site1";

        org.springframework.http.ResponseEntity<Void> response =
                resource.scrapWikipedia(link);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void shouldReturn404WhenScrapFails() {
        WikiScrapperResource resource = new WikiScrapperResource(wikiScrapper);
        String link = "http://wikiscrapper.test/inexistent";
        doThrow(new WikiPageNotFound(link)).when(wikiScrapper).scrap(link);

        org.springframework.http.ResponseEntity<Void> response =
                resource.scrapWikipedia(link);
        assertEquals(404, response.getStatusCodeValue());
    }

}