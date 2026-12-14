package com.example.mtg_deckbuilder.views.api;

import com.example.mtg_deckbuilder.model.OwnedCard;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface LibraryViewModel {

    List<OwnedCard> getCards();

    Map<String, Long> getColorIdentityAmounts();

    Double getTotalValue();

    Integer getTotalCards();

    Double getAvgPrice();

    List<String> getDeckNames();

    LocalDate getDateAdded();
}
