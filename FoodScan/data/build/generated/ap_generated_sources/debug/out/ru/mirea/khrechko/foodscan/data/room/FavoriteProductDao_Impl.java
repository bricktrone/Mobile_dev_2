package ru.mirea.khrechko.foodscan.data.room;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class FavoriteProductDao_Impl implements FavoriteProductDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<FavoriteProductEntity> __insertAdapterOfFavoriteProductEntity;

  public FavoriteProductDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfFavoriteProductEntity = new EntityInsertAdapter<FavoriteProductEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `favorite_products` (`userId`,`productId`,`name`,`brand`,`imageUrl`,`ingredients`,`calories`) VALUES (?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          final FavoriteProductEntity entity) {
        if (entity.userId == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.userId);
        }
        statement.bindLong(2, entity.productId);
        if (entity.name == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.name);
        }
        if (entity.brand == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.brand);
        }
        if (entity.imageUrl == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.imageUrl);
        }
        if (entity.ingredients == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.ingredients);
        }
        statement.bindLong(7, entity.calories);
      }
    };
  }

  @Override
  public void insert(final FavoriteProductEntity product) {
    DBUtil.performBlocking(__db, false, true, (_connection) -> {
      __insertAdapterOfFavoriteProductEntity.insert(_connection, product);
      return null;
    });
  }

  @Override
  public List<FavoriteProductEntity> getByUserId(final String userId) {
    final String _sql = "SELECT * FROM favorite_products WHERE userId = ? ORDER BY name";
    return DBUtil.performBlocking(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (userId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, userId);
        }
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfProductId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "productId");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfBrand = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "brand");
        final int _columnIndexOfImageUrl = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "imageUrl");
        final int _columnIndexOfIngredients = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "ingredients");
        final int _columnIndexOfCalories = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "calories");
        final List<FavoriteProductEntity> _result = new ArrayList<FavoriteProductEntity>();
        while (_stmt.step()) {
          final FavoriteProductEntity _item;
          final String _tmpUserId;
          if (_stmt.isNull(_columnIndexOfUserId)) {
            _tmpUserId = null;
          } else {
            _tmpUserId = _stmt.getText(_columnIndexOfUserId);
          }
          final int _tmpProductId;
          _tmpProductId = (int) (_stmt.getLong(_columnIndexOfProductId));
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final String _tmpBrand;
          if (_stmt.isNull(_columnIndexOfBrand)) {
            _tmpBrand = null;
          } else {
            _tmpBrand = _stmt.getText(_columnIndexOfBrand);
          }
          final String _tmpImageUrl;
          if (_stmt.isNull(_columnIndexOfImageUrl)) {
            _tmpImageUrl = null;
          } else {
            _tmpImageUrl = _stmt.getText(_columnIndexOfImageUrl);
          }
          final String _tmpIngredients;
          if (_stmt.isNull(_columnIndexOfIngredients)) {
            _tmpIngredients = null;
          } else {
            _tmpIngredients = _stmt.getText(_columnIndexOfIngredients);
          }
          final int _tmpCalories;
          _tmpCalories = (int) (_stmt.getLong(_columnIndexOfCalories));
          _item = new FavoriteProductEntity(_tmpUserId,_tmpProductId,_tmpName,_tmpBrand,_tmpImageUrl,_tmpIngredients,_tmpCalories);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public FavoriteProductEntity getByUserAndProduct(final String userId, final int productId) {
    final String _sql = "SELECT * FROM favorite_products WHERE userId = ? AND productId = ? LIMIT 1";
    return DBUtil.performBlocking(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (userId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, userId);
        }
        _argIndex = 2;
        _stmt.bindLong(_argIndex, productId);
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfProductId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "productId");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfBrand = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "brand");
        final int _columnIndexOfImageUrl = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "imageUrl");
        final int _columnIndexOfIngredients = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "ingredients");
        final int _columnIndexOfCalories = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "calories");
        final FavoriteProductEntity _result;
        if (_stmt.step()) {
          final String _tmpUserId;
          if (_stmt.isNull(_columnIndexOfUserId)) {
            _tmpUserId = null;
          } else {
            _tmpUserId = _stmt.getText(_columnIndexOfUserId);
          }
          final int _tmpProductId;
          _tmpProductId = (int) (_stmt.getLong(_columnIndexOfProductId));
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final String _tmpBrand;
          if (_stmt.isNull(_columnIndexOfBrand)) {
            _tmpBrand = null;
          } else {
            _tmpBrand = _stmt.getText(_columnIndexOfBrand);
          }
          final String _tmpImageUrl;
          if (_stmt.isNull(_columnIndexOfImageUrl)) {
            _tmpImageUrl = null;
          } else {
            _tmpImageUrl = _stmt.getText(_columnIndexOfImageUrl);
          }
          final String _tmpIngredients;
          if (_stmt.isNull(_columnIndexOfIngredients)) {
            _tmpIngredients = null;
          } else {
            _tmpIngredients = _stmt.getText(_columnIndexOfIngredients);
          }
          final int _tmpCalories;
          _tmpCalories = (int) (_stmt.getLong(_columnIndexOfCalories));
          _result = new FavoriteProductEntity(_tmpUserId,_tmpProductId,_tmpName,_tmpBrand,_tmpImageUrl,_tmpIngredients,_tmpCalories);
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public int delete(final String userId, final int productId) {
    final String _sql = "DELETE FROM favorite_products WHERE userId = ? AND productId = ?";
    return DBUtil.performBlocking(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (userId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, userId);
        }
        _argIndex = 2;
        _stmt.bindLong(_argIndex, productId);
        _stmt.step();
        return SQLiteConnectionUtil.getTotalChangedRows(_connection);
      } finally {
        _stmt.close();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
