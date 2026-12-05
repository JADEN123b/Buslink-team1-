package cm.buslink;

import cm.buslink.domain.CodeGenerator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CodeGeneratorTest {

    @Test
    void shouldGenerateUniqueCodes() {
        String code1 = CodeGenerator.generateCode();
        String code2 = CodeGenerator.generateCode();

        assertNotNull(code1);
        assertNotNull(code2);
       assertNotEquals(code1, code2);
    }
}