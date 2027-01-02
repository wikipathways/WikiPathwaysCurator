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
 * Tests the curation tests in {@link EnsemblTests}. Each curation test has two GPML files, which
 * only differ in what the curation test checks: one for which it passes, and one for which it fails.
 */
public class EnsemblTestsTest {

	@Test
	public void outdatedIdentifiers_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("EnsemblTests/outdatedIdentifiers/pass.gpml");
		List<IAssertion> assertions = EnsemblTests.outdatedIdentifiers(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void outdatedIdentifiers_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("EnsemblTests/outdatedIdentifiers/fail.gpml");
		List<IAssertion> assertions = EnsemblTests.outdatedIdentifiers(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("ENSG00000105663"), assertions.get(1).getDetails());
	}

	@Test
	public void wrongEnsemblIDForHumanSpecies_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("EnsemblTests/wrongEnsemblIDForHumanSpecies/pass.gpml");
		List<IAssertion> assertions = EnsemblTests.wrongEnsemblIDForHumanSpecies(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void wrongEnsemblIDForHumanSpecies_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("EnsemblTests/wrongEnsemblIDForHumanSpecies/fail.gpml");
		List<IAssertion> assertions = EnsemblTests.wrongEnsemblIDForHumanSpecies(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("ENSMUSG00000059552"), assertions.get(1).getDetails());
	}

	@Test
	public void wrongEnsemblIDForRatSpecies_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("EnsemblTests/wrongEnsemblIDForRatSpecies/pass.gpml");
		List<IAssertion> assertions = EnsemblTests.wrongEnsemblIDForRatSpecies(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void wrongEnsemblIDForRatSpecies_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("EnsemblTests/wrongEnsemblIDForRatSpecies/fail.gpml");
		List<IAssertion> assertions = EnsemblTests.wrongEnsemblIDForRatSpecies(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("ENSG00000141510"), assertions.get(1).getDetails());
	}

	@Test
	public void wrongEnsemblIDForCowSpecies_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("EnsemblTests/wrongEnsemblIDForCowSpecies/pass.gpml");
		List<IAssertion> assertions = EnsemblTests.wrongEnsemblIDForCowSpecies(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void wrongEnsemblIDForCowSpecies_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("EnsemblTests/wrongEnsemblIDForCowSpecies/fail.gpml");
		List<IAssertion> assertions = EnsemblTests.wrongEnsemblIDForCowSpecies(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("ENSG00000141510"), assertions.get(1).getDetails());
	}

	@Test
	public void wrongEnsemblIDForMouseSpecies_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("EnsemblTests/wrongEnsemblIDForMouseSpecies/pass.gpml");
		List<IAssertion> assertions = EnsemblTests.wrongEnsemblIDForMouseSpecies(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void wrongEnsemblIDForMouseSpecies_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("EnsemblTests/wrongEnsemblIDForMouseSpecies/fail.gpml");
		List<IAssertion> assertions = EnsemblTests.wrongEnsemblIDForMouseSpecies(helper);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("ENSG00000141510"), assertions.get(1).getDetails());
	}

	@Test
	public void wrongEnsemblIDForFruitFlySpecies_pass() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("EnsemblTests/wrongEnsemblIDForFruitFlySpecies/pass.gpml");
		List<IAssertion> assertions = EnsemblTests.wrongEnsemblIDForFruitFlySpecies(helper, null);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(0, assertions.get(1).getValue(), assertions.get(1).getDetails());
	}

	@Test
	public void wrongEnsemblIDForFruitFlySpecies_fail() throws Exception {
		SPARQLHelper helper = GPMLHelper.loadGPML("EnsemblTests/wrongEnsemblIDForFruitFlySpecies/fail.gpml");
		List<IAssertion> assertions = EnsemblTests.wrongEnsemblIDForFruitFlySpecies(helper, null);
		assertEquals(2, assertions.size());
		assertNotNull(assertions.get(0).getValue());
		assertEquals(1, assertions.get(1).getValue(), assertions.get(1).getDetails());
		assertTrue(assertions.get(1).getDetails().contains("ENSG00000087085"), assertions.get(1).getDetails());
	}

}
