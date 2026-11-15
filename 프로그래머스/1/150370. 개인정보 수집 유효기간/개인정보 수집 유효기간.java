import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

class Solution {
    public int[] solution(String today, String[] terms, String[] privacies) {
        
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy.MM.dd");
        LocalDate todayDate = LocalDate.parse(today, fmt);
        
        List<Integer> result = new ArrayList<>();
        Map<String, Long> termsMap = parseTerms(terms);
        
        for (int i = 0; i < privacies.length; i++) {
            String[] privacy = privacies[i].split(" ");
            
            LocalDate savedDate = LocalDate.parse(privacy[0], fmt);
            Long termDuration = termsMap.get(privacy[1]);
            LocalDate deleteDate = savedDate.plusMonths(termDuration);
            
            if (deleteDate.isBefore(todayDate) || deleteDate.isEqual(todayDate)) {
                result.add(i + 1);
            }
        }
        
        int[] answer = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            answer[i] = result.get(i);
        }
        
        return answer;
    }
    
    private Map<String, Long> parseTerms(String[] terms) {
        Map<String, Long> termsMap = new HashMap<>();
        
        for (String term : terms) {
            String[] splitted = term.split(" ");
            termsMap.put(splitted[0], Long.parseLong(splitted[1]));
        }
        
        return termsMap;
    }
}