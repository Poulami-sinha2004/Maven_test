package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;
import java.util.stream.Collectors;

public class TaskDAO {

    private final EntityManagerFactory ef;
    private final EntityManager em;

    public TaskDAO() {
        this.ef = Persistence.createEntityManagerFactory("taskPU");
        this.em = ef.createEntityManager();
    }

    public TaskDTO create(Task task) {
        try {
            em.getTransaction().begin();
            em.persist(task);
            em.getTransaction().commit();
            return convertToDTO(task);
        } catch (Exception e) {
            if (em.getTransaction().isActive())
                em.getTransaction().rollback();
            throw new RuntimeException(e);
        }
    }

    public TaskDTO findById(Long id) {
        Task task = em.find(Task.class, id);
        return task != null ? convertToDTO(task) : null;
    }

    public List<TaskDTO> findAll() {
        List<Task> tasks = em.createQuery("FROM Task", Task.class)
                .getResultList();

        return tasks.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public TaskDTO update(Long id, String newTask, String newDescription) {
        try {
            em.getTransaction().begin();

            Task task = em.find(Task.class, id);
            if (task == null)
                return null;

            task.setTask(newTask);
            task.setDescription(newDescription);

            em.getTransaction().commit();
            return convertToDTO(task);

        } catch (Exception e) {
            if (em.getTransaction().isActive())
                em.getTransaction().rollback();
            throw new RuntimeException(e);
        }
    }

    public boolean delete(Long id) {
        try {
            em.getTransaction().begin();

            Task task = em.find(Task.class, id);
            if (task == null)
                return false;

            em.remove(task);
            em.getTransaction().commit();
            return true;

        } catch (Exception e) {
            if (em.getTransaction().isActive())
                em.getTransaction().rollback();
            throw new RuntimeException(e);
        }
    }

    private TaskDTO convertToDTO(Task task) {
        return new TaskDTO(
                task.getId(),
                task.getTask(),
                task.getDescription()
        );
    }

    public void close() {
        if (em.isOpen()) em.close();
        if (ef.isOpen()) ef.close();
    }
}