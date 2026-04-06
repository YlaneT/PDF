package ytu.pdf.convert;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import static ytu.pdf.util.Util.IMAGE_FOLDER;
import static ytu.pdf.util.Util.getFileName;

/**
 * Transforme un PDF en une liste d'images.
 */
public class PdfToImages {
	private static final Logger log = LogManager.getLogger(PdfToImages.class);


	/**
	 * Extracts pages from a pdf file as images.
	 *
	 * @param input File to extract pages from.
	 */
	public static boolean run (File input) {
		log.info("Start extraction of {} pages.", input.getName());
		try {
			try (PDDocument doc = PDDocument.load(input)) {
				PDFRenderer renderer = new PDFRenderer(doc);

				for(int i = 0 ; i < doc.getNumberOfPages() ; i++) {
					BufferedImage image     = renderer.renderImageWithDPI(i, 300); // good quality
					String        imageName = getFileName(input);
					File          file      = new File(IMAGE_FOLDER, imageName + "_page_" + (i + 1) + ".png");
					ImageIO.write(image, "png", file);
					log.info("File created : {}", file.getName());
				}
			}
			return true;
		} catch (IOException e) {
			log.error("Error while extracting images from PDF. {}", e.getMessage());
			return false;
		}
	}
}
