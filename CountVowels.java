class CountVowels {
    public static void main(String[] args) {

        String a[] = {"Apple", "Orange", "Banana"};

        for(int i = 0; i < a.length; i++) {
            int count = 0;

            for(int j = 0; j < a[i].length(); j++) {
                char ch = a[i].charAt(j);

                if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||
                   ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
                    count++;
                }
            }

            System.out.println(a[i] + " = " + count);
        }
    }
}
