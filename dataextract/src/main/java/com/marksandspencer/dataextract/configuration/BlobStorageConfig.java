package com.marksandspencer.dataextract.configuration;

import com.marksandspencer.blob.account.StorageAccountManager;
import com.marksandspencer.blob.config.StorageAccountConfig;
import com.marksandspencer.blob.service.CloudBlobService;
import io.micronaut.context.annotation.Factory;
import io.micronaut.context.annotation.Value;
import jakarta.inject.Singleton;

@Factory
public class BlobStorageConfig {

    @Singleton
    public StorageAccountConfig storageAccountConfig(@Value("${storage.blob.account.defaultEndPointProtocol}") final String defaultEndPoint,
                                                     @Value("${storage.blob.account.accountName}") final String accountName,
                                                     @Value("${storage.blob.account.accountKey}") final String accountKey,
                                                     @Value("${storage.blob.account.endPointSuffix}") final String endPointSuffix) {
        return new StorageAccountConfig(defaultEndPoint, accountName, accountKey, endPointSuffix);
    }

    @Singleton
    public StorageAccountManager storageAccountManager(StorageAccountConfig storageAccountConfig) {
        return new StorageAccountManager(storageAccountConfig);
    }

    @Singleton
    public CloudBlobService cloudBlobService(StorageAccountManager storageAccountManager) {
        return new CloudBlobService(storageAccountManager);
    }

}
