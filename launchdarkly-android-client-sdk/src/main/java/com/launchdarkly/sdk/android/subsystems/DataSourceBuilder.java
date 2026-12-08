package com.launchdarkly.sdk.android.subsystems;

/**
 * Interface for building FDv2 initializers and synchronizers.
 *
 * @param <TDataSource> the type of data source component being built (e.g. {@link Initializer} or {@link Synchronizer})
 * @see DataSourceBuildInputs
 */
public interface DataSourceBuilder<TDataSource> {
    /**
     * Builds a data source instance based on the provided inputs.
     *
     * @param inputs the build inputs providing dependencies and configuration
     * @return the built data source instance
     */
    TDataSource build(DataSourceBuildInputs inputs);
}
