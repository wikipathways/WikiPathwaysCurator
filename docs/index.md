# WikiPathways curation tests

These are all curation tests, per test class. Each class has the tests about one theme, like a kind of identifier or a
part of the pathway. The curation reports show the title of a test, or else the names of the test class and the test,
e.g. `CASMetabolitesTests.outdatedIdentifiers`.

Tests with a link have a page that explains why the fail shows up, and what you can do about it. The other tests do not
have such a page yet.

## BridgeDbMappingsTests

* `hasSomeChemSpiderMappings`
* `hasSomeEnsemblMappings`
* `hasSomeEntrezGeneMappings`
* `hasSomeHMDBMappings`
* `hasSomeUniprotMappings`

## CASMetabolitesTests

* `deletedCASIdentifiers`
* `outdatedIdentifiers`

## ChEBIMetabolitesTests

* `chebiDataTypo`
* `faultyChEBIChEBIIdentifiers`
* `faultyChEBIIdentifiers`
* `neutralIons`
* `secondaryChEBIIdentifiers`

## ChemSpiderTests

* `chemSpiderIDsNotNumbers`
* `outdatedIdentifiers`

## CovidDiseaseMapsTests

* `interactionsWithoutReferences`: [Interactions without references](CovidDiseaseMapsTests/interactionsWithoutReferences.md)
* `missingHGNC`: [Genes without a HGNC identifier](CovidDiseaseMapsTests/missingHGNC.md)

## DataNodesTests

* `dataNodesWithoutIdentifier`: [Data nodes without an identifier](DataNodesTests/dataNodesWithoutIdentifier.md)
* `otherDataSource`
* `unknownTypes`: [Datanodes of unknown type](DataNodesTests/unknownTypes.md)
* `unknownTypes_knownDatasource`: [Data nodes with type 'Unknown'](DataNodesTests/unknownTypes_knownDatasource.md)
* `unknownTypes_Reactome`
* `wrongWikiPathwaysID`: [Incorrect WikiPathways identifiers](DataNodesTests/wrongWikiPathwaysID.md)

## EnsemblTests

* `outdatedIdentifiers`: [Outdated Ensembl identifiers](EnsemblTests/outdatedIdentifiers.md)
* `wrongEnsemblIDForCowSpecies`: [Ensembl identifiers for the wrong species in a cow pathway](EnsemblTests/wrongEnsemblIDForCowSpecies.md)
* `wrongEnsemblIDForFruitFlySpecies`: [Ensembl identifiers for the wrong species in a fruit fly pathway](EnsemblTests/wrongEnsemblIDForFruitFlySpecies.md)
* `wrongEnsemblIDForHumanSpecies`: [Ensembl identifiers for the wrong species in a human pathway](EnsemblTests/wrongEnsemblIDForHumanSpecies.md)
* `wrongEnsemblIDForMouseSpecies`: [Ensembl identifiers for the wrong species in a mouse pathway](EnsemblTests/wrongEnsemblIDForMouseSpecies.md)
* `wrongEnsemblIDForRatSpecies`: [Ensembl identifiers for the wrong species in a rat pathway](EnsemblTests/wrongEnsemblIDForRatSpecies.md)

## GeneralTests

* `curationAndHypothetical`
* `curationAndNeedsWork`
* `curationAndReactome`
* `dataNodeWithoutGraphId`
* `duplicateTitles`
* `emptyDataSources`: Data nodes with an identifier but an empty data source
* `emptyLabelOfNodeWithIdentifier`
* `groupsHaveDetail`
* `noTags`
* `nullDataSources`
* `recentness`
* `stockComments`: [The pathway contains stock comments](GeneralTests/stockComments.md)
* `titlesShortEnough`: [The pathwaytitle is too long](GeneralTests/titlesShortEnough.md)
* `undefinedDataSources`
* `undefinedIdentifier`
* `weirdCharacterTitles`

## GeneTests

