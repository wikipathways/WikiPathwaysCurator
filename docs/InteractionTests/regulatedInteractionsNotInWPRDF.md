# Regulated interactions that are not in the WPRDF

In an enzymatic reaction, one interaction connects the metabolites, and a second interaction connects the
enzyme to an anchor on the first. A `DataNode` without an identifier is not included in the WPRDF. If the
first interaction has such a `DataNode`, it can be left out of the WPRDF too, or have no participants. The
second interaction then has nothing to act on.

## Why does this fail show up?

Another interaction is connected to an anchor of the reported interaction, but the WPRDF does not have the
reported interaction with participants. It is connected to at least one `DataNode` without an identifier,
which is the likely cause.

## Curation action

Add the missing identifier to the listed `DataNode`s.
[This WikiPathways Academy](https://academy.wikipathways.org/stages/draw-geneproduct/) page describes how.
