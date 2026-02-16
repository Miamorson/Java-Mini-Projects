class Gen<T, T2> {
    private T value1;
    private T2 value2;

    public void setValue(T value1, T2 value2) {
        this.value1 = value1;
        this.value2 = value2;
    }

    public T getT1Value() {
        return value1;
    
    }
    public T2 getT2Value() {
        return value2;
    }

    public void showTypes() {
        System.out.println("The type of T1 is: " + value1.getClass());
        System.out.println("The type of T2 is: " + value2.getClass());
    }

}
public class GenricsMethods {
    public static void main(String[] args) {

        Gen<Integer, String> mixedData = new Gen<>();
        Gen<Integer, Integer> sData = new Gen<>();

        mixedData.setValue(19, "Bryan");
        sData.setValue(3, 7);
        
        int mdType1 = mixedData.getT1Value();
        String mdType2 = mixedData.getT2Value();

        int sdType1 = sData.getT1Value();
        int sdType2 = sData.getT2Value();
        System.out.println("Info: " + mdType1 + " and " + mdType2);
        System.out.println("pair: " + sdType1 + " and " + sdType2);

        mixedData.showTypes();
        sData.showTypes();
    }
    
}
