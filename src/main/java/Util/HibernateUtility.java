package Util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtility {
    private static final SessionFactory sf = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            return new Configuration().configure().buildSessionFactory();

        } catch (Throwable e) {
            throw new ExceptionInInitializerError("Session creation failed" + e);
        }
    }

    public static SessionFactory getSf() {
        return sf;
    }

    public static void shutdown() {
        if (sf != null && !sf.isClosed()) {
            sf.close();
        }
    }
}
