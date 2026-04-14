import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        UserDao dao = new UserDao();

        while (true) {
            System.out.println("\n1. Crear");
            System.out.println("2. Listar");
            System.out.println("3. Actualizar");
            System.out.println("4. Eliminar");
            System.out.println("5. Salir");

            int op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    dao.crear(new User(nombre, email));
                    break;

                case 2:
                    List<User> lista = dao.listar();
                    for (User u : lista) {
                        System.out.println(u.getId() + " - " + u.getNombre() + " - " + u.getEmail());
                    }
                    break;

                case 3:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nuevo nombre: ");
                    String n = sc.nextLine();
                    System.out.print("Nuevo email: ");
                    String e = sc.nextLine();
                    dao.actualizar(new User(id, n, e));
                    break;

                case 4:
                    System.out.print("ID a eliminar: ");
                    int idDel = sc.nextInt();
                    dao.eliminar(idDel);
                    break;

                case 5:
                    return;
            }
        }
    }
    }
