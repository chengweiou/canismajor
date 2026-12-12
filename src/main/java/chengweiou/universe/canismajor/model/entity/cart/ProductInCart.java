package chengweiou.universe.canismajor.model.entity.order;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Currency;
import java.util.Locale;

import chengweiou.universe.blackhole.model.NotNullObj;
import chengweiou.universe.blackhole.model.NullObj;
import lombok.Data;

@Data
public class ProductInCart implements NotNullObj, Serializable {
    private Long id;
    private Cart cart;
    private Long productId;
    private Long qty;
    private Currency currency;
    private Double unitPrice;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;

    public void fillNotRequire() {
        currency = Currency.getInstance(Locale.US);
    }

    public void createAt() {
        createAt = LocalDateTime.now();
    }
    public void updateAt() {
        updateAt = LocalDateTime.now();
    }

    public static final Cart NULL = new Null();
    public static class Null extends Cart implements NullObj {
    }

}
