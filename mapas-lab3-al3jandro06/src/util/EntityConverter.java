package util;

import domain.Entity;

public interface EntityConverter<T extends Entity> {
    String objectToString(T entity);
    T stringToObject (String line);
}
