
package orm_hibernate_productos;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ORM_Actualizar {

    public static void main(String[] args) {

        // Crear SessionFactory
        try (SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml") // Cargar configuración de Hibernate
                .addAnnotatedClass(productos.class) // Registrar la entidad
                .buildSessionFactory()) {

            // Iniciar sesión
            try (Session session = factory.openSession()) {
                session.beginTransaction(); // Iniciar transacción

                // ID del producto que se quiere actualizar
                int iditem = 24; // Cambiar según la BD

                // Buscar el producto en la base de datos
                productos product = session.get(productos.class, iditem);

                if (product != null) {
                    // Actualizar los valores
                    product.setReferencia("311070");
                    product.setDescripcion("Quimifos csfe x 46 kg");
                    product.setUnidad_medida("BULTO");
                    product.setValor(150000);
                    
                    
                    // 🔹 Guardar cambios
                    session.getTransaction().commit();
                    System.out.println("Producto actualizado: " + product);
                } else {
                    System.out.println("No se encontró el producto con ID: " + iditem);
                }

            } catch (Exception e) {
                System.err.println("Error en la actualización: " + e.getMessage());
                e.printStackTrace();
            } finally {
                factory.close(); // Cerrar la fábrica de sesiones
            }

        } catch (Exception e) {
            System.err.println("Error al inicializar Hibernate: " + e.getMessage());
            e.printStackTrace();
        }
                       
        
    }
    
}
