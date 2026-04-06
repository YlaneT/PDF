package ytu.pdf.convert;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ytu.pdf.util.Util;

import java.io.File;
import java.util.Scanner;

import static ytu.pdf.util.Util.*;

public class Actions {
	private static final Logger log = LogManager.getLogger(Actions.class);


	/**
	 * Takes the file from the configuration file, extracts images of each page
	 * and places them in the image folder.
	 */
	public static void fileToImg () {
		File input = new File(Util.INPUT_FOLDER, Util.FILE);

		boolean ok = PdfToImages.run(input);
		if (!ok) {
			Util.abort();
		}
	}


	/**
	 * Takes the input folder from the configuration file, lists every file in it, extracts images of each page
	 * and places them in the image folder.
	 */
	public static void folderToImg () {
		File input = new File(Util.INPUT_FOLDER);

		if (input.exists() && input.isDirectory()) {
			File[] files = input.listFiles();

			if (files != null) {
				for(File f : files) {
					if (f.isFile()) {
						PdfToImages.run(f);
					}
				}
			}
		} else {
			log.error("The specified INPUT_FOLDER is invalid.");
			Util.abort();
		}
	}


	/**
	 * Takes the image folder from configuration file and adds every image there to a new PDF.
	 * <p>
	 * The images are taken in alphabetical order.
	 * <p>
	 * The PDF is written in the output folder and name according to configuration.
	 */
	public static void imagesToFile () {
		File imgDir = new File(IMAGE_FOLDER);
		File outDir = new File(OUTPUT_FOLDER);

		if (FILENAME == null || FILENAME.isBlank()) {
			log.error("The output filename is invalid.");
			abort();
		} else if (!imgDir.isDirectory() || !outDir.isDirectory()) {
			log.error("The image folder or the output folder is invalid.");
			abort();
		} else if (imgDir.listFiles().length == 0) {
			log.error("The image folder is empty.");
			abort();
		}
		verifyOutputFile(new File(OUTPUT_FOLDER, FILENAME));

		ImagesToPdf.run(imgDir);
	}


	private static void verifyOutputFile (File outFile) {
		if (outFile.exists()) {
			log.warn("{} already exists. Rename it or Delete it, then press a key to continue.", outFile.getPath());
			Scanner scanner = new Scanner(System.in);
			scanner.nextLine();
			verifyOutputFile(outFile);
		}
	}
}
