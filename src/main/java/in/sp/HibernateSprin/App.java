package in.sp.HibernateSprin;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import in.sp.entity.User;

public class App 
{
    public static void main( String[] args )
    {
    
    	
        Configuration config = new Configuration();
        config.configure("in/sp/config/hibernate.cfg.xml");
        
        SessionFactory sessionFactory = config.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        
 //-------------------------------------------------------------------------------------------------
        
//        try {
//        	User user = new User();
//        	user.setName("Satyarth");
//        	user.setEmail("satya@gmail.com");
//        	user.setPassword("12345");
//        	
//        	session.save(user);
//			transaction.commit();
//		} catch (Exception e) {
//			transaction.rollback();
//			e.printStackTrace();
//        }
        
        
        
//--------------------------------------------------------------------------------------------------------    
    
        try {
        	User user = session.get(User.class, 1);
			System.out.println(user.getName());
			System.out.println(user.getEmail());
			System.out.println(user.getPassword());
        }
        catch (Exception e) {
        				e.printStackTrace();
        }
    
    
    
 //---------------------------------------------------------------------------------------   

        
//        try {
//			User user = session.get(User.class, 1);
//			user.setName("Satyarth Kumar");
//			session.update(user);
//    }
//        catch (Exception e) {
//						e.printStackTrace();
//		}
//        
        
        
        
    }
    }
