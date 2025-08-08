import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MyClass {


    private String words;

    public MyClass(){}
    public MyClass(String words) {
        this.words = words;
    }

    public String getWords() {
        return words;
    }

    public void setWords(String words) {
        this.words = words;
    }

    public void filterEvenNumbers(){
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,0,8,23,78);
        List<Integer> evenNumbers = numbers.stream()
                .filter(n->n%2==0)
                .collect(Collectors.toList());
        System.out.println(evenNumbers);
    }


    public void countWordsWithA(){
        List<MyClass> words = Arrays.asList(
                new MyClass("Apple"),
                new MyClass("Bell")
        );
        long count = words.stream()
                .filter(w->w.getWords().startsWith("A"))
                .count();

        System.out.println(count);
    }


    public void removeDuplicates(){
        List<Integer> list =Arrays.asList(1,2,2,3,4,5,6,6,3);

        List<Integer> unique =list.stream()
                .distinct()
                .collect(Collectors.toList());

        System.out.println(unique);
    }


}
