class insert_char_String
 {
    public static void main(String[] args) {
        String original = "Helo";
        char toInsert = 'l';
        int index = 2;

        String result = original.substring(0, index) + toInsert + original.substring(index);

        System.out.println(result); // Output: Hello
    }
}
