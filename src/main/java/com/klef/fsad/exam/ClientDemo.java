package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        try 
        {
            tx = session.beginTransaction();

            System.out.println("1. Insert Supplier");
            System.out.println("2. Update Supplier");
            int choice = sc.nextInt();
            sc.nextLine();

            if(choice == 1)
            {
                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Description: ");
                String desc = sc.nextLine();

                System.out.print("Enter Status: ");
                String status = sc.nextLine();

                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                System.out.print("Enter Contact: ");
                String contact = sc.nextLine();

                Supplier s = new Supplier(name, desc, new Date(), status, email, contact);

                session.save(s);
                System.out.println("Supplier Inserted Successfully!");
            }
            else if(choice == 2)
            {
                System.out.print("Enter Supplier ID to update: ");
                int id = sc.nextInt();
                sc.nextLine();

                Supplier s = session.get(Supplier.class, id);

                if(s != null)
                {
                    System.out.print("Enter New Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter New Status: ");
                    String status = sc.nextLine();

                    s.setName(name);
                    s.setStatus(status);

                    session.update(s);

                    System.out.println("Supplier Updated Successfully!");
                }
                else
                {
                    System.out.println("Supplier Not Found!");
                }
            }

            tx.commit();
        } 
        catch (Exception e) 
        {
            if(tx != null) tx.rollback();
            e.printStackTrace();
        } 
        finally 
        {
            session.close();
        }
    }
}