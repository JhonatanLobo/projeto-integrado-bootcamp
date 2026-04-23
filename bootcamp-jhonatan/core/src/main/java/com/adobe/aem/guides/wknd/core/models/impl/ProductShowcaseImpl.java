package com.adobe.aem.guides.wknd.core.models.impl; // Ajuste no pacote

import com.adobe.aem.guides.wknd.core.models.ProductShowcase;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.PostConstruct;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Model(adaptables = {SlingHttpServletRequest.class, Resource.class}, 
       adapters = ProductShowcase.class, 
       defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class ProductShowcaseImpl implements ProductShowcase {

    private static final Logger LOG = LoggerFactory.getLogger(ProductShowcaseImpl.class);

    @ValueMapValue
    private String apiUrl;

    @ValueMapValue
    private String sectionTitle;

    @ValueMapValue
    private boolean showHighlightsOnly;

    // A lista deve ser do tipo ProductShowcase.Product
    private List<ProductShowcase.Product> products = new ArrayList<>();

    @PostConstruct
    protected void init() {
        if (apiUrl == null || apiUrl.isEmpty()) return;
        try {
            String jsonResponse = fetchFromApi(apiUrl);
            List<ProductData> data = new Gson().fromJson(jsonResponse, new TypeToken<List<ProductData>>(){}.getType());
            
            this.products = data.stream()
                .filter(p -> !showHighlightsOnly || p.bootcamp_highlight)
                .map(ProductImpl::new)
                .collect(Collectors.toList());
        } catch (Exception e) {
            LOG.error("Erro ao buscar produtos da API Commerce: {}", e.getMessage());
        }
    }

    private String fetchFromApi(String apiUrl) throws Exception {
        URL url = new URL(apiUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Accept", "application/json");
        conn.setConnectTimeout(5000); // Timeout exigido [cite: 239-240, 264]
        conn.setReadTimeout(5000);

        StringBuilder response = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
        }
        return response.toString();
    }

    @Override public String getSectionTitle() { return sectionTitle; }
    @Override public List<ProductShowcase.Product> getProducts() { return products; }
    @Override public boolean isEmpty() { return products.isEmpty(); }

    // Mapeamento do JSON (deve bater com as chaves da sua API Magento)
    private static class ProductData {
        String sku; String name; double price; String type; 
        String description; boolean bootcamp_highlight; 
        String tech_stack; String image_url;
    }

    // Implementação da interface interna
    private static class ProductImpl implements ProductShowcase.Product {
        private final ProductData data;
        public ProductImpl(ProductData data) { this.data = data; }

        @Override public String getSku() { return data.sku; }
        @Override public String getName() { return data.name; }
        @Override public double getPrice() { return data.price; }
        @Override public String getFormattedPrice() { 
            return NumberFormat.getCurrencyInstance(new Locale("pt", "BR")).format(data.price); 
        }
        @Override public String getType() { return data.type; }
        @Override public String getDescription() { return data.description; }
        @Override public boolean isHighlight() { return data.bootcamp_highlight; }
        @Override public String getTechStack() { return data.tech_stack; }
        @Override public String getImageUrl() { return data.image_url; }
    }
}