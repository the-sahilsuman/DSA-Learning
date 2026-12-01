class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack= new Stack<>();
        int n=asteroids.length;

        for (int i=0;i<n;i++){
            if (asteroids[i]>=0){
                stack.push(asteroids[i]);
            } else{
                boolean collide=false;
                while(!stack.isEmpty() && stack.peek()>0){
                    if (stack.peek()<Math.abs(asteroids[i])){
                        stack.pop();
                    } else if(stack.peek()==Math.abs(asteroids[i])){
                        stack.pop();
                        collide=true;
                        break;
                    } else{
                        collide=true;
                        break;
                    }
                }
                
                if (!collide){
                    stack.push(asteroids[i]);
                
                }
            }
        }

        int[] result=new int[(stack.size())];
        int idx=stack.size()-1;
        while (!stack.isEmpty()){
            result[idx--]=stack.pop();
        }

        return result;
    }
}
