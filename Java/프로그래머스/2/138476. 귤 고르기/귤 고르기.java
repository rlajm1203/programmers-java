import java.util.*;
import java.util.stream.*;

class Solution {
    
    // 수확한 귤 중 k개를 골라서 상자 하나에 담아서 판매
    // 크기별로 분류했을 때, 서로 다른 종류의 수를 최소화 하고 싶음
    // k만 선택했을 때, 서로 다른 종류의 수를 최소화 해야 함
    // n-k 개를 버려야 함
    // 개수가 많은 종류부터 차례차례 선택함
    
    private Map<Integer, Integer> tMap;
    private Integer[] tangerine;
    
    
    public int solution(int k, int[] tangerine) {
        
        init(tangerine);
        
        int answer = findAnswer(k);
        
        
        return answer;
    }
    
    private int findAnswer(int k){
        Comparator<Integer> c1 = (i1, i2) -> tMap.get(i2) - tMap.get(i1);
        
        Set<Integer> set = new HashSet<>();
        
        for(int i=0; i<tangerine.length; i++){
            set.add(tangerine[i]);
        }
        
        List<Integer> tangerineList = set.stream().sorted(c1).toList();
        
        int answer = 0;
        int count = 0;
        
        for(int i = 0; i<tangerineList.size(); i++){
            count += tMap.get(tangerineList.get(i));
            answer++;
            if(count >= k) return answer;
        }
        
        return answer;
    }
    
    private void init(int[] tangerine){
        this.tMap = new HashMap<>();
        this.tangerine = new Integer[tangerine.length];
        
        for(int i=0; i<tangerine.length; i++){
            this.tangerine[i] = tangerine[i];
        }
        
        for(int w : this.tangerine){
            if(!tMap.containsKey(w)){
                tMap.put(w, 1);
            }
            
            else {
                tMap.put(w, tMap.get(w)+1);
            }
        }
    }
}