* `affyProbeIdentifiersNotCorrect`: [Affymetrix probe identifiers that do not look right](GeneTests/affyProbeIdentifiersNotCorrect.md)
* `entrezGeneIdentifiersNotNumber`: [NCBI Gene identifier is not an integer](GeneTests/entrezGeneIdentifiersNotNumber.md)
* `genesWithoutEnsemblMapping`: [Genes with identifier but no Ensembl identifier mapping](GeneTests/genesWithoutEnsemblMapping.md)
* `nonNumericHGNCAccessionNumbers`: [HGNC accession number is not a number](GeneTests/nonNumericHGNCAccessionNumbers.md)
* `numericHGNCIDs`: [HGNC symbol is a number](GeneTests/numericHGNCIDs.md)
* `outdatedIdentifiers`: [Outdated HGNC symbols](GeneTests/outdatedIdentifiers.md)

## HMDBMetabolitesTests

* `correctFormat`
* `outdatedIdentifiers`

## HMDBSecMetabolitesTests

* `nonExisting`
* `oldFormat`
* `outdatedIdentifiers`

## IMDPathwayTests

* `allMetabolitesInteract`: [All metabolites are involved in interactions](IEMPathwayTests/allMetabolitesInteract.md)
* `catalystsWithCommonDataSource`
* `diseasesHaveIdentifiers`
* `metabolicConversionIdentifiersCommon`: [Common metabolite-metabolite conversion identifier](IEMPathwayTests/metabolicConversionIdentifiersCommon.md)
* `metabolicConversions`: [Unexpected metabolic conversion](IEMPathwayTests/metabolicConversions.md)
* `omimIdentifiers`

## InteractionTests

* `incorrectKEGGIdentifiers`
* `interactionsWithLabels`: [Interactions with Labels](InteractionTests/interactionsWithLabels.md)
* `interactionsWithUnconnectedPoints`: [Interactions with unconnected points](InteractionTests/UnconnectedPoints.md)
* `mixedArrowHeads`: [Reactions with different arrowheads](InteractionTests/mixedArrowHeads.md)
* `noGeneProteinConversions`: [Possibly wrong MIM type for Gene-Protein conversions](InteractionTests/noGeneProteinConversions.md)
* `noMetaboliteToNonMetaboliteConversions`: [No metabolite to non-metabolite conversions](InteractionTests/noMetaboliteToNonMetaboliteConversions.md)
* `nonNumericIDs`: [Non-numeric identifiers](InteractionTests/nonNumericIDs.md)
* `noNonMetaboliteToMetaboliteConversions`: [No non-metabolite to metabolite conversions](InteractionTests/noNonMetaboliteToMetaboliteConversions.md)
* `noProteinProteinConversions`: [Protein converted into another protein](InteractionTests/noProteinProteinConversions.md)
* `possibleTranslocations`: [Possible MIM translocation](InteractionTests/possibleTranslocations.md)
* `regulatedInteractionsNotInWPRDF`: [Regulated interactions with missing data node identifier](InteractionTests/regulatedInteractionsNotInWPRDF.md)

## KEGGMetaboliteTests

* `hasCPDprefix`
* `noCnumber`

## LIPIDMAPSTests

* `onlyLIPIDMAPS`: [Only LIPID MAPS identifiers](LIPIDMAPSTests/onlyLIPIDMAPS.md)
* `retiredIdentifiers`: [Retired LIPID MAPS identifiers](LIPIDMAPSTests/retiredIdentifiers.md)

## MetabolitesTests

