import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        int i = 0;

        while (i < words.length) {
            int totalLetters = words[i].length();
            int j = i + 1;

            // Step 1: Find how many words fit in the current line
            while (j < words.length &&
                   totalLetters + 1 + words[j].length() <= maxWidth) {
                totalLetters += words[j].length() + 1;
                j++;
            }

            int wordCount = j - i;
            int letters = totalLetters - (wordCount - 1);
            int spaces = maxWidth - letters;

            StringBuilder line = new StringBuilder();

            // Step 2: Handle last line or single-word line
            if (j == words.length || wordCount == 1) {
                for (int k = i; k < j; k++) {
                    if (k > i) {
                        line.append(" ");
                    }
                    line.append(words[k]);
                }

                // Add remaining spaces at the end
                while (line.length() < maxWidth) {
                    line.append(" ");
                }

            } else {
                // Step 3: Distribute spaces evenly
                int gaps = wordCount - 1;
                int spacesPerGap = spaces / gaps;
                int extraSpaces = spaces % gaps;

                for (int k = i; k < j; k++) {
                    line.append(words[k]);

                    if (k < j - 1) {
                        for (int s = 0; s < spacesPerGap; s++) {
                            line.append(" ");
                        }

                        // Left gaps get extra spaces
                        if (extraSpaces > 0) {
                            line.append(" ");
                            extraSpaces--;
                        }
                    }
                }
            }

            result.add(line.toString());
            i = j;
        }

        return result;
    }
}