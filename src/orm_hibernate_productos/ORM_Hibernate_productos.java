package orm_hibernate_productos;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class ORM_Hibernate_productos {

    public static void main(String[] args) {
        
        //Crear sesion factory
        
        try (SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(productos.class)
                .buildSessionFactory()
               ){
            
            //iniciar sesion
            
            try (Session session = factory.openSession()) {

                session.beginTransaction();//Se da comienzo a la transacción
                // Crear objeto producto
                productos producto = new productos("0240", "Maczibor x 20 kg", "saco", 175000);

                // Guardar en la base de datos
                session.save(producto);

                // Confirmar transacción
                session.getTransaction().commit();
                
                System.out.println("El registro fue almacenado correctamente");                  
            
            } catch (Exception e) {
                System.err.println("Error en la TRANSACCION:  " + e.getMessage());
                e.printStackTrace();            
            }     
          
        
        } catch (Exception e){
        System.err.println("Error al inicializar Hibernate:  " + e.getMessage());
        e.printStackTrace();
        }
    }
}    
