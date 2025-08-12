public class Calculate {

    public int bmiCalc( float height, float weight) {
        float bmi = weight / ( height * height );

        return ( int ) bmi;
    }
}
