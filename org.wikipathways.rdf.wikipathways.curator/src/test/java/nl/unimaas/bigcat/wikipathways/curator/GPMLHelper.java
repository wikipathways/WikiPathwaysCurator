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

import java.io.InputStream;

import org.apache.jena.rdf.model.Model;
import org.bridgedb.DataSource;
import org.bridgedb.Xref;
import org.pathvisio.libgpml.model.PathwayModel;

/**
 * Helper class to run curation tests on the RDF for a single GPML file.
 */
public class GPMLHelper {

	/**
	 * Reads a GPML file from the test resources and converts it into RDF. Like for the curation
	 * reports, this is the WPRDF and GPMLRDF together. BridgeDb is not used, so the RDF does not
	 * have identifier mappings.
	 *
	 * @param resource  the GPML file, e.g. "EnsemblTests/wrongEnsemblIDForFruitFlySpecies_pass.gpml"
	 * @throws Exception when the file is missing or not valid according to the GPML XML Schema
	 */
	public static SPARQLHelper loadGPML(String resource) throws Exception {
		PathwayModel pathway = new PathwayModel();
		try (InputStream gpmlStream = GPMLHelper.class.getClassLoader().getResourceAsStream(resource)) {
			if (gpmlStream == null) throw new IllegalArgumentException("GPML file not found: " + resource);
			pathway.readFromXml(gpmlStream, true); // true: validate against the XML Schema
		}
		DataSource wpSource = DataSource.register("Wp", "WikiPathways").asDataSource();
		pathway.getPathway().setXref(new Xref("WP1", wpSource));

		Model model = new org.pathvisio.io.rdf.wp.Convertor(pathway).asRDF();
		model.add(new org.pathvisio.io.rdf.gpml.Convertor(pathway).asRDF());
		return new SPARQLHelper(model);
	}

}
