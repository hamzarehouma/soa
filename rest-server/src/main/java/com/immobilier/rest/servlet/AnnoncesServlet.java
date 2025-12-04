package com.immobilier.rest.servlet;
import com.immobilier.rest.model.Annonce;
import com.immobilier.rest.jms.JmsPublisher;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@WebServlet(name="AnnoncesServlet", urlPatterns={"/annonces/*"})
public class AnnoncesServlet extends HttpServlet {
    private Map<Long, Annonce> annonces = Collections.synchronizedMap(new LinkedHashMap<>());
    private AtomicLong seq = new AtomicLong(1);
    private ObjectMapper mapper = new ObjectMapper();
    private JmsPublisher publisher = new JmsPublisher();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Annonce> list;
        synchronized (annonces) { list = new ArrayList<>(annonces.values()); }
        resp.setContentType("application/json");
        mapper.writeValue(resp.getOutputStream(), list);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Annonce a = mapper.readValue(req.getInputStream(), Annonce.class);
        long id = seq.getAndIncrement();
        a.id = id;
        annonces.put(id, a);
        resp.setStatus(HttpServletResponse.SC_CREATED);
        resp.setContentType("application/json");
        mapper.writeValue(resp.getOutputStream(), a);

        // Publier notification JMS
        publisher.publish("Nouvelle annonce id=" + id + " pour bienId=" + a.bienId);
    }
}
