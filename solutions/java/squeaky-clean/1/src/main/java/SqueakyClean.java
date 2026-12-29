class SqueakyClean {
    static String clean(String identifier) {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < identifier.length(); i++) {
            char ch = identifier.charAt(i);

            // Replace spaces with underscores
            if (ch == ' ') {
                result.append('_');
            }

            // Convert kebab-case to camelCase
            else if (ch == '-') {
                if (i + 1 < identifier.length()) {
                    result.append(Character.toUpperCase(identifier.charAt(i + 1)));
                    i++; // skip next character
                }
            }

            // Convert leetspeak
            else {
                switch (ch) {
                    case '4': ch = 'a'; break;
                    case '3': ch = 'e'; break;
                    case '0': ch = 'o'; break;
                    case '1': ch = 'l'; break;
                    case '7': ch = 't'; break;
                }

                // Keep only letters and underscores
                if (Character.isLetter(ch) || ch == '_') {
                    result.append(ch);
                }
            }
        }

        return result.toString();
    }
}