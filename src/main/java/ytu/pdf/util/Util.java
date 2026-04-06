package ytu.pdf.util;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ytu.pdf.config.Props;

import java.io.File;

public class Util {
	private static final Logger log           = LogManager.getLogger(Util.class);
	public static final  String CONFIG        = "src/main/resources/PdfManipulation/application.properties";

	public static final  String FILE          = Props.getProperty("FILE", CONFIG);
	public static final  String INPUT_FOLDER  = Props.getProperty("INPUT_FOLDER", CONFIG);
	public static final  String IMAGE_FOLDER  = Props.getProperty("IMAGE_FOLDER", CONFIG);
	public static final  String OUTPUT_FOLDER = Props.getProperty("OUTPUT_FOLDER", CONFIG);
	public static final  String FILENAME      = Props.getProperty("FILENAME", CONFIG);


	/**
	 * Takes in a file. Returns its name without extension.
	 *
	 * @param f File
	 * @return File name without extension
	 */
	public static String getFileName (File f) {
		String fileName  = f.getName();
		int    lastPoint = fileName.lastIndexOf(".");

		if (lastPoint > 0) {
			return fileName.substring(0, lastPoint);
		}
		// No extension found, returns original name
		return fileName;
	}


	/**
	 * Takes in a file. Returns its extension.
	 *
	 * @param f File
	 * @return Extension of the file. Empty String if no extension was found.
	 */
	public static String getFileExt (File f) {
		String fileName  = f.getName();
		int    lastPoint = fileName.lastIndexOf(".");

		if (lastPoint > 0) {
			return fileName.substring(lastPoint + 1);
		}
		// No extension found, returns empty String
		return "";
	}


	/**
	 * Stops the execution in case of error.
	 */
	public static void abort () {
		log.error("Abort.");
		throw new RuntimeException();
	}
}
