package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo
{
    public static void main(String[] args)
    {
        SessionFactory sessionFactory = new Configuration()
                .configure()
                .addAnnotatedClass(Library.class)
                .buildSessionFactory();

        try {
            int generatedId = insertLibrary(sessionFactory);

            if (generatedId > 0) {
                deleteLibraryById(sessionFactory, generatedId);
            }
        }
        finally {
            sessionFactory.close();
        }
    }

    private static int insertLibrary(SessionFactory sessionFactory)
    {
        Library lib = new Library();
        lib.setName("Central Library");
        lib.setDescription("Books, journals and digital learning resources");
        lib.setDate(new Date());
        lib.setStatus("ACTIVE");
        lib.setAuthor("Administration");
        lib.setCategory("Academic");
        lib.setLocation("Main Block");

        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();

            session.save(lib);
            transaction.commit();

            System.out.println("Record inserted with ID: " + lib.getId());
            return lib.getId();
        }
    }

    private static void deleteLibraryById(SessionFactory sessionFactory, int libraryId)
    {
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();

            Library library = session.get(Library.class, libraryId);

            if (library != null) {
                session.delete(library);
                System.out.println("Record deleted for ID: " + libraryId);
            }
            else {
                System.out.println("No record found for ID: " + libraryId);
            }

            transaction.commit();
        }
    }
}