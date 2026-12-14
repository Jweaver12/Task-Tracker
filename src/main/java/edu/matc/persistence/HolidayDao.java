package edu.matc.persistence;

import com.fasterxml.jackson.databind.ObjectMapper;
import edu.matc.entity.Holiday;
import edu.matc.util.PropertiesLoader;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

/**
 * Calls the Nager.Date public holiday REST service.
 *
 * @author JaQuan Weaver
 */
public class HolidayDao implements PropertiesLoader {

    private final String apiUrl;
    private final String countryCode;
    private final HttpClient client;
    private final ObjectMapper mapper;

    /**
     * Creates the holiday DAO and loads API configuration.
     */
    public HolidayDao() {
        try {
            Properties properties =
                    loadProperties("/holiday.properties");

            apiUrl =
                    properties.getProperty("holiday.api.url");

            countryCode =
                    properties.getProperty("holiday.api.country");

            if (apiUrl == null
                    || apiUrl.isBlank()
                    || countryCode == null
                    || countryCode.isBlank()) {

                throw new IllegalStateException(
                        "Holiday API configuration is incomplete.");
            }

        } catch (Exception exception) {
            throw new IllegalStateException(
                    "Unable to load holiday API configuration.",
                    exception);
        }

        client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        mapper = new ObjectMapper();
    }

    /**
     * Gets public holidays for a year.
     *
     * @param year year to retrieve
     * @return list of holidays
     * @throws IOException if the API cannot be read
     * @throws InterruptedException if the request is interrupted
     */
    public List<Holiday> getHolidays(int year)
            throws IOException, InterruptedException {

        String url =
                apiUrl + "/" + year + "/" + countryCode;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(10))
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() < 200
                || response.statusCode() >= 300) {

            throw new IOException(
                    "Holiday API returned HTTP "
                            + response.statusCode());
        }

        if (response.body() == null
                || response.body().isBlank()) {

            return Collections.emptyList();
        }

        Holiday[] holidays = mapper.readValue(
                response.body(),
                Holiday[].class);

        return Arrays.asList(holidays);
    }

    /**
     * Returns holiday names keyed by holiday date.
     *
     * @param year year to retrieve
     * @return map containing holiday dates and names
     * @throws IOException if the API cannot be read
     * @throws InterruptedException if the request is interrupted
     */
    public Map<LocalDate, String> getHolidayNamesByDate(int year)
            throws IOException, InterruptedException {

        Map<LocalDate, String> holidaysByDate =
                new HashMap<>();

        for (Holiday holiday : getHolidays(year)) {
            if (holiday.getDate() != null
                    && holiday.getName() != null) {

                LocalDate date =
                        LocalDate.parse(holiday.getDate());

                holidaysByDate.put(
                        date,
                        holiday.getName());
            }
        }

        return holidaysByDate;
    }
}