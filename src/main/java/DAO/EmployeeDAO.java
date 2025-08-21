package DAO;

import Model.Employee2;
import Util.HibernateUtility;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class EmployeeDAO {

    // Insert employee
    public void insert(Employee2 emp) {
        Transaction tx = null;
        try (Session session = HibernateUtility.getSf().openSession()) {
            tx = session.beginTransaction();
            session.persist(emp);
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                try {
                    tx.rollback();
                } catch (Exception rbEx) {
                    rbEx.printStackTrace();
                }
            }
            e.printStackTrace();
            throw e;
        }
    }

    // Get all employees
    public List<Employee2> getAll() {
        try (Session session = HibernateUtility.getSf().openSession()) {
            return session.createQuery("FROM Employee2", Employee2.class).getResultList();
        }
    }

    // Get all employees sorted by a given property
    public List<Employee2> getAllSorted(String orderBy) {
        String sortProp;
        switch (orderBy) {
            case "empId":
                sortProp = "empId";
                break;
            case "empDOB":
                sortProp = "empDOB";
                break;
            case "empFirstName":
                sortProp = "empFirstName";
                break;
            default:
                sortProp = "empId"; // fallback
        }

        try (Session session = HibernateUtility.getSf().openSession()) {
            // ✅ Added dot after e.
            return session.createQuery("FROM Employee2 e ORDER BY e." + sortProp, Employee2.class)
                    .getResultList();
        }
    }

    // Get employees sorted by age (older first)
    public List<Employee2> getAllSortedByAge() {
        try (Session session = HibernateUtility.getSf().openSession()) {
            // ASC → oldest first, DESC → youngest first
            return session.createQuery("FROM Employee2 e ORDER BY e.empDOB ASC", Employee2.class)
                    .getResultList();
        }
    }
}
