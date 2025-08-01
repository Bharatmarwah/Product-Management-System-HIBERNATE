package in.bm.Main;

import in.bm.entity.Puser;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.List;
import java.util.Scanner;

public class main {

    static SessionFactory sessionFactory;

    public static void main(String[] args) {
        main main = new main();

        sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--WELCOME TO PRODUCT INVENTORY MANAGEMENT SYSTEM--");
            System.out.println("1) ADD NEW PRODUCT");
            System.out.println("2) UPDATE EXISTING PRODUCT");
            System.out.println("3) DELETE A PRODUCT");
            System.out.println("4) VIEW PRODUCTS");
            System.out.println("5) EXIT");
            System.out.print("ENTER YOUR CHOICE: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1 -> main.addProduct(sc);
                case 2 -> main.updateProduct(sc);
                case 3 -> main.deleteProduct(sc);
                case 4 -> main.viewProducts();
                case 5 -> {
                    sessionFactory.close();
                    System.out.println("Exited.");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    public void addProduct(Scanner sc) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        Puser puser = new Puser();

        System.out.print("ENTER PRODUCT ID: ");
        puser.setId(sc.nextLong());
        System.out.print("ENTER PRODUCT NAME: ");
        puser.setName(sc.next());
        System.out.print("ENTER PRICE: ");
        puser.setPrize(sc.nextDouble());
        System.out.print("ENTER QUANTITY: ");
        puser.setQuantity(sc.nextInt());

        session.save(puser);
        tx.commit();
        session.close();

        System.out.println("Product added successfully.");
    }

    public void updateProduct(Scanner sc) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Product ID to update: ");
        Long id = sc.nextLong();

        Puser puser = session.get(Puser.class, id);
        if (puser != null) {
            System.out.print("Enter NEW Product Name: ");
            puser.setName(sc.next());
            System.out.print("Enter NEW Price: ");
            puser.setPrize(sc.nextDouble());
            System.out.print("Enter NEW Quantity: ");
            puser.setQuantity(sc.nextInt());

            session.update(puser);
            tx.commit();
            System.out.println("Product updated successfully.");
        } else {
            System.out.println("Product not found.");
            tx.rollback();
        }

        session.close();
    }

    public void deleteProduct(Scanner sc) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Product ID to delete: ");
        Long id = sc.nextLong();

        Puser puser = session.get(Puser.class, id);
        if (puser != null) {
            session.delete(puser);
            tx.commit();
            System.out.println("Product deleted successfully.");
        } else {
            System.out.println("Product not found.");
            tx.rollback();
        }

        session.close();
    }

    public void viewProducts() {
        Session session = sessionFactory.openSession();

        List<Puser> list = session.createQuery("from Puser", Puser.class).list();
        System.out.println("\nPRODUCT LIST:");
        for (Puser p : list) {
            System.out.println("ID: " + p.getId() + ", Name: " + p.getName() +
                    ", Price: " + p.getPrize() + ", Quantity: " + p.getQuantity());
        }

        session.close();
    }
}
