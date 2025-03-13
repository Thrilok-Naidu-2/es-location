package com.marksandspencer.dataextract.utils.datetime;


import java.time.Instant;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeParseException;

public class InstantUtils {

    /**
     * Parses the input assuming that having one of the commonly used ISO date&time formats and returns an Instant object. If the input is not in one of the expected ISO formats throws a runtime exception.
     * If the input has no time zone information it is interpreted as UTC date&time.
     * The following formats are supported: YYYY-MM-DDThh:mm(:ss)(.sss)(Z|+-hh:mm)
     *
     * @param isoDateTime The ISO date time string
     * @return The Instant object or throws a runtime exception if the input was not in the expected format
     */
    public static Instant fromIsoDateTime(String isoDateTime) {
        //Not an ideal implementation: relying on exceptions is an anti-pattern. Should be improved when possible. (Ideally replacing by a 3rd party library call if there is any suitable.)

        //This part handles date&time in strict Instant format e.g 2017-08-09T10:11:12Z
        try {
            return Instant.parse(isoDateTime);

        } catch (DateTimeParseException exception) {
            //NOP: It is still possible that the input date&time in an ISO format just cannot handled by Instant. E.g. has offset or has no time zone
        }

        //This part handles date&time with offset e.g. 2017-08-09T10:11:12+00:00 or 2017-08-09T10:11:12+01:00
        try {
            ZonedDateTime zonedDateTime = ZonedDateTime.parse(isoDateTime);
            return Instant.from(zonedDateTime);

        } catch (DateTimeParseException exception) {
            //NOP: It is still possible that the input date&time in an ISO format just cannot handled by ZonedDateTime either. E.g. has no time zone
        }

        //In that case we will try to parse it as LocalDateTime and interpret it as UTC time. If that also fails
        //we just let the exception to be propagated because it is really and unexpected format.
        LocalDateTime localDateTime = LocalDateTime.parse(isoDateTime);
        return instantFrom(localDateTime);
    }

    /**
     * Creates an Instant object from a LocalDateTime object. The time is assumed to be in UTC.
     *
     * @param localDateTime The input date&time without time zone
     * @return Instant in UTC time zone
     */
    public static Instant instantFrom(LocalDateTime localDateTime) {
        ZonedDateTime zonedDateTime = ZonedDateTime.of(localDateTime, ZoneOffset.UTC);
        Instant instant = Instant.from(zonedDateTime);
        return instant;
    }

    public static Instant instantOf(final int year, final Month month, final int day, final int hour, final int minutes, final int seconds) {
        return instantOf(year, month, day, hour, minutes, seconds, 0);
    }

    public static Instant instantOf(final int year, final Month month, final int day, final int hour, final int minutes, final int seconds, final int milliseconds) {
        LocalDateTime localDateTime = LocalDateTime.of(year, month, day, hour, minutes, seconds, milliseconds * 1000000);
        ZonedDateTime zonedDateTime = ZonedDateTime.of(localDateTime, ZoneOffset.UTC);
        Instant instant = Instant.from(zonedDateTime);
        return instant;
    }

}
