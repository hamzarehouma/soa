package com.immobilier.rest.servlet;
import com.immobilier.rest.model.Utilisateur;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

@WebServlet(name="UtilisateursServlet", urlPatterns={"/utilisateurs/*"})
public class UtilisateursServlet extends HttpServlet {
    private List<Utilisateur> utilisateurs = Collections.synchronizedList(new ArrayList<>());
    private ObjectMapper mapper = new ObjectMapper();

    @Override
    public void init() {
        utilisateurs.add(new Utilisateur(1, "Alice", "agent"));
        utilisateurs.add(new Utilisateur(2, "Bob", "acheteur"));
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        mapper.writeValue(resp.getOutputStream(), utilisateurs);
    }
}
