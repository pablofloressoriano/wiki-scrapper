package com.lastminute.recruitment.domain.error;

public class WikiPageNotFound extends RuntimeException{
    public WikiPageNotFound(String url) {
        super("Wiki page not found: " + url);
    }
}
