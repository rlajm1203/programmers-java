import java.util.*;
import java.util.stream.*;

class Solution {
    public int solution(int k, int[] tangerine) {
        int answer = 0;
        
        // 크기 : 개수
        // 특정 크기의 귤의 개수가 몇 개인지
        Map<Integer, Integer> cnt = new HashMap<>();
        
        Arrays.stream(tangerine).forEach(e -> {
            int c = cnt.getOrDefault(e, 0);
            cnt.put(e, c+1);
        });
        
        // Entry 를 꺼내서, 정렬 후 리스트로 변환 (개수 기준으로 내림차순)
        List<Map.Entry<Integer, Integer>> entries = cnt.entrySet().stream()
            .sorted(Comparator.comparing(e->-e.getValue()))
            .collect(Collectors.toList());
        
        for(Map.Entry<Integer, Integer> entry : entries){
            int value = entry.getValue();
            
            if(value >= k){ // 용량보다, 재고가 더 많을 경우
                answer++;
                break;
            }
            
            else { // 용량이 더 클 경우
                k -= value; // 용량에서, 재고의 개수 차감
                answer++;
            }
        }
        
        return answer;
    }
}