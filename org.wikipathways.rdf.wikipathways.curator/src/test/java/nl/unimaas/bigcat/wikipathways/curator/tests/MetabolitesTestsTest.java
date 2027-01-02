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
 * Tests the curation tests in {@link MetabolitesTests}. Each curation test has two GPML files, which
 * only differ in what the curation test checks: one for which it passes, and one for which it fails.
 */
public class MetabolitesTestsTest {

	@Test
	public void metaboliteAlsoOtherType_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/metaboliteAlsoOtherType/pass.gpml");
		List<IAssertion> assertions = MetabolitesTests.metaboliteAlsoOtherType(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void metaboliteAlsoOtherType_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/metaboliteAlsoOtherType/fail.gpml");
		List<IAssertion> assertions = MetabolitesTests.metaboliteAlsoOtherType(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("(CHEBI:32816) is found to be GeneProduct"), assertions.get(1).getDetails());
	}

	@Test
	public void chemspiderIDsNotMarkedAsMetabolite_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/chemspiderIDsNotMarkedAsMetabolite/pass.gpml");
		List<IAssertion> assertions = MetabolitesTests.chemspiderIDsNotMarkedAsMetabolite(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void chemspiderIDsNotMarkedAsMetabolite_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/chemspiderIDsNotMarkedAsMetabolite/fail.gpml");
		List<IAssertion> assertions = MetabolitesTests.chemspiderIDsNotMarkedAsMetabolite(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("96901"), assertions.get(1).getDetails());
	}

	@Test
	public void HMDBIDsNotMarkedAsMetabolite_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/HMDBIDsNotMarkedAsMetabolite/pass.gpml");
		List<IAssertion> assertions = MetabolitesTests.HMDBIDsNotMarkedAsMetabolite(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void HMDBIDsNotMarkedAsMetabolite_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/HMDBIDsNotMarkedAsMetabolite/fail.gpml");
		List<IAssertion> assertions = MetabolitesTests.HMDBIDsNotMarkedAsMetabolite(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("HMDB0000243"), assertions.get(1).getDetails());
	}

	@Test
	public void KEGGIDsNotMarkedAsMetabolite_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/KEGGIDsNotMarkedAsMetabolite/pass.gpml");
		List<IAssertion> assertions = MetabolitesTests.KEGGIDsNotMarkedAsMetabolite(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void KEGGIDsNotMarkedAsMetabolite_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/KEGGIDsNotMarkedAsMetabolite/fail.gpml");
		List<IAssertion> assertions = MetabolitesTests.KEGGIDsNotMarkedAsMetabolite(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("C00022"), assertions.get(1).getDetails());
	}

	@Test
	public void casNumbersNotMarkedAsMetabolite_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/casNumbersNotMarkedAsMetabolite/pass.gpml");
		List<IAssertion> assertions = MetabolitesTests.casNumbersNotMarkedAsMetabolite(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void casNumbersNotMarkedAsMetabolite_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/casNumbersNotMarkedAsMetabolite/fail.gpml");
		List<IAssertion> assertions = MetabolitesTests.casNumbersNotMarkedAsMetabolite(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("127-17-3"), assertions.get(1).getDetails());
	}

	@Test
	public void metabolitesWithAnEnsembleID_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/metabolitesWithAnEnsembleID/pass.gpml");
		List<IAssertion> assertions = MetabolitesTests.metabolitesWithAnEnsembleID(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void metabolitesWithAnEnsembleID_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/metabolitesWithAnEnsembleID/fail.gpml");
		List<IAssertion> assertions = MetabolitesTests.metabolitesWithAnEnsembleID(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("ENSG00000141510"), assertions.get(1).getDetails());
	}

	@Test
	public void metabolitesWithAnEntrezGeneID_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/metabolitesWithAnEntrezGeneID/pass.gpml");
		List<IAssertion> assertions = MetabolitesTests.metabolitesWithAnEntrezGeneID(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void metabolitesWithAnEntrezGeneID_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/metabolitesWithAnEntrezGeneID/fail.gpml");
		List<IAssertion> assertions = MetabolitesTests.metabolitesWithAnEntrezGeneID(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("7157"), assertions.get(1).getDetails());
	}

