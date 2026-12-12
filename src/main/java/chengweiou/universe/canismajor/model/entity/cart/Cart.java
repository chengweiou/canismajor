package chengweiou.universe.canismajor.model.entity.order;

import java.io.Serializable;
import java.time.LocalDateTime;

import chengweiou.universe.blackhole.model.NotNullObj;
import chengweiou.universe.blackhole.model.NullObj;
import lombok.Data;

@Data
public class Cart implements NotNullObj, Serializable {
    private Long id;
    private Person person;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;

    public void fillNotRequire() {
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
