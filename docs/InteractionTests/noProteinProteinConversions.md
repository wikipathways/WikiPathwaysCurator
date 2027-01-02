# Protein converted into another protein

This test checks for interactions where `mim-conversion` is used between two different proteins.

## Why does this fail show up?

The listed interactions say that one protein is converted into another protein, which is rarely what is meant.
In PathVisio, `mim-conversion` looks the same as a regular `Arrow`, so it is easily used by mistake.

## Curation action

Check in the literature what the interaction describes, and replace `mim-conversion` by the type that fits. For
example, use `mim-stimulation` or `mim-inhibition` if the first protein regulates the second, or `Arrow` if it is not
known how they interact.

A protein can be converted into another one when it is cleaved, like the SARS-CoV-2 spike protein. If that is the case
here, `mim-cleavage` may describe it better. If the conversion is correct,
[report it here](https://github.com/wikipathways/WikiPathwaysCurator/issues), so that the test can allow it.
