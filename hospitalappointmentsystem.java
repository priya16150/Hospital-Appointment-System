import java.util.*;

class DoctorBusyException extends Exception{
     DoctorBusyException(String msg){
          super(msg);
     }
}

abstract class Person{
    protected int id;
    protected String name;
    
    Person(int id,String name){
         this.id = id;
         this.name = name;
    }
}

class Doctor extends Person{
     String specialization ;
     boolean available = true;
     
     Doctor(int id,String name,String specialization){
          super (id,name);
          this.specialization = specialization;
     }
}


class Patient extends Person{
     int age ;
     
     Patient(int id,String name, int age){
          super(id,name);
          this.age = age;
     }
}



class Appointment{
     Doctor doctor;
     Patient patient;
     String date;
     
     Appointment(Doctor d,Patient p,String date){
          this.doctor = d;
          this.patient = p;
          this.date = date;
     }
}

class HospitalService{
     List<Doctor> doctors = new ArrayList<>();
     List<Appointment>appointments = new ArrayList<>();
     
     void addDoctor(Doctor d){
          doctors.add(d);
     }
     
   
     void showDoctors(){
          System.out.println("\n ------Doctors List------   ");
          for(Doctor d : doctors){
               System.out.println(d.id + "||" + d.name +"||"+d.specialization + "||" + "Available: " + d.available);
          }
     }


Doctor getDoctor(int id){
     for(Doctor d : doctors){
          if(d.id == id)
          return d;
     }
     return null;
}
void bookAppointment(Doctor d,Patient p,String date)
throws DoctorBusyException{
       if(!d.available){
            throw new DoctorBusyException("doctor already booked");
            }
            
            appointments.add(new Appointment(d,p,date));
            d.available = false;
            
            System.out.println("Appointment booked successfully");
       }

}
public class hospitalappointmentsystem{
     public static void main(String[]args){
          
          Scanner in = new Scanner(System.in);
          HospitalService service = new HospitalService();
          
          service.addDoctor(new Doctor(1,"Dr.minion","cardiology"));
          service.addDoctor(new Doctor(2,"Dr.inion","dermatology"));
          service.addDoctor(new Doctor(3,"Dr.priya","ENT"));
          service.addDoctor(new Doctor(4,"Dr.sathyapriya","gynocologist"));
          service.addDoctor(new Doctor(5,"Dr.angel","psycyrist"));
  boolean running = true;
  while(running){
       System.out.println("\n1.showDoctors");
       System.out.println("2.Book Appointment");
       System.out.println("3.Exit");
       System.out.print("Choice: ");
       
       int choice = in.nextInt();
       
       switch(choice){
            
          case 1 :
            service.showDoctors();
            break;
          case 2 :
            try{
               System.out.print("Patient ID: ");
               int pid = in.nextInt();
               System.out.print("Patient Name: ");
               String pname=in.next();
               System.out.print("Age: ");
               int age = in.nextInt();
               
               
               Patient p = new Patient(pid,pname,age);
               
               service.showDoctors();
               System.out.print("Doctor ID: ");
               int did=in.nextInt();
               
               Doctor d = service.getDoctor(did);
               if(d == null){
                    System.out.println("Doctor not Found");
                    break;
               }
               System.out.print("Date: ");
               String date = in.next();
               
               service.bookAppointment(d, p, date);
               }
               catch(DoctorBusyException e){
                    System.out.println("Error: " + e.getMessage());
               }
               break;
               
          case 3:
               System.out.println("Exiting....");
               running = false;
               break;
               
               default :
               System .out.println("Invalid choice");
            
            
       }
  }
           in.close();
     }
}