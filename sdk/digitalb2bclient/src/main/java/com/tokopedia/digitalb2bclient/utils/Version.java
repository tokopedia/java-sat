package com.tokopedia.digitalb2bclient.utils;

import java.io.IOException;
import java.util.Properties;

public class Version {
    public String current;

    public Version() throws IOException {
        final Properties properties = new Properties();
        properties.load(this.getClass().getClassLoader().getResourceAsStream("project.properties"));
        this.current = properties.getProperty("version");
    }

}
