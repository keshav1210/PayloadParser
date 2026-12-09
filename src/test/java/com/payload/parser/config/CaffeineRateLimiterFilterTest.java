package com.payload.parser.config;

import com.github.benmanes.caffeine.cache.Caffeine;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockFilterChain;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

class CaffeineRateLimiterFilterTest {

    private CaffeineRateLimiterFilter newFilter() {
        CaffeineRateLimiterFilter filter = new CaffeineRateLimiterFilter();
        ReflectionTestUtils.setField(filter, "cache", Caffeine.newBuilder()
                .expireAfterWrite(1, TimeUnit.MINUTES)
                .maximumSize(100)
                .build());
        return filter;
    }

    @Test
    void crawlerAndVerificationFilesBypassCookiesAndRateLimits() throws Exception {
        CaffeineRateLimiterFilter filter = newFilter();
        for (String path : new String[]{"/ads.txt", "/robots.txt", "/sitemap.xml", "/ping"}) {
            for (int i = 0; i < 60; i++) {
                MockHttpServletRequest req = new MockHttpServletRequest("GET", path);
                MockHttpServletResponse res = new MockHttpServletResponse();
                filter.doFilter(req, res, new MockFilterChain());
                assertNull(res.getHeader("Set-Cookie"), path + " should not set cookies");
                assertNotEquals(HttpServletResponse.SC_FOUND, res.getStatus(), path + " should never redirect to /429");
            }
        }
    }

    @Test
    void normalRoutesAreRateLimitedAfterThreshold() throws Exception {
        CaffeineRateLimiterFilter filter = newFilter();
        for (int i = 0; i < 50; i++) {
            MockHttpServletRequest req = new MockHttpServletRequest("GET", "/data/parse");
            req.setCookies(new jakarta.servlet.http.Cookie("CLIENT_ID", "test-client"));
            MockHttpServletResponse res = new MockHttpServletResponse();
            filter.doFilter(req, res, new MockFilterChain());
            assertEquals(HttpServletResponse.SC_OK, res.getStatus());
        }
        MockHttpServletRequest blockedReq = new MockHttpServletRequest("GET", "/data/parse");
        blockedReq.setCookies(new jakarta.servlet.http.Cookie("CLIENT_ID", "test-client"));
        MockHttpServletResponse blockedRes = new MockHttpServletResponse();
        filter.doFilter(blockedReq, blockedRes, new MockFilterChain());
        assertEquals(HttpServletResponse.SC_FOUND, blockedRes.getStatus());
        assertEquals("/429", blockedRes.getRedirectedUrl());
    }
}
