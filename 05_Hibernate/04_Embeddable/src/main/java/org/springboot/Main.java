package org.springboot;

//In Hibernate / JPA, @Embeddable is an annotation used to group related fields into a
// reusable Java class without creating a separate database table for it.
// Instead, all fields inside the @Embeddable class are flattened directly into
// the columns of whichever @Entity table uses it.
// Think of it as a value object—like an Address (street, city, zipCode)—that belongs
// to a User or a Company and doesn't need its own primary key (@Id) or table.

//1. How It Works (Code Example)
//Step 1: Mark the reusable class(Address) with @Embeddable
//Notice there is no @Entity and no @Id

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//Step 2: Use it inside an @Entity (Users.java) with @Embedded
public class Main {
    public static void main(String[] args) {
        SessionFactory sf = new Configuration()
                .addAnnotatedClass(User.class)
                .configure()
                .buildSessionFactory();

        Session session = sf.openSession();


        User user = new User();
        user.setName("Taj");
        Address address = new Address();
        address.setCity("Shirdi");
        address.setStreet("Sonar Galli");
        address.setZipcode("423109");
        user.setAddress(address);

        Transaction transaction = session.beginTransaction();
//        session.merge(user);
        transaction.commit();

        User user2 = session.find(User.class,1);
        System.out.println(user2.toString());

        session.close();
        sf.close();
    }
}