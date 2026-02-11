package com.lastminute.recruitment.domain;

import com.lastminute.recruitment.domain.error.WikiPageNotFound;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class WikiScrapperTest {

    @Mock
    private WikiReader mockReader;

    @Mock
    private WikiPageStore mockStore;

    @Test
    void shouldScrapAndStoreOnePageWhenNoLinksFound() {
        WikiPage pageWithoutLinks = new WikiPage("Title", "Hi this is Pablo! :)",
                "http://wikiscrapper.test/site1", Collections.emptyList());

        WikiScrapper scrapper = new WikiScrapper(mockReader, mockStore);

        when(mockReader.read("http://wikiscrapper.test/site1")).thenReturn(Optional.of(pageWithoutLinks));

        scrapper.scrap("http://wikiscrapper.test/site1");

        verify(mockStore).save(pageWithoutLinks);
    }

    @Test
    void shouldThrowWikiPageNotFoundWhenRootPageDoesNotExist() {
        WikiScrapper scrapper = new WikiScrapper(mockReader, mockStore);

        when(mockReader.read("http://wikiscrapper.test/nonexistent")).thenReturn(Optional.empty());

        WikiPageNotFound exception =
                assertThrows(WikiPageNotFound.class, () -> scrapper.scrap("http://wikiscrapper.test/nonexistent"));

        assertTrue(exception.getMessage().contains("nonexistent"));;
    }

    /*
    * OTHER TEST CASES:
    * - shouldScrapAndStoreMultiplePagesWhenMultipleLinksFound
    * - shouldThrowWikiPageNotFoundWhenRootPageDoesNotExist
    * */

}