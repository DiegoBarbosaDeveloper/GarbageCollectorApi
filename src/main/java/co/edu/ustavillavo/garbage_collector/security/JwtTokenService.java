package co.edu.ustavillavo.garbage_collector.security;

import co.edu.ustavillavo.garbage_collector.entity.User;
import co.edu.ustavillavo.garbage_collector.config.AppJwtProperties;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

@Service
public class JwtTokenService {

    private static final Base64.Encoder URL_ENCODER = Base64.getUrlEncoder().withoutPadding();
    private static final Base64.Decoder URL_DECODER = Base64.getUrlDecoder();
    private static final String HEADER_JSON = "{\"alg\":\"none\",\"typ\":\"JWT\"}";
    private static final Pattern SUB_PATTERN = Pattern.compile("\\\"sub\\\"\\s*:\\s*\\\"([^\\\"]*)\\\"");
    private static final Pattern EXP_PATTERN = Pattern.compile("\\\"exp\\\"\\s*:\\s*(\\d+)");
    private static final Pattern ROLES_PATTERN = Pattern.compile("\\\"roles\\\"\\s*:\\s*\\[(.*?)]");

    private final AppJwtProperties appJwtProperties;

    public JwtTokenService(AppJwtProperties appJwtProperties) {
        this.appJwtProperties = appJwtProperties;
    }

    public String generateToken(User user) {
        try {
            Instant now = Instant.now();
            String payload = "{\"sub\":\"" + escape(user.getUsername()) + "\","
                    + "\"roles\":[\"" + user.getRole().name() + "\"],"
                    + "\"iat\":" + now.getEpochSecond() + ","
                    + "\"exp\":" + now.plusMillis(appJwtProperties.getJwtExpirationMs()).getEpochSecond() + "}";

            String encodedHeader = encodeJson(HEADER_JSON);
            String encodedPayload = encodeJson(payload);
            return encodedHeader + "." + encodedPayload + ".";
        } catch (Exception ex) {
            throw new IllegalArgumentException("No fue posible generar el JWT", ex);
        }
    }

    public boolean isTokenValid(String token) {
        try {
            String payload = decodePayload(token);
            Long exp = parseExp(payload);
            String sub = parseSubject(payload);
            return exp != null && exp > Instant.now().getEpochSecond() && !sub.isBlank();
        } catch (Exception ex) {
            return false;
        }
    }

    public String extractUsername(String token) {
        return parseSubject(decodePayload(token));
    }

    public Collection<? extends GrantedAuthority> extractAuthorities(String token) {
        return parseRoles(decodePayload(token)).stream()
                .filter(role -> !role.isBlank())
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                .collect(Collectors.toList());
    }

    private String decodePayload(String token) {
        try {
            String[] parts = token.split("\\.", -1);
            if (parts.length < 2) {
                throw new IllegalArgumentException("JWT invalido");
            }
            return new String(URL_DECODER.decode(parts[1]), StandardCharsets.UTF_8);
        } catch (Exception ex) {
            throw new IllegalArgumentException("JWT invalido", ex);
        }
    }

    private String encodeJson(String json) {
        return URL_ENCODER.encodeToString(json.getBytes(StandardCharsets.UTF_8));
    }

    private String parseSubject(String payloadJson) {
        Matcher matcher = SUB_PATTERN.matcher(payloadJson);
        return matcher.find() ? matcher.group(1) : "";
    }

    private Long parseExp(String payloadJson) {
        Matcher matcher = EXP_PATTERN.matcher(payloadJson);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        return null;
    }

    private List<String> parseRoles(String payloadJson) {
        Matcher matcher = ROLES_PATTERN.matcher(payloadJson);
        if (!matcher.find()) {
            return List.of();
        }

        String raw = matcher.group(1).trim();
        if (raw.isBlank()) {
            return List.of();
        }

        return List.of(raw.split(",")).stream()
                .map(value -> value.trim().replace("\"", ""))
                .filter(value -> !value.isBlank())
                .toList();
    }

    private String escape(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
