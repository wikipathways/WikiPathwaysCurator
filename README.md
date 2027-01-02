[![Java CI with Maven](https://github.com/wikipathways/WikiPathwaysCurator/actions/workflows/maven.yml/badge.svg)](https://github.com/wikipathways/WikiPathwaysCurator/actions/workflows/maven.yml)

# Unit tests for curating WikiPathways using SPARQL.

This code base runs a number of SPARQL queries wrapped in JUnit files to detect
issues in the GPML content, by assessing the WPRDF.

The repository is a Maven project with a parent `pom.xml` in the main folder and two
modules:

* `org.wikipathways.rdf.wikipathways.curator/`: the tests and the SPARQL queries they use
* `org.wikipathways.rdf.wikipathways.curator.junit/`: the JUnit classes that run these
  tests on the WikiPathways RDF

The documentation of the tests is in the `docs/` folder.

## License

MIT license

# Running the tests

First, you need to copy WikiPathways RDF file into a local folder, e.g.
`/tmp/doesntexist/`, and then you can run the tests with by setting a few
options. Run all `mvn` commands in the main folder:

```shell
mvn install -DOPSWPRDF=/tmp/doesntexist -DSUBSETPREFIX=wp9
```

This also creates the jar file, in `org.wikipathways.rdf.wikipathways.curator/target/`.

To create the jar file without running the tests on the RDF, build only the first module:

```shell
mvn install -pl org.wikipathways.rdf.wikipathways.curator -am
```

Or run a specific test:

```shell
mvn install -DOPSWPRDF=/tmp/doesntexist -DSUBSETPREFIX=wp9 -Dtest=nl.unimaas.bigcat.wikipathways.curator.EnsemblGenes
```

## Selection subsets of tests

JUnit was used to define groups of tests, which can be included and excluded on
runtime. For this, the `junit5.excludeGroups` and `junit5.groups` options
can be used. For example, to only run the VoID header file tests, do:

```shell
mvn install -DOPSWPRDF=/tmp/doesntexist -DSUBSETPREFIX=wp9 -Djunit5.groups=void
```

## SPARQL end point

If you wish to run the tests agains a SPARQL end point (e.g. http://sparql.wikipathways.org/),
then you run:

```shell
mvn install -DSPARQLEP=https://sparql.wikipathways.org/sparql
```

If you have the data loaded into a local [Blazegraph](https://github.com/blazegraph/database)
installation, then the command looks like:

```shell
mvn install -DSPARQLEP=http://localhost:9999/blazegraph/sparql
```
