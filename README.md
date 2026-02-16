# WIKI SCRAPPER

I recorded a short video explaining the architecture and algorithm decisions behind this solution. Please watch it before diving into the code:

https://www.loom.com/share/4c2c5ff5391a423597f578ad1821f0fa

# Overview
A Spring Boot application that scraps all Wikipedia pages starting from any root page by recursively following links, and saves them to the database.


# Architecture — Ports & Adapters (Hexagonal)
The domain module has zero dependencies on any other module. Communication with the outside world happens through two port interfaces:

WikiReader — abstracts the scraping client. Both HtmlWikiClient (Jsoup) and JsonWikiClient (Jackson) implement this interface. Switching between them is handled by Spring Profiles in WikiScrapperConfiguration.
WikiPageStore — abstracts database access through WikiPageRepository, enabling easy testing with mocks.

This means the core logic (WikiScrapper) works identically regardless of the data source.

# Algorithm — BFS with Cycle Detection
The scraper uses Breadth-First Search to traverse the page graph:

A Set of discovered URLs prevents visiting any page more than once (cycle detection).
A Queue of pending URLs drives the level-by-level traversal.

BFS was chosen over DFS because we need to visit every reachable page (not search for a specific one) and the iterative approach avoids stack overflow risks on deep graphs.

Don't forget to check the video for a visual walkthrough of the architecture diagram and a step-by-step trace of the algorithm!

https://www.loom.com/share/4c2c5ff5391a423597f578ad1821f0fa
        