* `achiralAminoAcids`: [Identifier used of a amino acid with undefined stereochemistry](MetabolitesTests/achiralAminoAcids.md)
* `casNumbersNotMarkedAsMetabolite`: [CAS identifier for a data node that is not a metabolite](MetabolitesTests/casNumbersNotMarkedAsMetabolite.md)
* `ChEBIIDsNotMarkedAsMetabolite`: [ChEBI identifier for a data node that is not a metabolite](MetabolitesTests/ChEBIIDsNotMarkedAsMetabolite.md)
* `chemspiderIDsNotMarkedAsMetabolite`: [ChemSpider identifier for a data node that is not a metabolite](MetabolitesTests/chemspiderIDsNotMarkedAsMetabolite.md)
* `HMDBIDsNotMarkedAsMetabolite`: [HMDB identifier for a data node that is not a metabolite](MetabolitesTests/HMDBIDsNotMarkedAsMetabolite.md)
* `KEGGIDsNotMarkedAsMetabolite`: [KEGG Compound identifier for a data node that is not a metabolite](MetabolitesTests/KEGGIDsNotMarkedAsMetabolite.md)
* `metaboliteAlsoOtherType`: [ChEBI identifier for a data node with another type](MetabolitesTests/metaboliteAlsoOtherType.md)
* `metabolitesWithAnEnsembleID`: [Metabolite with an Ensembl identifier](MetabolitesTests/metabolitesWithAnEnsembleID.md)
* `metabolitesWithAnEntrezGeneID`: [Metabolite with an NCBI Gene identifier](MetabolitesTests/metabolitesWithAnEntrezGeneID.md)
* `metabolitesWithDbButNoIdentifier`
* `metabolitesWithIdentifierButNoDb`
* `PubChemIDsNotMarkedAsMetabolite`: [PubChem Compound identifier for a data node that is not a metabolite](MetabolitesTests/PubChemIDsNotMarkedAsMetabolite.md)
* `PubChemIDsNotNumbers`: [PubChem Compound identifier is not a number](MetabolitesTests/PubChemIDsNotNumbers.md)
* `PubChemSubstanceIDsNotMarkedAsMetabolite`: [PubChem Substance identifier for a data node that is not a metabolite](MetabolitesTests/PubChemSubstanceIDsNotMarkedAsMetabolite.md)
* `PubChemSubstanceIDsNotNumbers`: [PubChem Substance identifier is not a number](MetabolitesTests/PubChemSubstanceIDsNotNumbers.md)
* `tooManyInChIKeys`: [Too many InChIKeys for the used identifier](MetabolitesTests/tooManyInChIKeys.md)

## MetaboliteStructureTests

* `atLeastFifteenMetabolites`
* `isPartOfAPathway`

## OutdatedDataSourcesTests

* `discontinuedUniGene`
* `gpml2021transition`
* `noInChIDataSourceYet`
* `oldUniprotSwissProt`
* `outdatedChemSpiderDataSource`
* `outdatedECNumberDataSource`
* `outdatedEnsemblCapsSource`
* `outdatedEnsemblChickenDataSource`
* `outdatedEnsemblCowDataSource`
* `outdatedEnsemblHumanDataSource`
* `outdatedEnsemblHumanDataSourceFromGPML`
* `outdatedEnsemblMouseDataSource`
* `outdatedEnsemblMouseDataSourceFromGPML`
* `outdatedEnsemblYeastDataSource`
* `outdatedKeggCompoundDataSource`
* `outdatedKeggCompoundDataSource2`
* `outdatedKeggEnzymeDataSource`
* `outdatedKeggOrthologDataSource`
* `outdatedUniprot`
* `outdatedUniprot2`
* `outdatedUniprot3`
* `outdatedUniprot4`
* `wrongPubChem`
* `wrongWikipathwaysSpelling`

## PathwayTests

* `allEmptyDescriptions`: [Pathway description is empty](PathwayTests/allEmptyDescriptions.md)
* `allMissingDescriptions`: [Pathway description is missing](PathwayTests/allMissingDescriptions.md)
* `allShortDescriptions`: [Pathway description is too short](PathwayTests/allShortDescriptions.md)
* `deletedPathways`: [Deleted pathways](PathwayTests/deletedPathways.md)
* `linksToDeletedPathways`
* `linksToDeletedPathways_All`
* `mediawikiLinks`
* `multipleDescriptions`: Pathway has more than one GPML description
* `oldLicenses`
* `speciesMismatch`
* `testRoundedRectangle`
* `youMustCite`

## ProteinsTests

* `wrongBrendaFormat`
* `wrongEnzymeNomenclatureFormat`

## PubChemMetabolitesTests

* `nonExistingIdentifiers`
* `nonLive2LiveIdentifiers`
* `nonNumericIDs`

## ReferencesTests

* `atLeastOneReference`: [At least one reference](ReferencesTests/atLeastOneReference.md)
* `citesRetractedArticle`
* `nonNumericPubMedIDs`
* `outdatedPubMedIdentifiers`
* `unexpectedPubMedIdentifier`
* `zeroPubMedIDs`

## Sec2PriProjectTests

