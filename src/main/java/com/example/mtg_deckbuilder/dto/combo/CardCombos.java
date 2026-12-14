package com.example.mtg_deckbuilder.dto.combo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.List;
import java.util.ArrayList;

@Builder
@Getter
@AllArgsConstructor
public class CardCombos {
    private List<List<String>> cardCombinations;
    private List<String> description;
    private List<List<String>> images;
    private List<String> locations;
    private String location;
    private List<String> results;
    /** Full Commander Spellbook variant payloads, parallel to {@link #cardCombinations}. */
    private List<ComboVariant> variants;

    /** Returns each combo and its metadata together, avoiding fragile index-based list pairing. */
    public List<ComboEntry> entries() {
        List<List<String>> combinations = cardCombinations == null ? List.of() : cardCombinations;
        List<ComboEntry> entries = new ArrayList<>(combinations.size());
        for (int i = 0; i < combinations.size(); i++) {
            entries.add(new ComboEntry(
                    combinations.get(i), valueAt(description, i, ""), valueAt(images, i, List.of()),
                    valueAt(locations, i, location), valueAt(results, i, ""), valueAt(variants, i, null)));
        }
        return List.copyOf(entries);
    }

    private static <T> T valueAt(List<T> values, int index, T fallback) {
        return values != null && index < values.size() ? values.get(index) : fallback;
    }

    public record ComboEntry(List<String> cardNames, String description, List<String> images,
                             String location, String result, ComboVariant variant) { }
}
