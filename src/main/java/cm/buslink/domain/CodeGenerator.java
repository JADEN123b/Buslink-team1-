package cm.buslink.domain;

import java.util.UUID;
public class CodeGenerator {

    public static String generateCode()  {
        return "CODE-" + UUID.randomUUID().toString();
    }
}
