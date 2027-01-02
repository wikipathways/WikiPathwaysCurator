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
package nl.unimaas.bigcat.wikipathways.curator.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import nl.unimaas.bigcat.wikipathways.curator.GPMLHelper;
import nl.unimaas.bigcat.wikipathways.curator.SPARQLHelper;
import nl.unimaas.bigcat.wikipathways.curator.assertions.IAssertion;

/**
 * Tests the curation tests in {@link GeneTests}. Each curation test has two GPML files, which
 * only differ in what the curation test checks: one for which it passes, and one for which it fails.
 */
public class GeneTestsTest {

	@Test
	public void entrezGeneIdentifiersNotNumber_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("GeneTests/entrezGeneIdentifiersNotNumber/pass.gpml");
		List<IAssertion> assertions = GeneTests.entrezGeneIdentifiersNotNumber(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void entrezGeneIdentifiersNotNumber_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("GeneTests/entrezGeneIdentifiersNotNumber/fail.gpml");
		List<IAssertion> assertions = GeneTests.entrezGeneIdentifiersNotNumber(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("-> TP53, TP53"), assertions.get(1).getDetails());
	}

	@Test
	public void affyProbeIdentifiersNotCorrect_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("GeneTests/affyProbeIdentifiersNotCorrect/pass.gpml");
		List<IAssertion> assertions = GeneTests.affyProbeIdentifiersNotCorrect(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void affyProbeIdentifiersNotCorrect_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("GeneTests/affyProbeIdentifiersNotCorrect/fail.gpml");
		List<IAssertion> assertions = GeneTests.affyProbeIdentifiersNotCorrect(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("ENS:ENSG00000141510"), assertions.get(1).getDetails());
	}

	@Test
	public void outdatedIdentifiers_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("GeneTests/outdatedIdentifiers/pass.gpml");
		List<IAssertion> assertions = GeneTests.outdatedIdentifiers(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void outdatedIdentifiers_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("GeneTests/outdatedIdentifiers/fail.gpml");
		List<IAssertion> assertions = GeneTests.outdatedIdentifiers(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("has CARS but has been replaced by CARS1"), assertions.get(1).getDetails());
	}

	@Test
	public void numericHGNCIDs_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("GeneTests/numericHGNCIDs/pass.gpml");
		List<IAssertion> assertions = GeneTests.numericHGNCIDs(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void numericHGNCIDs_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("GeneTests/numericHGNCIDs/fail.gpml");
		List<IAssertion> assertions = GeneTests.numericHGNCIDs(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("11998"), assertions.get(1).getDetails());
	}

	@Test
	public void nonNumericHGNCAccessionNumbers_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("GeneTests/nonNumericHGNCAccessionNumbers/pass.gpml");
		List<IAssertion> assertions = GeneTests.nonNumericHGNCAccessionNumbers(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void nonNumericHGNCAccessionNumbers_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("GeneTests/nonNumericHGNCAccessionNumbers/fail.gpml");
		List<IAssertion> assertions = GeneTests.nonNumericHGNCAccessionNumbers(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("TP53 has TP53"), assertions.get(1).getDetails());
	}

	@Test
	public void genesWithoutEnsemblMapping_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("GeneTests/genesWithoutEnsemblMapping/pass.gpml",
				"GeneTests/genesWithoutEnsemblMapping/mappings.tsv");
		List<IAssertion> assertions = GeneTests.genesWithoutEnsemblMapping(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void genesWithoutEnsemblMapping_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("GeneTests/genesWithoutEnsemblMapping/fail.gpml",
				"GeneTests/genesWithoutEnsemblMapping/mappings.tsv");
		List<IAssertion> assertions = GeneTests.genesWithoutEnsemblMapping(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("KDR with datasource HGNC"), assertions.get(1).getDetails());
	}

}
