package recruitment.dev.employeeservice.dto;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class CompanyDtoTest {

    private final ObjectMapper objectMapper = new ObjectMapper()
            .enable(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES);

    @Test
    void acceptsNullServerManagedFieldsInCreatePayload() throws Exception {
        CompanyDto company = objectMapper.readValue("""
                {
                  "id": null,
                  "name": "Acme",
                  "active": true,
                  "createdAt": null,
                  "updatedAt": null,
                  "hrCount": null
                }
                """, CompanyDto.class);

        assertEquals("Acme", company.getName());
        assertNull(company.getId());
        assertNull(company.getCreatedAt());
        assertNull(company.getUpdatedAt());
        assertNull(company.getHrCount());
    }
}
