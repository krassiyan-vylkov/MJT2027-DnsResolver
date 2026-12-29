public class DnsResolver {
    public static String resolve(String[] from, String[] to, String start){
        String fastRunner = start;
        String slowRunner = start;
        String firstStepFast = findNext(from, to, fastRunner);
        String secondStepFast = findNext(from, to, firstStepFast);

        while(firstStepFast != null && secondStepFast != null){
            fastRunner = secondStepFast;
            slowRunner =  findNext(from, to, slowRunner);
            if(slowRunner.equals(fastRunner)){
                return null;
            }
            firstStepFast = findNext(from, to, fastRunner);
            secondStepFast = findNext(from, to, firstStepFast);
        }

        if(firstStepFast == null){
            return fastRunner;
        }

        return firstStepFast;
    }

    private static String findNext(String[] from, String[] to, String start){
        if(start == null){
            return null;
        }
        for(int i = 0; i < from.length; i++){
            if(start.equals(from[i])) {
                return to[i];
            }
        }
        return null;
    }
}

