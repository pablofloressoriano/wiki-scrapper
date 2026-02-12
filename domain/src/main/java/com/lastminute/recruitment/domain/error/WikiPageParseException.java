package com.lastminute.recruitment.domain.error;

public class WikiPageParseException extends RuntimeException{
    public WikiPageParseException(String url, String msgError) {
        super("Wiki page parsing failed. Url: " + url + " Error: " + msgError);
    }
}