package com.itheima.rest.util;

import javax.sql.DataSource;

public final class JDBCUtils {
    private static final DataSource DATA_SOURCE = new MemoryDataSource();

    private JDBCUtils() {
    }

    public static DataSource getDataSource() {
        return DATA_SOURCE;
    }
}
