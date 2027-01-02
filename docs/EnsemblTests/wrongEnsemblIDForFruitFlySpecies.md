# Ensembl identifiers for the wrong species in a fruit fly pathway

A pathway for *Drosophila melanogaster* is expected to have genes of that species. Ensembl uses the FlyBase gene
identifiers for these, which start with `FBgn`, e.g. `FBgn0000024`.

## Why does this fail show up?

One or more genes in the pathway have Ensembl as data source, but an identifier that does not start with `FBgn`.
For example, `ENSG00000087085` is the identifier of a human gene.

This can happen when a pathway was converted from another species, and the identifier was not replaced. It can also be
that the data source is wrong, and that the identifier is from another database, like UniProt.

## Curation action

Look up the fruit fly gene in [Ensembl](https://www.ensembl.org/Drosophila_melanogaster/) or
[FlyBase](https://flybase.org/), and use the identifier that starts with `FBgn`. If the identifier is not from Ensembl,
correct the data source.

If the gene of the other species is intended, explain this in a comment on the data node.
