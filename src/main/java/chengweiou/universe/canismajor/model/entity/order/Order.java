package chengweiou.universe.canismajor.model.entity.order;

import java.io.Serializable;
import java.time.LocalDateTime;

import chengweiou.universe.blackhole.model.NotNullObj;
import chengweiou.universe.blackhole.model.NullObj;
import lombok.Data;

@Data
public class PayOrder implements NotNullObj, Serializable {
    private Long id;
    private PayOrderType type;
    private PayOrderStatus status;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;

    public void fillNotRequire() {
        type = type!=null ? type : PersonType.GUEST;
        name = name!=null ? name : "";
        phone = phone!=null ? phone : "";
    }

    public void createAt() {
        createAt = LocalDateTime.now();
    }
    public void updateAt() {
        updateAt = LocalDateTime.now();
    }

    public static final Order NULL = new Null();
    public static class Null extends Order implements NullObj {
    }

}
