package dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;


import com.hibernate.util.HibernateUtil;

import model.Medicamento;

public class MedicamentoDAO {
    public void insertMedicamento(Medicamento m) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(m);
            transaction.commit();

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public void updateMedicamento(Medicamento m) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(m);
            transaction.commit();

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public void deleteMedicamento(int id) {
        Transaction transaction = null;
        Medicamento m = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            m = session.get(Medicamento.class, id);

            if (m != null) {
                session.remove(m);
            }

            transaction.commit();

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public Medicamento selectMedicamentoById(int id) {
        Transaction transaction = null;
        Medicamento m = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            m = session.get(Medicamento.class, id);
            transaction.commit();

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
        return m;
    }

    public List<Medicamento> selectAllMedicamentos() {
		Transaction transaction = null;
		List<Medicamento> medicamentos = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			medicamentos = session.createQuery("FROM Medicamento", Medicamento.class).getResultList();
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}
		}
		return medicamentos;
	}

  
}