	@Test
	public void ChEBIIDsNotMarkedAsMetabolite_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/ChEBIIDsNotMarkedAsMetabolite/pass.gpml");
		List<IAssertion> assertions = MetabolitesTests.ChEBIIDsNotMarkedAsMetabolite(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void ChEBIIDsNotMarkedAsMetabolite_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/ChEBIIDsNotMarkedAsMetabolite/fail.gpml");
		List<IAssertion> assertions = MetabolitesTests.ChEBIIDsNotMarkedAsMetabolite(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("CHEBI:32816"), assertions.get(1).getDetails());
	}

	@Test
	public void PubChemIDsNotMarkedAsMetabolite_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/PubChemIDsNotMarkedAsMetabolite/pass.gpml");
		List<IAssertion> assertions = MetabolitesTests.PubChemIDsNotMarkedAsMetabolite(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void PubChemIDsNotMarkedAsMetabolite_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/PubChemIDsNotMarkedAsMetabolite/fail.gpml");
		List<IAssertion> assertions = MetabolitesTests.PubChemIDsNotMarkedAsMetabolite(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("1060"), assertions.get(1).getDetails());
	}

	@Test
	public void PubChemSubstanceIDsNotMarkedAsMetabolite_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/PubChemSubstanceIDsNotMarkedAsMetabolite/pass.gpml");
		List<IAssertion> assertions = MetabolitesTests.PubChemSubstanceIDsNotMarkedAsMetabolite(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void PubChemSubstanceIDsNotMarkedAsMetabolite_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/PubChemSubstanceIDsNotMarkedAsMetabolite/fail.gpml");
		List<IAssertion> assertions = MetabolitesTests.PubChemSubstanceIDsNotMarkedAsMetabolite(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("3324"), assertions.get(1).getDetails());
	}

	@Test
	public void PubChemIDsNotNumbers_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/PubChemIDsNotNumbers/pass.gpml");
		List<IAssertion> assertions = MetabolitesTests.PubChemIDsNotNumbers(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void PubChemIDsNotNumbers_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/PubChemIDsNotNumbers/fail.gpml");
		List<IAssertion> assertions = MetabolitesTests.PubChemIDsNotNumbers(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("CID1060"), assertions.get(1).getDetails());
	}

	@Test
	public void PubChemSubstanceIDsNotNumbers_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/PubChemSubstanceIDsNotNumbers/pass.gpml");
		List<IAssertion> assertions = MetabolitesTests.PubChemSubstanceIDsNotNumbers(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void PubChemSubstanceIDsNotNumbers_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/PubChemSubstanceIDsNotNumbers/fail.gpml");
		List<IAssertion> assertions = MetabolitesTests.PubChemSubstanceIDsNotNumbers(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("SID3324"), assertions.get(1).getDetails());
	}

	@Test
	public void tooManyInChIKeys_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/tooManyInChIKeys/pass.gpml",
				"MetabolitesTests/tooManyInChIKeys/mappings.tsv");
		List<IAssertion> assertions = MetabolitesTests.tooManyInChIKeys(helper, null);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void tooManyInChIKeys_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/tooManyInChIKeys/fail.gpml",
				"MetabolitesTests/tooManyInChIKeys/mappings.tsv");
		List<IAssertion> assertions = MetabolitesTests.tooManyInChIKeys(helper, null);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("Oxytocin 50-56-6 with InChIKeys: "), assertions.get(1).getDetails());
	}

	@Test
	public void achiralAminoAcids_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/achiralAminoAcids/pass.gpml",
				"MetabolitesTests/achiralAminoAcids/mappings.tsv");
		List<IAssertion> assertions = MetabolitesTests.achiralAminoAcids(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void achiralAminoAcids_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("MetabolitesTests/achiralAminoAcids/fail.gpml",
				"MetabolitesTests/achiralAminoAcids/mappings.tsv");
		List<IAssertion> assertions = MetabolitesTests.achiralAminoAcids(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("Alanine CHEBI:16449"), assertions.get(1).getDetails());
	}

}
