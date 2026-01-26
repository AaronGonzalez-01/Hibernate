

import com.example.dao.EquipoDAO;
import com.example.dao.JugadorDAO;
import com.example.models.Equipo;
import com.example.models.Jugador;
import com.example.seeders.DatabaseSeeder;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

public class Main {
    private static final EquipoDAO equipoDAO = new EquipoDAO();
    private static final JugadorDAO jugadorDAO = new JugadorDAO();

    public static void main(String[] args) {
        System.out.println("EJERCICIO HIBERNATE COMPLETO");
        try {
            DatabaseSeeder.main(null);
            demuestroCRUD();
            ejecutoConsultasHQL();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }
    }

    private static void demuestroCRUD() {
        Equipo realMadrid = new Equipo("Real Madrid", "La Liga");
        equipoDAO.crear(realMadrid);

        Equipo city = equipoDAO.obtenerPorId(1);
        if (city != null) {
            System.out.println("City: " + city);
            city.setLiga("Premier 2026");
            equipoDAO.actualizar(city);
        }
    }

    private static void ejecutoConsultasHQL() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // HQL 1
            Query<Equipo> q1 = session.createQuery("FROM Equipo WHERE liga = :liga", Equipo.class);
            q1.setParameter("liga", "Premier League");
            System.out.println("Premier: " + q1.list().size());
        } catch (Exception ignored) {}
    }
}
