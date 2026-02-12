package com.lastminute.recruitment.domain.error;

public class WikiPageParseException extends RuntimeException {
    public WikiPageParseException(String url, Throwable cause) {
        super("Wiki page parsing failed. Url: " + url, cause);
    }
}