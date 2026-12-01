class Solution {
    public String simplifyPath(String path) {
        Deque<String> stack=new ArrayDeque<>();
        String[] folders=path.split("/+");
        

        for (String ch:folders){
            if (ch.isEmpty() || ch.equals(".")){
                continue;
            } else if(ch.equals("..")){
                if (!stack.isEmpty()) {
                    stack.removeLast();
                }
            } else{
                stack.addLast(ch);
            }
        }
        // for (String chs:stack){
        //     System.out.println(chs);
        // }

        if (stack.isEmpty()){
            return "/";
        }
        String result ="/"+String.join("/", stack);
        
        return result;
    }
}