package com.marksandspencer.es.webservice.domain;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.marksandspencer.es.webservice.domain.wrappers.StockMaintainIndicator;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.bson.BsonType;
import org.bson.codecs.pojo.annotations.BsonRepresentation;

import java.time.LocalDate;
import java.util.List;


/**
 * This is the main Location object.
 * It interacts with the MongoDB in the collection named in the @Document attribute.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "locationId",
        "sapSiteCode",
        "locationDescription",
        "locationName",
        "legacyShortDesc",
        "telephone",
        "email",
        "address",
        "locationProfile",
        "locationCategory",
        "currencyCode",
        "language",
        "longitude",
        "latitude",
        "locationManagerId",
        "locationOpeningDate",
        "locationOpenForDeliveriesDate",
        "locationClosingDate",
        "timeZoneOffset",
        "salesOrganisation",
        "distributionChannel",
        "priceList",
        "hfssFlag",
        "hfssDate",
        "operatorId",
        "locationStatus",
        "facilities",
        "cHType",
        "foodType",
        "locationType",
        "stockMaintainInd"
        })
@Introspected
@Serdeable
@Data
@MappedEntity(value = "#{ T(com.marksandspencer.es.webservice.configuration.ApplicationConfig).getCollectionName()}")
public class Location {

    @JsonProperty
    @Id
    @BsonRepresentation(BsonType.STRING)
    @Schema(description = "A physical location that has the ability to hold stock. 13 digits to cover to Global Location Numbers. Mapping concatenation of I005/Site/IntlLocNo1, IntlLocNo2, IntLocNoInd")
    private String locationId;

    @JsonProperty
    @Schema(description = "Legacy site ID from SAP for applications not able to build GLN. Mapping of I005/Site/Site")
    private String sapSiteCode;

    @JsonProperty
    @Schema(description = "When the location is operational. Mapping of I005/Site/OpeningDate")
    //@JsonSerialize(using = CustomLocalDateIsoSerializer.class)
    private LocalDate locationOpeningDate;

    @JsonProperty
    @Schema(description = "Closing Date. Mapping of I005/Site/ClosingDate")
    private LocalDate locationClosingDate;

    @JsonProperty
    private String timeZoneOffset;

    @JsonProperty
    @Schema(description = "ISO currency definition 3 digits. Mapping I005/Site/POS/POSCurrency")
    private String currencyCode;

    @JsonProperty
    @Schema(description = "Language ISO used for Communication or Description. Mapping I0005 Site.Contacts.LangKey and using mapping table M030")
    private String language;

    @JsonProperty
    private LocalDate locationOpenForDeliveriesDate;

    @JsonProperty
    private String locationManagerId;

    @JsonProperty
    @Schema(description = "The status of the site (BlockingReason in SAP)")
    private LocationStatus locationStatus;

    @JsonProperty
    @Schema(description = "Recognised name of Location. Mapping I005/Site/Contacts/SupplierName")
    private String locationName;

    @JsonProperty
    @Schema(description = "Latitude location of the defined building. Latitude field is DD.MM.SS.X Where DD is Degrees and can have values 00 to 90. Where MM is minutes and can have values 00 to 59. Where SS is seconds and can have values 00 to 59."
            + " Where X is direction and can have values N or S to represent north and south. Mapping I005/Site/SiteLatitude")
    private String latitude;

    @JsonProperty
    @Schema(description = "Longitude location reference of a site or position. Longitude field is DDD.MM.SS.X, Where DDD is Degrees and can have values 00 to 180. Where MM is minutes and can have values 00 to 59. Where SS is seconds and can have values 00 to 59."
            + "Where X is direction and can have values E, W to represent east, and west. Mapping I005/Site/SiteLongitude")
    private String longitude;

    @JsonProperty
    @Schema(description = "Optional description. Mapping I005/Site/Contacts/SupplierAliasName")
    private String locationDescription;

    @JsonProperty
    private Telephone telephone;

    @JsonProperty
    private Email email;

    @JsonProperty
    private Address address;

    @JsonProperty
    @Schema(description = "Defines whether the location is Franchise or MnS. Mapping of I005/Site/SiteProfile and mapping to enum types")
    private LocationEnums.LocationProfile locationProfile;

    @JsonProperty
    @Schema(description = "DistributionCentre or Store. Mapping of I005/Site/SiteCategory and mapping to enum types. A=Store, B=DistributionCentre")
    private LocationEnums.LocationCategory locationCategory;

    @JsonProperty
    @Schema(description = "Three char legacy depot location code - ONLY to be used by legacy. Mapping I005/Site/Customer/LastName where I005/Site/Customer/DeptNo = ZSIT and I005/Site/Customer/Role = Z2 and I005/Site/sitecategory = A.")
    private String legacyShortDesc;

    @JsonProperty
    @Schema(description = "Defines facilities on the location such has car park, toilets, bakery etc")
    private Facilities facilities;

    @JsonProperty
    @Schema(description = "Defines the company code that the site is assigned to for accounting. Map from I0005/Site/SalesOrg")
    private String salesOrganisation;

    @JsonProperty
    @Schema(description = "Defines the channel within the company. We use 01 for mainchain, 02 for wholesale, 03 for ecom/direct, 04 internal distr, 05 outlet.  Map from I0005/Site/DistrChannel")
    private String distributionChannel;

    @JsonProperty
    @Schema(description = "Defines the price list the location is associated with. Map from first I0005/Site/ArticleGroup/ItemPriceListType in xml")
    private String priceList;

    @JsonProperty
    @Schema(description = "Defines HFSS Flag for the site. Mark it as Y if the flag contains Value X. Map from I0005/Site/HFSSFlag in xml")
    private String hfssFlag;

    @JsonProperty
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Schema(description = "Defines the date from which HFSS flag is being set for the site. Map from I0005/Site/HFSSDate in xml")
    private LocalDate hfssDate;

    @JsonProperty
    @Schema(description = "This is the operator of the site. Not well maintained in SAP ECC, and therefore optional. In the Customer segment Customer/Partner/PartnerFuncCode = 'ZO', take the value Customer/Partner/PartnerNo which is a single Character."
            + "Use the single Char and M029, to find the operatorID e.g. G = N0100007 ")
    private String operatorId;

    @JsonProperty
    @Schema(description = "defines the type of location for CH. Heavily A&R bias at the moment. i0005/site/SiteTypePriority/LocationTypeId."
            + "0001=3rdPartyDC, 0002=FsvSupplier, 0003=ConStore, 0004=DirectSupplier, 0005=ECommStore, 0006=EComDC, 0007=HoldingCentre, 0008=InternationalCMStore"
            + "0009=InternationalDC, 0010=InternationalWholesaleStore, 0011=NationalDC, 0012=OutletDC, 0013=OutletStore, 0014=RegionalDC, 0015=MainchainStore, 0016=InternationalWholesaleAccount, 0017=InternationalCrossDock, 0018=Port, 0019=FoodsSite, 0020=InternationalHub ")
    private LocationEnums.CHType cHType;

    @JsonProperty
    @Schema(description = "From I0005/site/StoreTypeCode - where R=tradingStore, C=nonTradingStore, B=chilledAndAmbientDC, S=frozenDC, T=longLifeDC, I=exportDC - else drop the field")
    private LocationEnums.FoodType foodType;

    @JsonProperty
    @Schema(description = "Defines the type/name of location. From I0005/site/LocationType - where 01=Ambient Only DC, 02=BP Store, 03=Cafe, 04=Catering Facility, 05=Chilled & Ambient, 06=Computer Centre, 07=Consolidation DC, 08=Consolidation Store, 09=E-Comm, 10=Food Part in Outlet,"
            + "11=Food Sample, 12=Frn Partner Country, 13=Frn Prtn Full Line, 14=Frn Prtn Simply Food, 15=Frozen DC, 16=Full Line, 17=Head Office, 18=Home Store, 19=Hong Kong Store, 20=Intern'l DC (Export), 21=Ireland - Full Line, 22=Ireland - Simply Fd, 23=MOTO (Simply Food), 24=NDC,"
            + "25=Outlet Part - GM, 26=Outlet Store, 27=Satellite, 28=Simply Food, 29=SSP Air (Simply), 30=SSP Rail (Simply), 31=Warehouse, 32=IT Operations, 33=Store Test Rig, 34=Mail Order, 35=Regional Centre, 36=GM Sample, 37=Temp No. Stores Fin, 38=Event, 39=Closed, 40=SSP Hospitals,"
            + "41=China Store, 42=India Store, 43=Intl Franch Warehous, 44=Overseas DC, 45=Reprocessor, 46=Deli, 47=In-store Cafe, 48=Restaurant, 49=Kitchen, 50=Hot Food on the Move, 51=Hot Food on Move POD, 52=France - Full Line, 53=Per Una DC, 54=Outlets Only DC, 55=International Store,"
            + "56=NL - Full Line, 57=WH Smith, 58=Compass UK, 59=Relay France, 60=NS Stations, 61=Gift Card Partner, 62=BP Netherlands, 63=FSV Locations, 65=S.F.H Invest, 67=M&S Belgium, 68=Tourvest Inflight, 69=WH Smith High Street, 70=WHS Travel Stores, 71=Ocado Limited, 99=POS Retail Ref")
    private LocationEnums.LocationType locationType;

    @JsonProperty
    @Schema(description = "TACTICAL for foods - strategic should just be whether a store is stock maintained or not, and product hierarchy values should be in the product hierarchy")
    private List<StockMaintainIndicator> stockMaintainInd;
    

    @Introspected
    @Serdeable.Serializable
    @Serdeable.Deserializable
    @Getter
    @Setter
    @ToString
    public static class Email {

        @JsonProperty
        private String emailAddress;

        @JsonProperty
        private String emailType;
        
    }
}
