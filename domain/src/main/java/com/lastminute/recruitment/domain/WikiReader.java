package com.lastminute.recruitment.domain;

import java.util.Optional;

public interface WikiReader {
    Optional<WikiPage> read(String link);
}
