package com.claro.portalrecargas.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

/**
 * Filtro para propagar contexto de transacción en logs usando MDC (Mapped
 * Diagnostic Context).
 * Captura headers del Gateway y los hace disponibles para logging estructurado.
 */
@Component
public class MdcFilter extends OncePerRequestFilter {

    private static final String TRANSACTION_ID_HEADER = "X-Transaction-Id";
    private static final String USER_ID_HEADER = "X-User-Id";
    private static final String CHANNEL_HEADER = "X-Channel";

    @Override
    protected void doFilterInternal(HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String transactionId = request.getHeader(TRANSACTION_ID_HEADER);
        if (transactionId == null || transactionId.isBlank()) {
            transactionId = UUID.randomUUID().toString();
        }

        MDC.put("transactionId", transactionId);
        MDC.put("userId", request.getHeader(USER_ID_HEADER));
        MDC.put("channel", request.getHeader(CHANNEL_HEADER));

        // Propagar transactionId de vuelta al cliente
        response.setHeader(TRANSACTION_ID_HEADER, transactionId);

        try {
            filterChain.doFilter(request, response);
        } finally {
            MDC.clear();
        }
    }
}
