import java.lang.reflect.Field;
import java.lang.reflect.InaccessibleObjectException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public final class Validator {
    private Validator() {
    }

    public static List<String> validate(Object obj) {
        if (obj == null) {
            return List.of("Object must not be null");
        }

        List<String> errors = new ArrayList<>();
        for (Field field : obj.getClass().getDeclaredFields()) {
            boolean notNull = field.isAnnotationPresent(NotNull.class);
            Length length = field.getAnnotation(Length.class);
            Range range = field.getAnnotation(Range.class);
            if (!notNull && length == null && range == null) {
                continue;
            }

            String fieldLabel = "Field [" + field.getName() + "]";
            Object value;
            try {
                field.setAccessible(true);
                value = field.get(obj);
            } catch (IllegalAccessException | InaccessibleObjectException | SecurityException exception) {
                errors.add(fieldLabel + " could not be accessed");
                continue;
            }

            if (notNull && value == null) {
                errors.add(fieldLabel + " must not be null");
            }
            if (length != null && value instanceof String && ((String) value).length() > length.max()) {
                errors.add(fieldLabel + " length exceeds max value");
            }
            if (range != null && value instanceof Number
                    && !isInRange((Number) value, range.min(), range.max())) {
                errors.add(fieldLabel + " must be between " + range.min() + " and " + range.max());
            }
        }
        return errors;
    }

    private static boolean isInRange(Number number, int min, int max) {
        if (number instanceof BigDecimal) {
            BigDecimal decimal = (BigDecimal) number;
            return decimal.compareTo(BigDecimal.valueOf(min)) >= 0
                    && decimal.compareTo(BigDecimal.valueOf(max)) <= 0;
        }
        double value = number.doubleValue();
        return value >= min && value <= max;
    }
}
