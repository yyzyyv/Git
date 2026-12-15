package com.cscn.auto.patrol.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;

import java.time.LocalDateTime;

public class MyMetaHandler implements MetaObjectHandler {

        /**
         * 新增数据执行
         * @param metaObject
         */
        @Override
        public void insertFill(MetaObject metaObject) {
            this.setFieldValByName("createTime", LocalDateTime.now(), metaObject);
            this.setFieldValByName("modifyTime", LocalDateTime.now(), metaObject);
        }

        /**
         * 更新数据执行
         * @param metaObject
         */
        @Override
        public void updateFill(MetaObject metaObject) {
            this.setFieldValByName("modifyTime", LocalDateTime.now(), metaObject);

        }
}
