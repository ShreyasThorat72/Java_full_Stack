class insert_char_String
 {
    public static void main(String[] args) {
        String original = "hreyas";
        char toInsert = 'S';
        int index = 0;

        String result = original.substring(0, index) + toInsert + original.substring(index);

        System.out.println(result); // Output: Hello
    }
}
