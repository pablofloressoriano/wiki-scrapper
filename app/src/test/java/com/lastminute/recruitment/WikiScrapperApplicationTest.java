package com.lastminute.recruitment;

import com.lastminute.recruitment.persistence.WikiPageRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("json")
class WikiScrapperApplicationTest {

    @Autowired
    private TestRestTemplate restTemplate;


    @Test
    void shouldReturn200WhenScrapJsonWikiPages() {
        String urlToScrap = "http://wikiscrapper.test/site1";
        org.springframework.http.ResponseEntity<Void> response =
                restTemplate.postForEntity("/wiki/scrap", urlToScrap, Void.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void shouldReturn404WhenRootPageDoesNotExist() {
        String urlToScrap = "http://wikiscrapper.test/inexistent";
        org.springframework.http.ResponseEntity<Void> response =
                restTemplate.postForEntity("/wiki/scrap", urlToScrap, Void.class);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}