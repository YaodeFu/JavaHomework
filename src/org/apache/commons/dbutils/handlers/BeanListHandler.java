package org.apache.commons.dbutils.handlers;

import org.apache.commons.dbutils.ResultSetHandler;

import java.lang.reflect.Method;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BeanListHandler<T> implements ResultSetHandler<List<T>> {
    private final Class<T> type;

    public BeanListHandler(Class<T> type) {
        this.type = type;
    }

    @Override
    public List<T> handle(List<Map<String, Object>> rows) throws SQLException {
        List<T> result = new ArrayList<>();
        for (Map<String, Object> row : rows) {
            result.add(mapRow(row));
        }
        return result;
    }

    private T mapRow(Map<String, Object> row) throws SQLException {
        try {
            T bean = type.getDeclaredConstructor().newInstance();
            for (Map.Entry<String, Object> entry : row.entrySet()) {
                String property = toCamelCase(entry.getKey());
                String setterName = "set" + Character.toUpperCase(property.charAt(0)) + property.substring(1);
                for (Method method : type.getMethods()) {
                    if (method.getName().equals(setterName) && method.getParameterCount() == 1) {
                        method.invoke(bean, convertValue(entry.getValue(), method.getParameterTypes()[0]));
                        break;
                    }
                }
            }
            return bean;
        } catch (Exception ex) {
            throw new SQLException("Failed to map row to bean.", ex);
        }
    }

    private static String toCamelCase(String value) {
        StringBuilder builder = new StringBuilder();
        boolean upper = false;
        for (char ch : value.toCharArray()) {
            if (ch == '_' || ch == ' ') {
                upper = true;
                continue;
            }
            builder.append(upper ? Character.toUpperCase(ch) : ch);
            upper = false;
        }
        return builder.toString();
    }

    private static Object convertValue(Object value, Class<?> targetType) {
        if (value == null) {
            return null;
        }
        if (targetType.isInstance(value)) {
            return value;
        }
        if (targetType == Integer.class || targetType == int.class) {
            return Integer.parseInt(String.valueOf(value));
        }
        if (targetType == Double.class || targetType == double.class) {
            return Double.parseDouble(String.valueOf(value));
        }
        return String.valueOf(value);
    }
}
