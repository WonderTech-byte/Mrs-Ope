import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class TestBaseConverter{

    BaseConverter conveter = new BaseConverter();

    public void testConversionToBinary(){
        Assertions.assertEquals("101",conveter.binaryOf(5));
    }
    
}
