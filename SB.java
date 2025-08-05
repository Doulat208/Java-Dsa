public class SB {
    public static void main(String[] args) {
        // String series = "";
        // for( int i=0; i<26; i++){
        //     char ch = (char)('a' +  i);
        //     series = series + ch; // it generate 26 objrct every time which is a wastage of memory
        // }
        // System.out.println(series);  

        // to overcome this we use StringBuilder
        StringBuilder series = new StringBuilder();
        for( int i=0; i<26; i++){
            char ch = (char)('a' +  i);
            series.append(ch); // here it not ceate any new object, it just append the olde value with new one
        }
        System.out.println(series);

        // reverse
        series.reverse();
        System.out.println(series);
    }
}
