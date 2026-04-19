package com.example.novaconvert.dataProviders;

import com.example.novaconvert.R;
import com.example.novaconvert.models.DataItemMore;

import java.util.ArrayList;
import java.util.List;

public class LanguageDataProvider {

    public static List<DataItemMore> dataItemMoreList;

    static {
        dataItemMoreList = new ArrayList<>();

        addItem(new DataItemMore("language_english", R.string.string_language_list_english));
        addItem(new DataItemMore("language_persian", R.string.string_language_list_persian));
    }

    private static void addItem(DataItemMore item) {
        dataItemMoreList.add(item);
    }
}