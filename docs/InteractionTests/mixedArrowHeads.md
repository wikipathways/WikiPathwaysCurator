# Reactions with different arrowheads

A reaction can be drawn with more than one interaction: a main interaction, for example between two metabolites,
and other interactions that are connected to an anchor on it, for example for ATP and ADP. Together they are one
reaction, and should have the same type of arrowhead.

## Why does this fail show up?

The main interaction and an interaction connected to one of its anchors have different arrowheads. For example, the
first is `Directed` (`Arrow` in GPML) and the second a `Conversion` (`mim-conversion` in GPML). It is then not clear
what type of reaction it is, and it is not included in the WPRDF.

Enzymes and other regulators are not reported: they have their arrowhead at the anchor, and it is expected to be
different.

## Curation action

Give both interactions the same arrowhead. For metabolic reactions, this normally is `mim-conversion`.
