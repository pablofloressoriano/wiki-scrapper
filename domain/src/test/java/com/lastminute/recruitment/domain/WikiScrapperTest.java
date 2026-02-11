package com.lastminute.recruitment.domain;

import com.lastminute.recruitment.domain.error.WikiPageNotFound;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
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

    @Test
    void shouldScrapAndStoreMultiplePagesWhenMultipleLinksFound() {
        WikiPage page1 = new WikiPage("Page1", "content1",
                "http://wikiscrapper.test/site1",
                List.of("http://wikiscrapper.test/site2", "http://wikiscrapper.test/site3")
        );

        WikiPage page2 = new WikiPage("Page2", "content2",
                "http://wikiscrapper.test/site2",
                List.of()
        );

        WikiPage page3 = new WikiPage("Page3", "content3",
                "http://wikiscrapper.test/site3",
                List.of()
        );

        when(mockReader.read("http://wikiscrapper.test/site1")).thenReturn(Optional.of(page1));
        when(mockReader.read("http://wikiscrapper.test/site2")).thenReturn(Optional.of(page2));
        when(mockReader.read("http://wikiscrapper.test/site3")).thenReturn(Optional.of(page3));

        WikiScrapper scrapper = new WikiScrapper(mockReader, mockStore);
        scrapper.scrap("http://wikiscrapper.test/site1");

        verify(mockStore).save(page1);
        verify(mockStore).save(page2);
        verify(mockStore).save(page3);
    }

    /*
    * OTHER TEST CASES:
    * - shouldScrapAndStoreMultiplePagesWhenMultipleLinksFound
    * - shouldThrowWikiPageNotFoundWhenRootPageDoesNotExist
    * */

}