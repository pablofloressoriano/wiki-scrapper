package com.lastminute.recruitment.domain;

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

    @org.junit.jupiter.api.Test
    void shouldScrapAndStoreOnePageWhenNoLinksFound() {
        WikiPage pageWithoutLinks = new WikiPage("Title", "Hi this is Pablo! :)",
                "http://wikiscrapper.test/site1", Collections.emptyList());

        WikiScrapper scrapper = new WikiScrapper(mockReader, mockStore);

        when(mockReader.read("http://wikiscrapper.test/site1")).thenReturn(Optional.of(pageWithoutLinks));

        scrapper.scrap("http://wikiscrapper.test/site1");

        verify(mockStore).save(pageWithoutLinks);
    }

}