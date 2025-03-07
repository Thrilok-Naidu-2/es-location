package com.marksandspencer.dataextract.configuration;

import com.marksandspencer.blob.model.BlobContext;
import com.marksandspencer.blob.service.BlobManager;
import com.marksandspencer.blob.service.CloudBlobService;
import com.marksandspencer.dataextract.controller.ResponseBuilder;
import com.marksandspencer.dataextract.domain.location.times.LocationTimes;
import com.marksandspencer.dataextract.helper.ExtractTimeUtils;
import com.marksandspencer.dataextract.helper.ExtractUtility;
import com.marksandspencer.dataextract.repository.DataExtractStatusRepository;
import com.marksandspencer.dataextract.repository.LocationTimesRepository;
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
public class LocationTimesExtractConfig {

    private static final String TEMP_JSON_FILE_NAME = "locationTimes.json";

    //This is a global name that needs to be unique across all services.
    public static final String EXTRACT_STATUS_RECORD_NAME = "locationTimes";

    @Singleton
    @Named("TimesExtractBlobContext")
    public BlobContext locationTimesBlobContext(@Value("${storage.blob.resourceContext.locationTimesExtract.blobName}") final String blobName,
                                                @Value("${storage.blob.resourceContext.locationTimesExtract.storageAccessPolicyName}") final String storageAccessPolicyName,
                                                @Value("${storage.blob.resourceContext.locationTimesExtract.containerName}") final String containerName,
                                                @Value("${storage.blob.resourceContext.locationTimesExtract.extractInterval}") final int extractInterval,
                                                @Value("${storage.blob.resourceContext.locationTimesExtract.extractIntervalUnit}") final String extractIntervalUnit) {
        return new BlobContext(blobName, storageAccessPolicyName, containerName, getAccessPolicyDuration(extractInterval), getExtractIntervalUnit(extractIntervalUnit));
    }

    private int getAccessPolicyDuration(int extractInterval) {
        //We keep the access policy valid longer than the extract interval to avoid access problems due to system clock differences
        return extractInterval + 1;
    }

    @Singleton
    @Named("TimesExtractBlobManager")
    public BlobManager locationTimesBlobManager(CloudBlobService cloudBlobService, @Named("TimesExtractBlobContext") BlobContext locationTimesBlobContext) {
        return new BlobManager(cloudBlobService, locationTimesBlobContext);
    }

    @Singleton
    @Named("TimesExtractExtractUtility")
    public ExtractUtility locationTimesExtractUtility(@Value("${java.io.tmpdir}") String tempDir) {
        return new ExtractUtility(tempDir, TEMP_JSON_FILE_NAME);
    }

    @Singleton
    @Named("TimesExtractExtractTimeUtils")
    public ExtractTimeUtils locationTimesExtractTimeUtils(
            @Value("${storage.blob.resourceContext.locationTimesExtract.extractInterval}") int extractInterval,
            @Value("${storage.blob.resourceContext.locationTimesExtract.estimatedTimeToCreateInSec}") int estimatedTimeToCreateInSec,
            @Value("${storage.blob.resourceContext.locationGroupExtract.extractIntervalUnit}") final String extractIntervalUnit) {
        return new ExtractTimeUtils(extractInterval, estimatedTimeToCreateInSec, getExtractIntervalUnit(extractIntervalUnit));
    }

    @Singleton
    @Named("TimesDataExtractStatusHelper")
    public DataExtractStatusHelper locationTimesDataExtractStatusHelper(
            DataExtractStatusRepository dataExtractStatusRepository,
            @Named("TimesExtractExtractTimeUtils") ExtractTimeUtils locationTimesExtractTimeUtils) {

        return new DataExtractStatusHelper(dataExtractStatusRepository, locationTimesExtractTimeUtils, EXTRACT_STATUS_RECORD_NAME);
    }

    @Singleton
    @Named("TimesDataExtractorAsync")
    public DataExtractorAsync<LocationTimes> locationTimesDataExtractorAsync(
            LocationTimesRepository repository,
            @Named("TimesExtractBlobManager") BlobManager locationTimesBlobManager,
            @Named("TimesExtractExtractUtility") ExtractUtility locationTimesExtractUtility,
            @Named("TimesDataExtractStatusHelper") DataExtractStatusHelper locationTimesDataExtractStatusHelper) {
        return new DataExtractorAsync<>(repository, locationTimesBlobManager, locationTimesExtractUtility, locationTimesDataExtractStatusHelper);
    }

    @Singleton
    @Named("locationTimesDataExtractService")
    public DataExtractService locationTimesDataExtractService(
            @Named("TimesDataExtractStatusHelper") DataExtractStatusHelper locationTimesDataExtractStatusHelper,
            @Named("TimesDataExtractorAsync") DataExtractorAsync locationTimesDataExtractorAsync) {
        return new DataExtractServiceImpl(locationTimesDataExtractStatusHelper, locationTimesDataExtractorAsync);
    }

    @Singleton
    @Named("locationTimesResponseBuilder")
    public ResponseBuilder locationTimesResponseBuilder(@Named("TimesExtractExtractTimeUtils") ExtractTimeUtils locationTimesExtractTimeUtils, @Named("TimesExtractBlobManager") BlobManager locationTimesBlobManager) {
        return new ResponseBuilder(locationTimesExtractTimeUtils, locationTimesBlobManager);
    }

}
