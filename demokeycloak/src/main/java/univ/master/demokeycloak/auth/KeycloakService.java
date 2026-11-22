
package univ.master.demokeycloak.auth;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

@Service
public class KeycloakService {

    private static final String KEYCLOAK = "http://localhost:8081";

    private final RestClient rt = RestClient.create();

    // ================= INSCRIPTION =================
    public void register(RegisterRequest req) {

        // 1. Login admin
        String token = getAdminToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        // 2. Créer l'utilisateur
        Map<String, Object> cred = new HashMap<>();
        cred.put("type", "password");
        cred.put("value", req.password());
        cred.put("temporary", false);

        Map<String, Object> user = new HashMap<>();
        user.put("username", req.username());
        user.put("email", req.username() + "@demo.local");
        user.put("firstName", req.username());
        user.put("lastName", req.username());
        user.put("enabled", true);
        user.put("emailVerified", true);
        user.put("credentials", List.of(cred));

        var response = rt.post()
                .uri(KEYCLOAK + "/admin/realms/demo/users")
                .headers(h -> h.addAll(headers))
                .body(user)
                .retrieve()
                .toBodilessEntity();

        // Récupérer l'identifiant du nouvel utilisateur
        String location = response.getHeaders().getLocation().getPath();
        String userId = location.substring(location.lastIndexOf("/") + 1);

        // 3. Lire le rôle demandé (user ou admin)
        Map<?, ?> role = rt.get()
                .uri(KEYCLOAK + "/admin/realms/demo/roles/" + req.role())
                .headers(h -> h.addAll(headers))
                .retrieve()
                .body(Map.class);

        // 4. Attribuer ce rôle à l'utilisateur
        rt.post()
                .uri(KEYCLOAK + "/admin/realms/demo/users/" + userId
                        + "/role-mappings/realm")
                .headers(h -> h.addAll(headers))
                .body(List.of(role))
                .retrieve()
                .toBodilessEntity();
    }

    // ================= CONNEXION =================
    public Map<?, ?> login(LoginRequest req) {

        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("grant_type", "password");
        form.add("client_id", "demo-app");
        form.add("username", req.username());
        form.add("password", req.password());

        return postForm("/realms/demo/protocol/openid-connect/token", form);
    }

    // ================= OUTILS =================
    private String getAdminToken() {

        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("grant_type", "password");
        form.add("client_id", "admin-cli");
        form.add("username", "admin");
        form.add("password", "admin123");

        return postForm("/realms/master/protocol/openid-connect/token", form)
                .get("access_token").toString();
    }

    private Map<?, ?> postForm(String path, MultiValueMap<String, String> form) {

        return rt.post()
                .uri(KEYCLOAK + path)
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(form)
                .retrieve()
                .body(Map.class);
    }
}
