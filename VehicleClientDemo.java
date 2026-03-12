package com.klef.fsad.exam;

import jakarta.persistence.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.Date;

@Entity
@Table(name="vehicle")
class Vehicle
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String description;
    private Date date;
    private String status;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

public class ClientDemo
{
    public static void main(String[] args)
    {
        SessionFactory sf = new Configuration()
                .configure()
                .addAnnotatedClass(Vehicle.class)
                .buildSessionFactory();

        Session session = sf.openSession();
        session.beginTransaction();

        // Insert Record
        Vehicle v = new Vehicle();
        v.setName("Car");
        v.setDescription("Four Wheeler Vehicle");
        v.setDate(new Date());
        v.setStatus("Available");

        session.save(v);

        // Update Record using ID
        Vehicle v1 = session.get(Vehicle.class, 1);
        if(v1 != null)
        {
            v1.setName("Updated Car");
            v1.setStatus("Sold");
            session.update(v1);
        }

        session.getTransaction().commit();
        session.close();
        sf.close();

        System.out.println("Record Inserted and Updated Successfully");
    }
}