* `outdatedChEBIIdentifiers`: [ChEBI identifier has been retracted](Sec2PriProjectTests/outdatedChEBIIdentifiers.md)
* `outdatedHGNCAccessionNumber`: [HGNC Accession number has been retracted](Sec2PriProjectTests/outdatedHGNCAccessionNumber.md)
* `outdatedHGNCSymbol`: [HGNC Symbol has been retracted](Sec2PriProjectTests/outdatedHGNCSymbol.md)
* `outdatedHMDBIdentifiers`: [HMDB identifier has been retracted](Sec2PriProjectTests/outdatedHMDBIdentifiers.md)
* `outdatedNCBIIdentifiers`: [NCBI Gene identifier has been retracted](Sec2PriProjectTests/outdatedNCBIIdentifiers.md)
* `outdatedUniProtKBIdentifiers2`: [UniProtKB identifier has been retracted](Sec2PriProjectTests/outdatedUniProtKBIdentifiers2.md)

## UnicodeTests

* `ammonia`: [The ammonia formula can use Unicode](UnicodeTests/ammonia.md)
* `ammonium`: [The ammonium formula can use Unicode](UnicodeTests/ammonium.md)
* `bicarbonate`: [The bicarbonate ion formula can use Unicode](UnicodeTests/bicarbonate.md)
* `calcium`: [Calcium chemical formula can use Unicode](UnicodeTests/calcium.md)
* `carbondioxide`: [The carbon dioxide chemical formula can use Unicode](UnicodeTests/carbondioxide.md)
* `chloride`: [The chloride ion formula can use Unicode](UnicodeTests/chloride.md)
* `copper`: [The copper ion formula can use Unicode](UnicodeTests/copper.md)
* `copper2`: [The copper ion formula can use Unicode](UnicodeTests/copper2.md)
* `hydron`: [Hydron chemical formula can use Unicode](UnicodeTests/hydron.md)
* `iron2`: [The iron ion formula can use Unicode](UnicodeTests/iron2.md)
* `iron3`: [The iron ion formula can use Unicode](UnicodeTests/iron3.md)
* `magnesium`: [The magnesium ion formula can use Unicode](UnicodeTests/magnesium.md)
* `manganese`: [The manganese ion formula can use Unicode](UnicodeTests/manganese.md)
* `nitrate`: [The nitrate ion formula can use Unicode](UnicodeTests/nitrate.md)
* `oxygen`: [The oxygen chemical formula can use Unicode](UnicodeTests/oxygen.md)
* `ozone`: [The ozone chemical formula can use Unicode](UnicodeTests/ozone.md)
* `potassium`: [Potassium chemical formula can use Unicode](UnicodeTests/potassium.md)
* `sodium`: [Sodium chemical formula can use Unicode](UnicodeTests/sodium.md)
* `water`: [Water chemical formula can use Unicode](UnicodeTests/water.md)

## UniProtTests

* `allP62805`: [P62805 matches 14 genes](UniProtTests/allP62805.md)
* `deletedIdentifiers`
* `incorrectIdentifiers`
* `outdatedIdentifiers`
* `unreviewedIdentifiers`: [Unreviewed UniProtKB identifiers](UniProtTests/unreviewedIdentifiers.md)

## WikidataTests

* `casWithoutMapping`: CAS registry number without a match in Wikidata
* `chebiWithoutMapping`: [ChEBI identifier without a match in Wikidata](WikidataTests/chebiWithoutMapping.md)
* `chebiWithoutMapping_Reactome`
* `chemspiderCIDWithoutMapping`: ChemSpider Compound identifier without a match in Wikidata
* `duplicateWikidataMappings`
* `hmdbWithoutMapping`: HMDB identifier without a match in Wikidata
* `inchikeyWithoutMapping`: InChIKey without a match in Wikidata
* `keggWithoutMapping`: KEGG Compound identifier without a match in Wikidata
* `kNApSAcKWithoutMapping`
* `lipidMapsWithoutMapping`: [LIPID MAPS identifier without a match in Wikidata](WikidataTests/lipidMapsWithoutMapping.md)
* `noWikidataForGenes`
* `pubchemCIDWithoutMapping`: PubChem Compound identifier without a match in Wikidata
* `replaceWikipedia`
* `retiredIdentifiers`
* `wikDataTypo`
* `wikidataIdentifiersWrong`
