import Subject.WeatherStation;
import Observer.Citizen;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        WeatherStation station = new WeatherStation();

        Map<String, Citizen> citizens = new HashMap<>();
        Map<String, Set<String>> citizenSubscriptions = new HashMap<>();

        station.addCategory("Lluvia");
        station.addCategory("Viento");
        station.addCategory("Tormenta");
        station.addCategory("Calor");
        station.addCategory("Nieve");

        System.out.println("Bienvenido al sistema de alertas meteorológicas!");

        while (true) {
            System.out.println("\nMENÚ PRINCIPAL:");
            System.out.println("---------------------------------------------");
            System.out.println("1. Registrar nuevo ciudadano");
            System.out.println("2. Suscribir ciudadano a nuevas alertas");
            System.out.println("3. Publicar una alerta");
            System.out.println("4. Consultar última alerta");
            System.out.println("5. Desuscribirse de alertas");
            System.out.println("6. Salir");
            System.out.println("---------------------------------------------");
            System.out.print("--> Selecciona una opción: ");

            if (!scanner.hasNextInt()) {
                System.out.println("ERROR: Ingresa un número válido.");
                scanner.next();
                continue;
            }

            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {

                case 1: {
                    System.out.print("\n--> Ingresa el nombre del ciudadano: ");
                    String name = scanner.nextLine().trim();

                    if (name.isEmpty()) {
                        System.out.println("ERROR: El nombre no puede estar vacío.");
                        break;
                    }

                    if (citizens.containsKey(name)) {
                        System.out.println("ERROR: El ciudadano ya existe.");
                        break;
                    }

                    Citizen citizen = new Citizen(name);
                    citizens.put(name, citizen);
                    citizenSubscriptions.put(name, new HashSet<>());

                    System.out.println("\nALERTAS DISPONIBLES: Lluvia, Viento, Tormenta, Calor, Nieve");
                    System.out.print("--> Introduce las alertas a las que deseas suscribirte (separadas por comas): ");
                    String[] selected = scanner.nextLine().split(",");

                    for (String s : selected) {
                        String category = s.trim();
                        if (station.hasCategory(category)) {
                            station.attach(citizen, category);
                            citizenSubscriptions.get(name).add(category);
                        } else if (!category.isEmpty()) {
                            System.out.println("ERROR: Categoría inválida: " + category);
                        }
                    }

                    System.out.println("Ciudadano registrado correctamente.");
                    break;
                }

                case 2: {
                    System.out.print("\n--> Ingresa el nombre del ciudadano: ");
                    String name = scanner.nextLine().trim();

                    if (!citizens.containsKey(name)) {
                        System.out.println("ERROR: Ciudadano no encontrado.");
                        break;
                    }

                    Set<String> current = citizenSubscriptions.get(name);
                    System.out.println("Actualmente suscrito a: " + current);

                    System.out.print("--> Nuevas alertas (separadas por comas): ");
                    String[] nuevas = scanner.nextLine().split(",");

                    for (String s : nuevas) {
                        String category = s.trim();
                        if (station.hasCategory(category)) {
                            if (current.contains(category)) {
                                System.out.println("Ya estabas suscrito a: " + category);
                            } else {
                                station.attach(citizens.get(name), category);
                                current.add(category);
                            }
                        } else if (!category.isEmpty()) {
                            System.out.println("ERROR: Categoría inválida: " + category);
                        }
                    }
                    break;
                }

                case 3: {
                    System.out.print("\n--> Categoría de la alerta: ");
                    String category = scanner.nextLine().trim();

                    if (!station.hasCategory(category)) {
                        System.out.println("ERROR: Categoría inexistente.");
                        break;
                    }

                    System.out.print("--> Descripción de la alerta: ");
                    String alert = scanner.nextLine().trim();

                    station.publishAlert(category, alert);
                    break;
                }

                case 4: {
                    System.out.print("\n--> Nombre del ciudadano: ");
                    String name = scanner.nextLine().trim();

                    if (!citizens.containsKey(name)) {
                        System.out.println("ERROR: Ciudadano no encontrado.");
                        break;
                    }

                    Set<String> subs = citizenSubscriptions.get(name);
                    System.out.println("Suscripciones: " + subs);

                    System.out.print("--> Categoría a consultar: ");
                    String category = scanner.nextLine().trim();

                    if (!subs.contains(category)) {
                        System.out.println("ERROR: No estás suscrito a esa alerta.");
                        break;
                    }

                    citizens.get(name).pullUpdate(station, category);
                    break;
                }

                case 5: {
                    System.out.print("\n--> Nombre del ciudadano: ");
                    String name = scanner.nextLine().trim();

                    if (!citizens.containsKey(name)) {
                        System.out.println("ERROR: Ciudadano no encontrado.");
                        break;
                    }

                    Set<String> subs = citizenSubscriptions.get(name);
                    System.out.println("Suscripciones actuales: " + subs);

                    System.out.print("--> Alertas a eliminar (separadas por comas): ");
                    String[] remove = scanner.nextLine().split(",");

                    for (String s : remove) {
                        String category = s.trim();
                        if (subs.contains(category)) {
                            station.detach(citizens.get(name), category);
                            subs.remove(category);
                        } else {
                            System.out.println("No estabas suscrito a: " + category);
                        }
                    }
                    break;
                }

                case 6:
                    System.out.println("Hasta pronto 👋");
                    scanner.close();
                    return;

                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
}
