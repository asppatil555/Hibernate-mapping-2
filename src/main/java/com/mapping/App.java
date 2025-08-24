package com.mapping;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.mapping.Entity.Documents;
import com.mapping.Entity.Student;
import com.mapping.Utility.HibernateUtility;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Data save" );
    	
    	SessionFactory factory=HibernateUtility.getSessionFactory();
    	Session session=factory.openSession();
    	Transaction trans=session.beginTransaction();
    	
         Documents document=new Documents();
         document.setAadharno(123456);
         document.setPanNo("abc123");
         
         Student s=new Student();
         s.setFname("Akshay");
         s.setLname("Patil");
         s.setDocuments(document);
         
         session.persist(s);
         trans.commit();
         session.close();
         
    	
    }
}
