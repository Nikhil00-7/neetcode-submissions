class Solution {
    public String simplifyPath(String path) {
        Stack<String> stack = new Stack<>();
        StringBuilder sb = new StringBuilder();
        for(int i = 0 ; i< path.length(); i++){

            char ch = path.charAt(i);

            if(ch =='/'){
                String directory = sb.toString();

                if(directory.equals(".")){

                }else if(directory.equals("..")){
                    if(!stack.isEmpty()){
                        stack.pop();
                    }
                }else if(!directory.isEmpty()){
                    stack.push(directory);
                }
                sb.setLength(0);
            }else{
                sb.append(ch);
            }
        }

        String directory = sb.toString();

        if(directory.equals("..")){
               if(!stack.isEmpty()){
                        stack.pop();
                    }
        }
        if(!directory.equals(".") && !directory.isEmpty()  && !directory.equals("..")){
            stack.push(directory);
        }

        StringBuilder result = new StringBuilder();

        for(String str : stack){
            result.append("/").append(str);
        }
         return result.length() == 0 ? "/": result.toString();
    }

   
}