package demo.main;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.demo.entity.SafetyIncident;
import com.demo.util.HibernateUtil;

public class OpenIncidentsQueue {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== RPT6 : Open Incidents Queue ===");

        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql = """
            from SafetyIncident s
            where s.mineId = :mineId
              and s.status = 'OPEN'
            order by s.incidentDate desc
        """;

        // ✅ Hibernate 6 correct SELECT query
        Query<SafetyIncident> query =
                session.createQuery(hql, SafetyIncident.class);

        query.setParameter("mineId", mineId);

        // ✅ use getResultList()
        List<SafetyIncident> incidents = query.getResultList();

        System.out.println("\n--- Open Incidents Queue ---");
        System.out.println("IncidentID | Date | Type | Severity | Cost | Status");

        incidents.forEach(s -> {
            System.out.println(
                s.getIncidentId() + " | " +
                s.getIncidentDate() + " | " +
                s.getType() + " | " +
                s.getSeverity() + " | " +
                s.getCost() + " | " +
                s.getStatus()
            );
        });

        session.close();
        sc.close();
    }
}