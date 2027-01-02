/* Copyright (C) 2027  Egon Willighagen <egon.willighagen@gmail.com>
 *
 * All rights reserved.
 * 
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *   - Redistributions of source code must retain the above copyright
 *     notice, this list of conditions and the following disclaimer.
 *   - Redistributions in binary form must reproduce the above copyright
 *     notice, this list of conditions and the following disclaimer in the
 *     documentation and/or other materials provided with the distribution.
 *   - Neither the name of the <organization> nor the
 *     names of its contributors may be used to endorse or promote products
 *     derived from this software without specific prior written permission.
 * 
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 * ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 * WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 * DISCLAIMED. IN NO EVENT SHALL <COPYRIGHT HOLDER> BE LIABLE FOR ANY
 * DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 * (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 * LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND
 * ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 * (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 * SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
package nl.unimaas.bigcat.wikipathways.curator;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;

import org.apache.jena.rdf.model.Model;
import org.bridgedb.DataSource;
import org.bridgedb.IDMapperStack;
import org.bridgedb.Xref;
import org.bridgedb.file.IDMapperText;
import org.junit.jupiter.api.Assertions;
import org.pathvisio.io.rdf.utils.Utils;
import org.pathvisio.io.rdf.wp.Convertor;
import org.pathvisio.libgpml.model.PathwayModel;
import org.xml.sax.ErrorHandler;
import org.xml.sax.SAXParseException;

/**
 * Helper class to run curation tests on the RDF for a single GPML file.
 */
public class GPMLHelper {

	/**
	 * Reads a GPML file from the test resources and converts it into RDF. Like for the curation
	 * reports, this is the WPRDF and GPMLRDF together. BridgeDb is not used, so the RDF does not
	 * have identifier mappings. Use {@link #loadGPML(String, String)} for tests that need those.
	 *
	 * @param resource  the GPML file, e.g. "EnsemblTests/wrongEnsemblIDForFruitFlySpecies/pass.gpml"
	 * @throws AssertionError when the file is not valid according to the GPML XML Schema
	 * @throws Exception when the file is missing or cannot be converted
	 */
	public static SPARQLHelper loadGPML(String resource) throws Exception {
		PathwayModel pathway = readGPML(resource);
		return asRDF(pathway, new Convertor(pathway));
	}

	/**
	 * Like {@link #loadGPML(String)}, but adds identifier mappings to the WPRDF, with the BridgeDb
	 * plugin of the convertor. The mappings are read from a small tab-separated file, so that no
	 * BridgeDb mapping databases are needed. The first line has the names of the data sources,
	 * e.g. "HGNC" and "Ensembl", and each other line has identifiers that map to each other.
	 *
	 * @param resource  the GPML file
	 * @param mappings  the mapping file, e.g. "GeneTests/genesWithoutEnsemblMapping/mappings.tsv"
	 * @throws AssertionError when the GPML is not valid according to the GPML XML Schema
	 * @throws Exception when a file is missing or cannot be converted
	 */
	public static SPARQLHelper loadGPML(String resource, String mappings) throws Exception {
		PathwayModel pathway = readGPML(resource);
		URL mappingsFile = GPMLHelper.class.getClassLoader().getResource(mappings);
		if (mappingsFile == null) throw new IllegalArgumentException("Mapping file not found: " + mappings);
		IDMapperStack mapper = new IDMapperStack();
		mapper.addIDMapper(new IDMapperText(mappingsFile));

		String plugins = System.getProperty("rdf.plugins");
		System.setProperty("rdf.plugins", "bridgedb");
		try {
			return asRDF(pathway, new Convertor(pathway, Utils.WP_RDF_URL, mapper));
		} finally {
			if (plugins == null) System.clearProperty("rdf.plugins");
			else System.setProperty("rdf.plugins", plugins);
		}
	}

	private static PathwayModel readGPML(String resource) throws Exception {
		byte[] gpml = null;
		try (InputStream gpmlStream = GPMLHelper.class.getClassLoader().getResourceAsStream(resource)) {
			if (gpmlStream == null) throw new IllegalArgumentException("GPML file not found: " + resource);
			gpml = gpmlStream.readAllBytes();
		}
		assertValidGPML(resource, gpml);

		PathwayModel pathway = new PathwayModel();
		pathway.readFromXml(new ByteArrayInputStream(gpml), false); // false: already validated
		DataSource wpSource = DataSource.register("Wp", "WikiPathways").asDataSource();
		pathway.getPathway().setXref(new Xref("WP1", wpSource));
		return pathway;
	}

	/**
	 * Asserts that the GPML is valid according to the XML Schema of its GPML version, which comes
	 * with libGPML. The message of the failing assertion lists all problems, with line numbers.
	 */
	private static void assertValidGPML(String resource, byte[] gpml) throws Exception {
		String version = new String(gpml, StandardCharsets.UTF_8).contains("http://pathvisio.org/GPML/2021")
			? "GPML2021" : "GPML2013a";
		URL xsd = PathwayModel.class.getClassLoader().getResource(version + ".xsd");
		Assertions.assertNotNull(xsd, "XML Schema not found: " + version + ".xsd");
		Validator validator = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI)
			.newSchema(xsd).newValidator();

		List<String> problems = new ArrayList<>();
		validator.setErrorHandler(new ErrorHandler() {
			@Override
			public void warning(SAXParseException exception) {} // does not make the GPML invalid
			@Override
			public void error(SAXParseException exception) {
				problems.add("line " + exception.getLineNumber() + ": " + exception.getMessage());
			}
			@Override
			public void fatalError(SAXParseException exception) throws SAXParseException {
				error(exception);
				throw exception; // not well-formed, so the rest cannot be read
			}
		});
		try {
			validator.validate(new StreamSource(new ByteArrayInputStream(gpml)));
		} catch (SAXParseException exception) {
			// already in the list of problems
		}
		if (!problems.isEmpty()) {
			Assertions.fail(resource + " is not valid " + version + ":\n" + String.join("\n", problems));
		}
	}

	private static SPARQLHelper asRDF(PathwayModel pathway, Convertor wpConvertor) {
		Model model = wpConvertor.asRDF();
		model.add(new org.pathvisio.io.rdf.gpml.Convertor(pathway).asRDF());
		return new SPARQLHelper(model);
	}

}
