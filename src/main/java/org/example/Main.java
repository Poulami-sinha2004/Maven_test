package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        TaskDAO dao = new TaskDAO();

        Task t1 = new Task();
        t1.setTask("Learn JPA");
        t1.setDescription("Full CRUD Practice");

        Task t2 = new Task();
        t2.setTask("Learn Hibernate");
        t2.setDescription("ORM Framework");

        Task t3 = new Task();
        t3.setTask("Learn JPQL");
        t3.setDescription("Query Language");

        TaskDTO dto1 = dao.create(t1);
        TaskDTO dto2 = dao.create(t2);
        TaskDTO dto3 = dao.create(t3);

        System.out.println("Inserted Tasks:");
        System.out.println(dto1);
        System.out.println(dto2);
        System.out.println(dto3);

        System.out.println("\nAll Tasks After Insert:");
        List<TaskDTO> allTasks = dao.findAll();
        allTasks.forEach(System.out::println);

        TaskDTO updated = dao.update(dto2.getId(),
                "Master Hibernate",
                "Advanced ORM");
        System.out.println("\nUpdated Task:");
        System.out.println(updated);

        dao.delete(dto1.getId());

        System.out.println("\nAll Tasks After Deletion:");
        dao.findAll().forEach(System.out::println);

        dao.close();
    }
}