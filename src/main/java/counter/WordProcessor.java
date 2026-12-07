
package counter;

public class WordProcessor implements Counter {

    private String text;

    public WordProcessor() {
        this.text = "";
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    @Override
    public int countWords(String sentence) {
        if (sentence.isEmpty()) {
            return 0;
        }

        return sentence.split(" ").length;
    }

    @Override
    public int countLetters(String sentence) {
        int letters = 0;

        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);

            if (Character.isLetter(ch)) {
                letters++;
            }
        }

        return letters;
    }

    @Override
    public int getLength(String sentence) {
        return sentence.length();
    }
}
