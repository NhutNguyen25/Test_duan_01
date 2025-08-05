package NHUT_JAVA.JAVA;

public class TestDriveCircle {
    public static boolean  TestDriveCircleWithValidRadius(double radius){
        if(radius > 100) return false;
        String expectResult = (new Circle(10)).toString();
        String actualCircle = (new Circle(radius)).toString();
        System.out.println("expect result: " + expectResult);
        System.out.println("actual result: " + actualCircle);
        return expectResult.equals(actualCircle);
    }
    public static void main(String[] args) {
        boolean isSuccess = TestDriveCircle.TestDriveCircleWithValidRadius(10);
        if(isSuccess) System.err.println("kết quả đúng như mong đợi");
        else System.err.println("kết quả không đúng như mong đợi");
        Circle c =new Circle(10);
        c.setRadius(null);
        System.out.println(c);
        System.out.println(c.getColor());
        // animal b = new cat();
        // b.say2();
    }
}
//         cat a = new cat();
//         animal b = new cat();
//         animal c = new animal();
//         c.say();
//         b.say2();
//         a.say();
//     }

// }
// class animal {
//     public void say(){
//         System.out.println("tôi là animail");
//     }
// }
// class cat extends animal {
//    public void say(){
//         System.out.println("tôi là mèo");
//     }
//        public void say2(){
//         System.out.println("tôi không là mèo");
//     }
// }
        // c1.getRadius();
        // c1.setRadius(10000000000000.00);
        // // c1.radius = 10000000;