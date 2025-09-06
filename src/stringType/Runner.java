package stringType;

public class Runner {

    public void normlaWay() {
        StringType ans = new AnsImpl();
        System.out.println( ans.ans("hi hello how are you fro m concrete"));
    }

    public void usingAnnoynyms(){
        StringType stringType=new StringType(){

            public  String ans(String ques){
                return "hii"+ques;

            }

        };
System.out.println(stringType.ans("i hello how are you fro m concr"));

    }
    public void lambda(){
     StringType stringType=   (String ques)->{return "lambda"+ques;};
     System.out.println(stringType.ans("how are you"));
    }


    public static void main(String[] args) {
        Runner runner=new Runner();
        runner.normlaWay();

        runner.usingAnnoynyms();
        runner.lambda();


    }

}