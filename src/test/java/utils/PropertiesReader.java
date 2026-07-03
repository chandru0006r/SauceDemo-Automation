package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesReader{
    public static Properties getProps() {
        Properties props = new Properties();

        try {
            FileInputStream fis = new FileInputStream(
                "src\\test\\resources\\config\\config.properties"
            );

            props.load(fis);

        } catch (IOException e) {
            e.printStackTrace();
        }

        return props;
    }

}
