package ru.mirea.khrechko.foodscan.data.room;

import androidx.annotation.NonNull;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class FoodScanDatabase_Impl extends FoodScanDatabase {
  private volatile FavoriteProductDao _favoriteProductDao;

  @Override
  @NonNull
  protected RoomOpenDelegate createOpenDelegate() {
    final RoomOpenDelegate _openDelegate = new RoomOpenDelegate(1, "07d0912b22967ae5f76eec413a11bf39", "e9612d0f2d173c9f66e6bd241d125aa1") {
      @Override
      public void createAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `favorite_products` (`userId` TEXT NOT NULL, `productId` INTEGER NOT NULL, `name` TEXT, `brand` TEXT, `imageUrl` TEXT, `ingredients` TEXT, `calories` INTEGER NOT NULL, PRIMARY KEY(`userId`, `productId`))");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '07d0912b22967ae5f76eec413a11bf39')");
      }

      @Override
      public void dropAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `favorite_products`");
      }

      @Override
      public void onCreate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      public void onOpen(@NonNull final SQLiteConnection connection) {
        internalInitInvalidationTracker(connection);
      }

      @Override
      public void onPreMigrate(@NonNull final SQLiteConnection connection) {
        DBUtil.dropFtsSyncTriggers(connection);
      }

      @Override
      public void onPostMigrate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      @NonNull
      public RoomOpenDelegate.ValidationResult onValidateSchema(
          @NonNull final SQLiteConnection connection) {
        final Map<String, TableInfo.Column> _columnsFavoriteProducts = new HashMap<String, TableInfo.Column>(7);
        _columnsFavoriteProducts.put("userId", new TableInfo.Column("userId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFavoriteProducts.put("productId", new TableInfo.Column("productId", "INTEGER", true, 2, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFavoriteProducts.put("name", new TableInfo.Column("name", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFavoriteProducts.put("brand", new TableInfo.Column("brand", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFavoriteProducts.put("imageUrl", new TableInfo.Column("imageUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFavoriteProducts.put("ingredients", new TableInfo.Column("ingredients", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFavoriteProducts.put("calories", new TableInfo.Column("calories", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysFavoriteProducts = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesFavoriteProducts = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoFavoriteProducts = new TableInfo("favorite_products", _columnsFavoriteProducts, _foreignKeysFavoriteProducts, _indicesFavoriteProducts);
        final TableInfo _existingFavoriteProducts = TableInfo.read(connection, "favorite_products");
        if (!_infoFavoriteProducts.equals(_existingFavoriteProducts)) {
          return new RoomOpenDelegate.ValidationResult(false, "favorite_products(ru.mirea.khrechko.foodscan.data.room.FavoriteProductEntity).\n"
                  + " Expected:\n" + _infoFavoriteProducts + "\n"
                  + " Found:\n" + _existingFavoriteProducts);
        }
        return new RoomOpenDelegate.ValidationResult(true, null);
      }
    };
    return _openDelegate;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final Map<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final Map<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "favorite_products");
  }

  @Override
  public void clearAllTables() {
    super.performClear(false, "favorite_products");
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final Map<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(FavoriteProductDao.class, FavoriteProductDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final Set<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public FavoriteProductDao favoriteProductDao() {
    if (_favoriteProductDao != null) {
      return _favoriteProductDao;
    } else {
      synchronized(this) {
        if(_favoriteProductDao == null) {
          _favoriteProductDao = new FavoriteProductDao_Impl(this);
        }
        return _favoriteProductDao;
      }
    }
  }
}
