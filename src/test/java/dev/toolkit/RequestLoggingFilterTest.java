package dev.toolkit;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import static org.junit.jupiter.api.Assertions.*;

class RequestLoggingFilterTest {

    @Test
    void shouldPreserveResponseStatus() throws Exception {

        RequestLoggingFilter filter =
            new RequestLoggingFilter();

        MockHttpServletRequest request =
            new MockHttpServletRequest("GET", "/test");

        MockHttpServletResponse response =
            new MockHttpServletResponse();

        filter.doFilter(request, response,
            (req, res) -> response.setStatus(204));

        assertEquals(204, response.getStatus());
    }
}