package ru.mirea.khrechko.foodscan.data.repository;

import android.content.Context;

import ru.mirea.khrechko.foodscan.data.room.FoodScanDatabase;
import ru.mirea.khrechko.foodscan.domain.repository.FavoriteRepository;

/**
 * Creates the favorites repository while keeping Room implementation details
 * inside the data module. The app module depends only on the domain interface.
 */
public final class FavoriteRepositoryFactory {
    private FavoriteRepositoryFactory() {
    }

    public static FavoriteRepository create(Context context) {
        Context appContext = context.getApplicationContext();
        return new FavoriteRepositoryImpl(FoodScanDatabase.getInstance(appContext));
    }
}
