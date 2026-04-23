
package de.hft_stuttgart.ip1;

import java.text.Normalizer;
import java.util.*;
import java.util.stream.Collectors;

public class UniCodeCount {
    public static void main(String[] args) {
        String input = "ÄÖÜß";
        System.out.println(Arrays.toString(input.toCharArray()));
        String normalized = Normalizer.normalize("ÄÖÜß", Normalizer.Form.NFD);
        System.out.println(Arrays.toString(normalized.toCharArray()));
    }

    public static List<Map.Entry<Character, Integer>> getNormalizedEntries(String text) {
        Map<Character, Integer> occurences = new TreeMap<>();
        Map<Character, Character> normalized = new TreeMap<>();
        //-
        // This is your homework
        return  getUnnormalizedEntries(text).stream().sorted(Comparator.comparing(
                e -> Normalizer.normalize(e.getKey().toString(), Normalizer.Form.NFKD).charAt(0))).toList();


    //  throw new UnsupportedOperationException("This is your homework");
        //h
        //t
    }

    public static List<Map.Entry<Character, Integer>> getUnnormalizedEntries(String text) {
        Map<Character, Integer> occurences = new TreeMap<>();
        //-
        // This is your homework
        for (int i=0; i<text.length();i++) {
            var chr = text.charAt(i);

            // Zähle die Vorkommen jedes unnormalisierten Zeichens
            if (!occurences.containsKey(chr)) {
                occurences.put(chr, 0);
            }

            // Increment occurance
            occurences.put(chr, occurences.get(chr)+1);

        }

        // Gib zurück als Liste von Map.Entry-Elementen
        return occurences.entrySet().stream().toList();
      //  throw new UnsupportedOperationException("This is your homework");
        //+
        //h
        //t
    }
}
