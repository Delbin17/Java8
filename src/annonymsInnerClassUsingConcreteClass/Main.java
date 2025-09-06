package annonymsInnerClassUsingConcreteClass;

public class Main {
    public static void main(String[] args) {


        // for concreate class
//        ParentClass A = new ParentClass() {
//
//            //Annonyms Class
//            public void findPartner() {
//                System.out.println("ma life my card");
//            }
//        };//nnn class
//        A.educate();
//        A.educate();
//        A.findPartner();
//        ParentClass parentClass = new ParentClass();
//        parentClass.findPartner();
//    }



        //Abstract class
//        AbstractInnerClass obj1 = new AbstractInnerClass() {
//            //InnerClass
//            @Override
//            void findSomeStuff() {
//                System.out.print("find some product");
//            }
//
//        };//till here
//
//        obj1.findSomeStuff();


        //Interface class
        IParent obj =new IParent() {
            @Override
            public void findPartner() {

                System.out.print("heii elna");

            }
        };

        obj.findPartner();
    }
}
