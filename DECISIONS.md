# DataRx Design Decisions

## 1. Date of birth is a LocalDate, not a String
**Decision:** `dateOfBirth` uses `java.time.LocalDate`.
**Why:** A String accepts invalid dates; `@Past` only works on date types; age calculations for DUR checks need real dates; MySQL stores it as a DATE column.
**Rejected:** String.

## 2. Package-by-feature
**Decision:** Chose to do Package-by-feature type of organization of the code instead of Package-by-layer
**Why:** Because the code would be geared and custom towards what the business needs. Also, everything about the one feature is in one place. So instead of opening multiple different folders like how it would be in the package by layer with this model it would be just in one.
**Rejected:** Package-by-layer.


## 3. Phone 

