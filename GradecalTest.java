import org.junit.Assert;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;


public class GradecalTest{
    Gradecal gradecalculation = new Gradecal();

    @BeforeEach
    void setup()
    {
        gradecalculation = new Gradecal();

    }
    
    @Test
    public void testGradeF() {
        Assert.assertEquals("F", gradecalculation.grade(30));
    }

    @Test
    public void testGradeD() {
        Assert.assertEquals("D", gradecalculation.grade(45));
    }

    @Test
    public void testGradeC() {
        Assert.assertEquals("C", gradecalculation.grade(55));
    }

    @Test
    public void testGradeB() {
        Assert.assertEquals("B", gradecalculation.grade(65));
    }

    @Test
    public void testGradeA() {
        Assert.assertEquals("A", gradecalculation.grade(75));
    }

    @Test
    public void testGradeAplus() {
        Assert.assertEquals("A+", gradecalculation.grade(85));
    }

    @Test
    public void testGradeO() {
        Assert.assertEquals("O", gradecalculation.grade(95));
    }

    @Test
     public void testNegativePercentage() {
     Assert.assertThrows(IllegalArgumentException.class, () -> {
            gradecalculation.grade(-10);
        });
     }

    @Test
    public void testPercentageAbove100() {
        Assert.assertThrows(IllegalArgumentException.class, () -> {
            gradecalculation.grade(110);
        });
    }

}
