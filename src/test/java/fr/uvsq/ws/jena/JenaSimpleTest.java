package fr.uvsq.ws.jena;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Resource;
import org.apache.jena.vocabulary.VCARD;
import org.apache.jena.rdf.model.Property;

public class JenaSimpleTest {
    static final String uri = "https://fr.wikipedia.org/wiki/Ada_Lovelace";
    static final String fullName = "Ada Lovelace";
    static final String givenName = "Ada";
    static final String familyName = "Lovelace";

    Model rdfGraph;

    @BeforeEach
    public void setUp() {
        rdfGraph = ModelFactory.createDefaultModel();
        Resource sLopes = rdfGraph.createResource(uri)
                .addProperty(VCARD.FN, fullName)
                .addProperty(VCARD.N,
                        rdfGraph.createResource()
                                .addProperty(VCARD.Given, givenName)
                                .addProperty(VCARD.Family, familyName));
    }

    @Test
    public void simpleModelBuilding() {
        Resource sLopes = rdfGraph.getResource(uri);;
        assertEquals(fullName, sLopes.getProperty(VCARD.FN).getString(), "Full name");

        Resource name = sLopes.getProperty(VCARD.N).getResource();
        assertAll("Given name and family name",
            () -> assertEquals(givenName, name.getProperty(VCARD.Given).getString(), "Given name"),
            () -> assertEquals(familyName, name.getProperty(VCARD.Family).getString(), "Family name")
        );
    }

    @Test
    public void anotherSimpleTest() {

        String ns = "http://data.bnf.fr/";
        String dcterms = "http://purl.org/dc/terms/";

        Model model = ModelFactory.createDefaultModel();

        Resource work = model.createResource(ns + "work/les_miserables");
        Resource author = model.createResource(ns + "author/victor_hugo");

        Property title = model.createProperty(dcterms, "title");
        Property creator = model.createProperty(dcterms, "creator");

        work.addProperty(title, "Les Misérables");
        work.addProperty(creator, author);

        assertFalse(model.isEmpty());
        assertTrue(model.contains(work, title));
        assertTrue(model.contains(work, creator, author));
    }

}
