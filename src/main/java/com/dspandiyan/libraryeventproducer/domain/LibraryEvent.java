package com.dspandiyan.libraryeventproducer.domain;

public record LibraryEvent(
        int libraryEventId,
        LibraryEventType libraryEventType,
        Book book
) {
}
