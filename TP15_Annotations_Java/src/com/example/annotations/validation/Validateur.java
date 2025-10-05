package com.example.annotations.validation;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class Validateur {

    public static List<String> valider(Object obj) {
        List<String> erreurs = new ArrayList<>();
        Class<?> clazz = obj.getClass();

        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);

            try {
                Object valeur = field.get(obj);

                if (field.isAnnotationPresent(NotNull.class) && valeur == null) {
                    NotNull ann = field.getAnnotation(NotNull.class);
                    erreurs.add(field.getName() + ": " + ann.message());
                }

                if (field.isAnnotationPresent(Length.class) && valeur != null) {
                    Length ann = field.getAnnotation(Length.class);
                    String str = valeur.toString();
                    if (str.length() < ann.min() || str.length() > ann.max()) {
                        String msg = ann.message()
                                .replace("{min}", String.valueOf(ann.min()))
                                .replace("{max}", String.valueOf(ann.max()));
                        erreurs.add(field.getName() + ": " + msg);
                    }
                }

                if (field.isAnnotationPresent(Range.class)) {
                    Range ann = field.getAnnotation(Range.class);
                    int val = field.getInt(obj);
                    if (val < ann.min() || val > ann.max()) {
                        String msg = ann.message()
                                .replace("{min}", String.valueOf(ann.min()))
                                .replace("{max}", String.valueOf(ann.max()));
                        erreurs.add(field.getName() + ": " + msg);
                    }
                }

            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }

        return erreurs;
    }
}
