package com.example;

import java.util.List;
import java.util.ArrayList;

/**
 * Exemples de code multi-langages pour les exercices.
 */
public class MultiLangExample {

    /**
     * Exemple Java : gestion d'une liste avec complexité cognitive élevée.
     */
    public List<String> processItems(List<String> items, String filter, String sort) {
        List<String> result = new ArrayList<>();
        
        if (items == null || items.isEmpty()) {
            return result;
        }
        
        for (String item : items) {
            if (item != null) {
                if (filter != null && !filter.isEmpty()) {
                    if (item.contains(filter)) {
                        if (sort != null && sort.equals("reverse")) {
                            result.add(0, item);
                        } else {
                            result.add(item);
                        }
                    }
                } else {
                    if (sort != null && sort.equals("reverse")) {
                        result.add(0, item);
                    } else {
                        result.add(item);
                    }
                }
            }
        }
        
        return result;
    }

    /**
     * Méthode avec dette technique intentionnelle pour l'exercice.
     */
    public boolean validateAndProcess(String input, int threshold) {
        // Code smell : complexity trop élevée
        if (input != null) {
            if (!input.isEmpty()) {
                if (input.length() > threshold) {
                    if (input.matches("[a-zA-Z0-9]+")) {
                        return true;
                    } else {
                        return false;
                    }
                } else {
                    return false;
                }
            } else {
                return false;
            }
        } else {
            return false;
        }
    }
}
