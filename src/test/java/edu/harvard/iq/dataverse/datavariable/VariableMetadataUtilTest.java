package edu.harvard.iq.dataverse.datavariable;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VariableMetadataUtilTest {

    @Test
    void detectsChangedWeightedCategoryFrequency() {
        VariableMetadata oldMetadata = metadataWithWeightedFrequency(1.0);
        VariableMetadata newMetadata = metadataWithWeightedFrequency(2.0);

        assertFalse(VariableMetadataUtil.compareVarMetadata(oldMetadata, newMetadata));
    }

    @Test
    void treatsUnchangedWeightedCategoryFrequencyAsEqual() {
        VariableMetadata oldMetadata = metadataWithWeightedFrequency(1.0);
        VariableMetadata newMetadata = metadataWithWeightedFrequency(1.0);

        assertTrue(VariableMetadataUtil.compareVarMetadata(oldMetadata, newMetadata));
    }

    @Test
    void detectsAddedWeightedCategoryFrequency() {
        VariableMetadata oldMetadata = new VariableMetadata();
        VariableMetadata newMetadata = metadataWithWeightedFrequency(1.0);

        assertFalse(VariableMetadataUtil.compareVarMetadata(oldMetadata, newMetadata));
    }

    private static VariableMetadata metadataWithWeightedFrequency(double weightedFrequency) {
        VariableMetadata metadata = new VariableMetadata();
        VariableCategory category = new VariableCategory();
        category.setValue("1");
        CategoryMetadata categoryMetadata = new CategoryMetadata(metadata, category);
        categoryMetadata.setWfreq(weightedFrequency);
        metadata.getCategoriesMetadata().add(categoryMetadata);
        return metadata;
    }
}
