package org.apache.commons.dbutils;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public interface ResultSetHandler<T> {
    T handle(List<Map<String, Object>> rows) throws SQLException;
}
