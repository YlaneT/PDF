package ytu.pdf.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.*;
import java.nio.file.Files;
import java.util.Properties;

public class Props {
	private static final Logger     log = LogManager.getLogger(Props.class);
	private static       Properties prop;
	private static       Properties secrets;


	private static Properties getSecretsInstance (String pathname) throws IOException {
		if (secrets == null) {
			if (pathname == null) {
				pathname = "src/main/resources/secrets.properties";
			}

			File propsFile = new File(pathname);

			try (InputStream input = Files.newInputStream(propsFile.toPath())) {
				secrets = new Properties();

				// Load properties file
				secrets.load(input);
				secrets.forEach((property, value) -> logPropError(property, value, false));
			} catch (IOException e) {
				log.error(e.getMessage());
			}
		}
		return secrets;
	}


	private static Properties getPropsInstance (String pathname) throws IOException {
		if (prop == null) {
			if (pathname == null) {
				pathname = "src/main/resources/application.properties";
			}

			File propsFile = new File(pathname);

			try (InputStream input = Files.newInputStream(propsFile.toPath())){
					prop = new Properties();

					// Load properties file
					prop.load(input);
					prop.forEach((property, value) -> logPropError(property, value, true));
			} catch (IOException e) {
				log.error(e.getMessage());
			}
		}
		return prop;
	}


	private static Properties getSecretsInstance () throws IOException {
		return getSecretsInstance( null);
	}


	private static Properties getPropsInstance () throws IOException {
		return getPropsInstance( null);
	}


	public static String getProperty (String property, String pathname) {
		try {
			return getPropsInstance(pathname).getProperty(property);
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}


	public static String getSecret (String secretName, String pathname) {
		try {
			return getSecretsInstance(pathname).getProperty(secretName);
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}


	public static String getProperty (String property) {
		return getProperty(property,  null);
	}


	public static String getSecret (String secretName) {
		return getSecret(secretName,  null);
	}


	public static void setProperty (String property, String value, String pathname) {
		if (pathname == null) {
			pathname = "src/main/resources/application.properties";
		}

		try (FileOutputStream out = new FileOutputStream(pathname)) {
			String previousValue = getPropsInstance().getProperty(property);
			getPropsInstance().setProperty(property, value);
			log.warn("Changing value of {} from \"{}\" to \"{}\"", property, previousValue, value);
			getPropsInstance().store(out, null);
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}


	private static void logPropError (Object property, Object value, boolean show) {
		if (value == null) {
			log.warn("Property : {} is not defined", property);
		} else if (show) {
			log.debug("Property {}\t = {}", property, value);
		}
	}
}
