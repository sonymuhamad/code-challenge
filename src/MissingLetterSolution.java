
import java.util.HashMap;
import java.util.stream.IntStream;

public class MissingLetterSolution {
    public static String[] keysLowerCase = {"a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q","r", "s", "t", "u", "v", "w", "x", "y", "z"};
    public static String[] keysUpperCase = {"A","B","C","D","E","F","G","H","I","J","K","L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z"};

    public static HashMap<String,Integer> lowerCaseMap = new HashMap<>();
    public static HashMap<Integer,String> lowerCaseIntStringMap = new HashMap<>();

    public static HashMap<String,Integer> upperCaseMap = new HashMap<>();
    public static HashMap<Integer,String> upperCaseIntStringMap = new HashMap<>();

    public static void main(String[] args) {
        char res = findMissingLetter(new char[]{'O','Q','R','S'});
        System.out.println(res);
    }

    public static char findMissingLetter(char[] array) {
        boolean isUpperCase = isUppercase(array[0]);

        if (isUpperCase){
            Integer startIntKey = upperCaseMap.get(String.valueOf(array[0]));

            for (int i = 1; i < array.length; i++) {
                startIntKey++;
                Integer intKey = upperCaseMap.get(String.valueOf(array[i]));

                if(!startIntKey.equals(intKey)){
                    return upperCaseIntStringMap.get(startIntKey).toCharArray()[0];
                }
            }
        }

        Integer startIntKey = lowerCaseMap.get(String.valueOf(array[0]));

        for (int i = 1; i < array.length; i++) {
            startIntKey++;
            Integer intKey = lowerCaseMap.get(String.valueOf(array[i]));

            if(!startIntKey.equals(intKey)){
                return lowerCaseIntStringMap.get(startIntKey).toCharArray()[0];
            }
        }

        return ' ';
    }

    public static boolean isUppercase(char c) {
        IntStream.range(0,keysLowerCase.length).forEach(i ->{
            lowerCaseMap.put(keysLowerCase[i],i);
            upperCaseMap.put(keysUpperCase[i],i);

            upperCaseIntStringMap.put(i,keysUpperCase[i]);
            lowerCaseIntStringMap.put(i,keysLowerCase[i]);
        });

        Integer intKey = upperCaseMap.get(String.valueOf(c));
        return intKey != null;
    }
}
