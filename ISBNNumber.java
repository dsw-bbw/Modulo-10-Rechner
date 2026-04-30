public class ISBNNumber {
    String ISBN;

    public ISBNNumber(String ISBN) throws Exception {
        String clean = ISBN.replaceAll("[-\\s]", "");
        if (!isValidISBN13(clean)) throw new Exception("Input is not a valid ISBN number");
        this.ISBN = clean;
    }

    private boolean isValidISBN13(String ISBN) throws Exception {
        if (ISBN.length() != 13) return false;
        for (int i = 0; i < 12; i++) {
            if (!Character.isDigit(ISBN.charAt(i))) return false;
        }
        return ISBN.charAt(12) == 'x';
    }

    public char get(int index) {
        return ISBN.charAt(index);
    }
}
