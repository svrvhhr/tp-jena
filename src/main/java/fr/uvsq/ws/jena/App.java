package fr.uvsq.ws.jena;

import org.apache.jena.query.Query;
import org.apache.jena.query.QueryExecution;
import org.apache.jena.query.QueryExecutionFactory;
import org.apache.jena.query.QueryFactory;
import org.apache.jena.query.ResultSet;
import org.apache.jena.query.ResultSetFormatter;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Statement;
import org.apache.jena.rdf.model.StmtIterator;
import org.apache.jena.riot.RDFDataMgr;

public enum App {
    INSTANCE;

    public void run(String[] args) {
        System.out.println("Hello World!");
        Model model = loadDataset("src/main/resources/data.ttl");
        displayDataset(model);
        queryDataset(model);

    }

    public static void main(String[] args) {
        INSTANCE.run(args);
    }

    public Model loadDataset(String path) {
        Model model = ModelFactory.createDefaultModel();
        RDFDataMgr.read(model, path);
        return model;
    }

    public void displayDataset(Model model) {
        StmtIterator iter = model.listStatements();
        int count = 0;

        while (iter.hasNext() && count < 20) { // limite pour éviter d'afficher des milliers de lignes
            Statement stmt = iter.nextStatement();
            System.out.println(stmt.getSubject() + " " + stmt.getPredicate() + " " + stmt.getObject());
            count++;
        }

        System.out.println("Triples affichés : " + count + " / Total dans le modèle : " + model.size());
    }

    public void queryDataset(Model model) {

        String queryString = "PREFIX dcterms: <http://purl.org/dc/terms/> " +
                "SELECT ?work ?title WHERE { " +
                "  ?work dcterms:title ?title . " +
                "} LIMIT 5";

        Query query = QueryFactory.create(queryString);

        try (QueryExecution qexec = QueryExecutionFactory.create(query, model)) {
            ResultSet results = qexec.execSelect();
            ResultSetFormatter.out(System.out, results, query);
        }
    }
}
