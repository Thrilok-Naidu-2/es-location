package com.marksandspencer.dataextract.configuration;

import com.marksandspencer.blob.model.BlobContext;
import com.marksandspencer.blob.service.BlobManager;
import com.marksandspencer.blob.service.CloudBlobService;
import com.marksandspencer.dataextract.controller.ResponseBuilder;
import com.marksandspencer.dataextract.domain.Location;
import com.marksandspencer.dataextract.helper.ExtractTimeUtils;
import com.marksandspencer.dataextract.helper.ExtractUtility;
import com.marksandspencer.dataextract.repository.DataExtractStatusRepository;
import com.marksandspencer.dataextract.repository.LocationRepository;
import com.marksandspencer.dataextract.service.DataExtractService;
import com.marksandspencer.dataextract.service.DataExtractStatusHelper;
import com.marksandspencer.dataextract.service.DataExtractorAsync;
import com.marksandspencer.dataextract.service.impl.DataExtractServiceImpl;
import io.micronaut.context.annotation.Factory;
import io.micronaut.context.annotation.Value;
import jakarta.inject.Named;
import jakarta.inject.Singleton;

import static com.marksandspencer.dataextract.helper.ExtractTimeUtils.getExtractIntervalUnit;

@Factory
public class LocationExtractConfig {

    private static final String TEMP_JSON_FILE_NAME = "location.json";

    //This is a global name that needs to be unique across all services.
    public static final String EXTRACT_STATUS_RECORD_NAME = "location";

    @Singleton
    @Named("ExtractBlobContext")
    public BlobContext locationBlobContext(@Value("${storage.blob.resourceContext.locationExtract.blobName}") final String blobName,
                                           @Value("${storage.blob.resourceContext.locationExtract.storageAccessPolicyName}") final String storageAccessPolicyName,
                                           @Value("${storage.blob.resourceContext.locationExtract.containerName}") final String containerName,
                                           @Value("${storage.blob.resourceContext.locationExtract.extractInterval}") final int extractInterval,
                                           @Value("${storage.blob.resourceContext.locationExtract.extractIntervalUnit}") final String extractIntervalUnit) {
        return new BlobContext(blobName, storageAccessPolicyName, containerName, getAccessPolicyDuration(extractInterval), getExtractIntervalUnit(extractIntervalUnit));
    }

    private int getAccessPolicyDuration(int extractInterval) {
        //We keep the access policy valid longer than the extract interval to avoid access problems due to system clock differences
        return extractInterval + 1;
    }

    @Singleton
    @Named("ExtractBlobManager")
    public BlobManager locationBlobManager(CloudBlobService cloudBlobService, @Named("ExtractBlobContext") BlobContext locationBlobContext) {
        return new BlobManager(cloudBlobService, locationBlobContext);
    }

    @Singleton
    @Named("ExtractExtractUtility")
    public ExtractUtility locationExtractUtility(@Value("${java.io.tmpdir}") String tempDir) {
        return new ExtractUtility(tempDir, TEMP_JSON_FILE_NAME);
    }

    @Singleton
    @Named("ExtractExtractTimeUtils")
    public ExtractTimeUtils locationExtractTimeUtils(
            @Value("${storage.blob.resourceContext.locationExtract.extractInterval}") int extractInterval,
            @Value("${storage.blob.resourceContext.locationExtract.estimatedTimeToCreateInSec}") int estimatedTimeToCreateInSec,
            @Value("${storage.blob.resourceContext.locationGroupExtract.extractIntervalUnit}") final String extractIntervalUnit) {
        return new ExtractTimeUtils(extractInterval, estimatedTimeToCreateInSec, getExtractIntervalUnit(extractIntervalUnit));
    }

    @Singleton
    @Named("locationDataExtractStatusHelper")
    public DataExtractStatusHelper locationDataExtractStatusHelper(
            DataExtractStatusRepository dataExtractStatusRepository,
            @Named("ExtractExtractTimeUtils") ExtractTimeUtils locationExtractTimeUtils) {

        return new DataExtractStatusHelper(dataExtractStatusRepository, locationExtractTimeUtils, EXTRACT_STATUS_RECORD_NAME);
    }

    @Singleton
    @Named("ExtractDataExtractorAsync")
    public DataExtractorAsync<Location> locationDataExtractorAsync(
            LocationRepository repository,
            @Named("ExtractBlobManager") BlobManager locationBlobManager,
            @Named("ExtractExtractUtility") ExtractUtility locationExtractUtility,
            @Named("locationDataExtractStatusHelper") DataExtractStatusHelper locationDataExtractStatusHelper) {
        return new DataExtractorAsync<>(repository, locationBlobManager, locationExtractUtility, locationDataExtractStatusHelper);
    }

    @Singleton
    @Named("locationDataExtractService")
    public DataExtractService locationDataExtractService(
            @Named("locationDataExtractStatusHelper") DataExtractStatusHelper locationDataExtractStatusHelper,
            @Named("ExtractDataExtractorAsync") DataExtractorAsync locationDataExtractorAsync) {
        return new DataExtractServiceImpl(locationDataExtractStatusHelper, locationDataExtractorAsync);
    }

    @Singleton
    @Named("locationResponseBuilder")
    public ResponseBuilder locationResponseBuilder(@Named("ExtractExtractTimeUtils") ExtractTimeUtils locationExtractTimeUtils, @Named("ExtractBlobManager") BlobManager locationBlobManager) {
        return new ResponseBuilder(locationExtractTimeUtils, locationBlobManager);
    }
}