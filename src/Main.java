import java.time.LocalDate;
import java.util.Scanner;
public class Main {
 public static void main(String[] args) {
  if(args.length>0 && args[0].equals("--gui")) {
   java.io.ByteArrayOutputStream bytes=new java.io.ByteArrayOutputStream();
   java.io.PrintStream original=System.out;
   System.setOut(new java.io.PrintStream(bytes,true,java.nio.charset.StandardCharsets.UTF_8));
   main(new String[0]); System.setOut(original);
   javax.swing.SwingUtilities.invokeLater(() -> {
    javax.swing.JFrame frame=new javax.swing.JFrame("Лабораторная №10 — результат выполнения Java");
    javax.swing.JTextArea output=new javax.swing.JTextArea(bytes.toString(java.nio.charset.StandardCharsets.UTF_8));
    output.setFont(new java.awt.Font("Monospaced",java.awt.Font.PLAIN,18)); output.setEditable(false);
    output.setBorder(javax.swing.BorderFactory.createEmptyBorder(24,24,24,24));
    frame.add(output); frame.setSize(1100,360); frame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE); frame.setVisible(true);
   }); return;
  }
  String name="Университет ВГУ";
  if(args.length>0 && args[0].equals("--interactive")) { System.out.print("Название университета: "); name=new Scanner(System.in).nextLine(); }
  University u=new University(name);
  Institute i=new Institute("Программная инженерия","Университетская площадь, 1");
  Lecturer lecturer=new Lecturer("1001","Анна Смирнова","anna@example.org","Моделирование систем",i);
  ResearchAssociate researcher=new ResearchAssociate("1002","Илья Волков","ilya@example.org","Анализ данных",i);
  u.hireEmployee(lecturer); u.hireEmployee(researcher);
  u.hireEmployee(new AdministrativeEmployee("1003","Ольга Орлова","olga@example.org"));
  u.addFaculty(new Faculty("Компьютерные науки",lecturer,i));
  Course course=new Course(101,"Проектирование информационных систем",4);
  u.registerCourse(course); lecturer.teachCourse(course);
  Project project=new Project("Университетская аналитика",LocalDate.of(2026,9,1),LocalDate.of(2027,6,30));
  researcher.joinProject(project,24); lecturer.joinProject(project,12);
  System.out.println(u.summary());
  System.out.println("Кафедра: "+i.name+", "+i.address);
  System.out.println("Декан: "+lecturer.name+"; курсов: "+lecturer.courseCount());
  System.out.println("Проект: "+project.name+"; участников: "+project.participantCount());
  System.out.println("Все сценарии выполнены успешно.");
 }
}
