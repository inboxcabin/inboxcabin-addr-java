package io.github.inboxcabin.addr;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Helpers for normalizing and grouping email addresses.
 * Published by Inbox Cabin, https://inboxcabin.com/
 */
public final class Addresses {
    private Addresses() {}

    /**
     * Normalize an email address by trimming whitespace and lowercasing the domain.
     * The local part is left unchanged aside from the trim of the full address.
     * @param address the email address to normalize
     * @return the trimmed address with a lowercase domain
     * @throws IllegalArgumentException if the address is null or does not contain {@code @}
     */
    public static String normalize(String address) {
        if (address == null) {
            throw new IllegalArgumentException("address must contain @");
        }
        String trimmed = address.trim();
        int at = trimmed.lastIndexOf('@');
        if (at < 0) {
            throw new IllegalArgumentException("address must contain @");
        }
        String local = trimmed.substring(0, at);
        String domain = trimmed.substring(at + 1).toLowerCase(Locale.ROOT);
        return local + "@" + domain;
    }

    /**
     * Group email addresses by domain after {@link #normalize(String)}.
     * @param addresses email addresses to group
     * @return a map from lowercase domain to the list of normalized addresses in that domain
     * @throws IllegalArgumentException if any address is null or does not contain {@code @}
     */
    public static Map<String, List<String>> groupByDomain(List<String> addresses) {
        Map<String, List<String>> groups = new LinkedHashMap<String, List<String>>();
        if (addresses == null) {
            throw new IllegalArgumentException("addresses must not be null");
        }
        for (String address : addresses) {
            String normalized = normalize(address);
            int at = normalized.lastIndexOf('@');
            String domain = normalized.substring(at + 1);
            List<String> bucket = groups.get(domain);
            if (bucket == null) {
                bucket = new ArrayList<String>();
                groups.put(domain, bucket);
            }
            bucket.add(normalized);
        }
        return groups;
    }
}
