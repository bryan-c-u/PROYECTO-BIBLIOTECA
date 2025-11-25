import java.util.Scanner;
import java.util.List;
import java.time.LocalDate;

import model.Autor;
import model.Libros;
import model.Socios;
import model.Prestamos;

import repository.AutorRepository;
import repository.LibroRepository;
import repository.SocioRepository;
import repository.PrestamoRepository;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        AutorRepository autorRepository = new AutorRepository();
        LibroRepository libroRepository = new LibroRepository();
        SocioRepository socioRepository = new SocioRepository();
        PrestamoRepository prestamoRepository = new PrestamoRepository();

        boolean menuPrincipal = true;

        while (menuPrincipal) {
            System.out.println(" BIENVENIDO A TU BIBLIOTECA VIRTUAL ");
            System.out.println("Seleccione el módulo a utilizar:");
            System.out.println("1 - Módulo de Autores");
            System.out.println("2 - Módulo de Libros");
            System.out.println("3 - Módulo de Socios");
            System.out.println("4 - Módulo de Préstamos y Devoluciones");
            System.out.println("5 - Salir");

            int opcionModulo = scanner.nextInt();
            scanner.nextLine();

            switch (opcionModulo) {

                case 1:
                    boolean menuAutores = true;
                    while (menuAutores) {
                        System.out.println(" MÓDULO DE AUTORES ");
                        System.out.println("1 - Añadir nuevo autor");
                        System.out.println("2 - Listar todos los autores");
                        System.out.println("3 - Buscar autor por ID");
                        System.out.println("4 - Actualizar autor");
                        System.out.println("5 - Eliminar autor");
                        System.out.println("6 - Filtrar autores por nombre");
                        System.out.println("7 - Volver al menú principal");

                        int opcionAutores = scanner.nextInt();
                        scanner.nextLine();

                        switch (opcionAutores) {
                            case 1:
                                System.out.println("Ingrese el nombre del autor:");
                                String nombreNuevo = scanner.nextLine();
                                System.out.println("Ingrese la nacionalidad del autor:");
                                String nacionalidadNueva = scanner.nextLine();
                                Autor autorNuevo = new Autor(nombreNuevo, nacionalidadNueva);
                                autorRepository.insertarAutor(autorNuevo);
                                break;

                            case 2:
                                List<Autor> listaAutores = autorRepository.listarAutores();
                                System.out.println("\nLista de autores:");
                                for (Autor autor : listaAutores) {
                                    System.out.println("ID: " + autor.getId() +
                                            ", Nombre: " + autor.getNombre() +
                                            ", Nacionalidad: " + autor.getNacionalidad());
                                }
                                break;

                            case 3:
                                System.out.println("Ingrese el ID del autor a buscar:");
                                long idAutorBuscar = scanner.nextLong();
                                scanner.nextLine();
                                Autor autorBuscado = autorRepository.buscarAutor(idAutorBuscar);
                                if (autorBuscado != null) {
                                    System.out.println("ID: " + autorBuscado.getId() +
                                            ", Nombre: " + autorBuscado.getNombre() +
                                            ", Nacionalidad: " + autorBuscado.getNacionalidad());
                                } else {
                                    System.out.println("Autor no encontrado.");
                                }
                                break;

                            case 4:
                                System.out.println("Ingrese el ID del autor a actualizar:");
                                long idAutorActualizar = scanner.nextLong();
                                scanner.nextLine();
                                Autor autorActualizar = autorRepository.buscarAutor(idAutorActualizar);
                                if (autorActualizar != null) {
                                    System.out.println("Nombre actual: " + autorActualizar.getNombre());
                                    System.out.println("Ingrese nuevo nombre:");
                                    String nuevoNombre = scanner.nextLine();
                                    System.out.println("Nacionalidad actual: " + autorActualizar.getNacionalidad());
                                    System.out.println("Ingrese nueva nacionalidad:");
                                    String nuevaNacionalidad = scanner.nextLine();
                                    autorActualizar.setNombre(nuevoNombre);
                                    autorActualizar.setNacionalidad(nuevaNacionalidad);
                                    autorRepository.actualizarAutor(autorActualizar);
                                } else {
                                    System.out.println("Autor no encontrado para actualizar.");
                                }
                                break;

                            case 5:
                                System.out.println("Ingrese el ID del autor a eliminar:");
                                long idAutorEliminar = scanner.nextLong();
                                scanner.nextLine();
                                autorRepository.eliminarAutor(idAutorEliminar);
                                break;

                            case 6:
                                System.out.println("Ingrese nombre o parte del nombre para filtrar:");
                                String filtroNombre = scanner.nextLine();
                                List<Autor> autoresFiltrados = autorRepository.filtrarPorNombre(filtroNombre);
                                System.out.println("\nAutores filtrados:");
                                for (Autor autor : autoresFiltrados) {
                                    System.out.println("ID: " + autor.getId() +
                                            ", Nombre: " + autor.getNombre() +
                                            ", Nacionalidad: " + autor.getNacionalidad());
                                }
                                break;

                            case 7:
                                menuAutores = false;
                                break;

                            default:
                                System.out.println("Opción inválida.");
                                break;
                        }
                    }
                    break;

                case 2:
                    boolean menuLibros = true;
                    while (menuLibros) {
                        System.out.println(" MÓDULO DE LIBROS ");
                        System.out.println("1 - Añadir nuevo libro");
                        System.out.println("2 - Listar todos los libros");
                        System.out.println("3 - Buscar libro por ISBN");
                        System.out.println("4 - Buscar libro por título");
                        System.out.println("5 - Actualizar libro");
                        System.out.println("6 - Eliminar libro");
                        System.out.println("7 - Volver al menú principal");

                        int opcionLibros = scanner.nextInt();
                        scanner.nextLine();

                        switch (opcionLibros) {
                            case 1:
                                System.out.println("Ingrese ISBN del libro:");
                                String isbnNuevo = scanner.nextLine();
                                System.out.println("Ingrese título del libro:");
                                String tituloNuevo = scanner.nextLine();
                                System.out.println("Ingrese ID del autor:");
                                long idAutorLibro = scanner.nextLong();
                                scanner.nextLine();
                                Autor autorLibro = autorRepository.buscarAutor(idAutorLibro);
                                if (autorLibro == null) {
                                    System.out.println("Autor no encontrado. Cree primero el autor.");
                                    break;
                                }
                                System.out.println("Ingrese año de publicación :");
                                int anioPublicacion = scanner.nextInt();
                                scanner.nextLine();
                                System.out.println("Ingrese cantidad disponible : ");
                                int cantidadDisponible = scanner.nextInt();
                                scanner.nextLine();
                                Libros libroNuevo = new Libros(isbnNuevo, tituloNuevo, autorLibro,
                                        LocalDate.of(anioPublicacion, 1, 1), cantidadDisponible);
                                libroRepository.insertarLibro(libroNuevo);
                                break;

                            case 2:
                                List<Libros> listaLibros = libroRepository.listarLibros();
                                System.out.println("\nLista de libros:");
                                for (Libros libro : listaLibros) {
                                    System.out.println("ISBN: " + libro.getIsbn() +
                                            ", Título: " + libro.getTitulo() +
                                            ", Autor: " + libro.getAutor().getNombre() +
                                            ", Año: " + libro.getAño_publicacion().getYear() +
                                            ", Cantidad disponible: " + libro.getCantidad_disponible());
                                }
                                break;

                            case 3:
                                System.out.println("Ingrese ISBN del libro a buscar:");
                                String isbnBuscar = scanner.nextLine();
                                Libros libroBuscado = libroRepository.buscarPorISBN(isbnBuscar);
                                if (libroBuscado != null) {
                                    System.out.println("ISBN: " + libroBuscado.getIsbn() +
                                            ", Título: " + libroBuscado.getTitulo() +
                                            ", Autor: " + libroBuscado.getAutor().getNombre() +
                                            ", Año: " + libroBuscado.getAño_publicacion().getYear() +
                                            ", Cantidad disponible: " + libroBuscado.getCantidad_disponible());
                                } else {
                                    System.out.println("Libro no encontrado.");
                                }
                                break;

                            case 4:
                                System.out.println("Ingrese parte del título a buscar:");
                                String tituloBuscar = scanner.nextLine();
                                List<Libros> librosFiltrados = libroRepository.buscarPorTitulo(tituloBuscar);
                                System.out.println("\nLibros encontrados:");
                                for (Libros libro : librosFiltrados) {
                                    System.out.println("ISBN: " + libro.getIsbn() +
                                            ", Título: " + libro.getTitulo() +
                                            ", Autor: " + libro.getAutor().getNombre() +
                                            ", Año: " + libro.getAño_publicacion().getYear() +
                                            ", Cantidad disponible: " + libro.getCantidad_disponible());
                                }
                                break;

                            case 5:
                                System.out.println("Ingrese ISBN del libro a actualizar:");
                                String isbnActualizar = scanner.nextLine();
                                Libros libroActualizar = libroRepository.buscarPorISBN(isbnActualizar);
                                if (libroActualizar != null) {
                                    System.out.println("Título actual: " + libroActualizar.getTitulo());
                                    System.out.println("Ingrese nuevo título:");
                                    String nuevoTitulo = scanner.nextLine();
                                    System.out.println("Autor actual: " + libroActualizar.getAutor().getNombre());
                                    System.out.println("Ingrese ID del nuevo autor:");
                                    long idNuevoAutor = scanner.nextLong();
                                    scanner.nextLine();
                                    Autor nuevoAutor = autorRepository.buscarAutor(idNuevoAutor);
                                    if (nuevoAutor == null) {
                                        System.out.println("Autor no encontrado, actualización cancelada.");
                                        break;
                                    }
                                    System.out.println("Año actual: " + libroActualizar.getAño_publicacion().getYear());
                                    System.out.println("Ingrese nuevo año de publicación:");
                                    int nuevoAnio = scanner.nextInt();
                                    scanner.nextLine();
                                    System.out.println("Cantidad actual: " + libroActualizar.getCantidad_disponible());
                                    System.out.println("Ingrese nueva cantidad disponible:");
                                    int nuevaCantidad = scanner.nextInt();
                                    scanner.nextLine();

                                    libroActualizar.setTitulo(nuevoTitulo);
                                    libroActualizar.setAutor(nuevoAutor);
                                    libroActualizar.setAño_publicacion(LocalDate.of(nuevoAnio, 1, 1));
                                    libroActualizar.setCantidad_disponible(nuevaCantidad);
                                    libroRepository.actualizarLibro(libroActualizar);
                                } else {
                                    System.out.println("Libro no encontrado para actualizar.");
                                }
                                break;

                            case 6:
                                System.out.println("Ingrese ISBN del libro a eliminar:");
                                String isbnEliminar = scanner.nextLine();
                                libroRepository.eliminarLibro(isbnEliminar);
                                break;

                            case 7:
                                menuLibros = false;
                                break;

                            default:
                                System.out.println("Opción inválida.");
                                break;
                        }
                    }
                    break;

                case 3:
                    boolean menuSocios = true;
                    while (menuSocios) {
                        System.out.println(" MÓDULO DE SOCIOS ");
                        System.out.println("1 - Añadir nuevo socio");
                        System.out.println("2 - Listar todos los socios");
                        System.out.println("3 - Buscar socio por DNI");
                        System.out.println("4 - Actualizar socio");
                        System.out.println("5 - Eliminar socio");
                        System.out.println("6 - Volver al menú principal");

                        int opcionSocios = scanner.nextInt();
                        scanner.nextLine();

                        switch (opcionSocios) {
                            case 1:
                                System.out.println("Ingrese nombre del socio:");
                                String nombreSocio = scanner.nextLine();
                                System.out.println("Ingrese apellido del socio:");
                                String apellidoSocio = scanner.nextLine();
                                System.out.println("Ingrese DNI del socio:");
                                String dniSocio = scanner.nextLine();
                                System.out.println("Ingrese teléfono del socio:");
                                int telefonoSocio = scanner.nextInt();
                                scanner.nextLine();
                                Socios socioNuevo = new Socios(nombreSocio, apellidoSocio, dniSocio, telefonoSocio);
                                socioRepository.insertarSocio(socioNuevo);
                                break;

                            case 2:
                                List<Socios> listaSocios = socioRepository.listarSocios();
                                System.out.println("\nLista de socios:");
                                for (Socios socio : listaSocios) {
                                    System.out.println("ID: " + socio.getId() +
                                            ", Nombre: " + socio.getNombre() +
                                            ", Apellido: " + socio.getApellido() +
                                            ", DNI: " + socio.getDni() +
                                            ", Teléfono: " + socio.getTelefono());
                                }
                                break;

                            case 3:
                                System.out.println("Ingrese DNI del socio a buscar:");
                                String dniBuscar = scanner.nextLine();
                                Socios socioBuscado = socioRepository.buscarPorDNI(dniBuscar);
                                if (socioBuscado != null) {
                                    System.out.println("ID: " + socioBuscado.getId() +
                                            ", Nombre: " + socioBuscado.getNombre() +
                                            ", Apellido: " + socioBuscado.getApellido() +
                                            ", DNI: " + socioBuscado.getDni() +
                                            ", Teléfono: " + socioBuscado.getTelefono());
                                } else {
                                    System.out.println("Socio no encontrado.");
                                }
                                break;

                            case 4:
                                System.out.println("Ingrese ID del socio a actualizar:");
                                long idActualizarSocio = scanner.nextLong();
                                scanner.nextLine();
                                Socios socioActualizar = socioRepository.buscarSocio(idActualizarSocio);
                                if (socioActualizar != null) {
                                    System.out.println("Nombre actual: " + socioActualizar.getNombre());
                                    System.out.println("Ingrese nuevo nombre:");
                                    String nuevoNombreSocio = scanner.nextLine();
                                    System.out.println("Apellido actual: " + socioActualizar.getApellido());
                                    System.out.println("Ingrese nuevo apellido:");
                                    String nuevoApellidoSocio = scanner.nextLine();
                                    System.out.println("DNI actual: " + socioActualizar.getDni());
                                    System.out.println("Ingrese nuevo DNI:");
                                    String nuevoDniSocio = scanner.nextLine();
                                    System.out.println("Teléfono actual: " + socioActualizar.getTelefono());
                                    System.out.println("Ingrese nuevo teléfono:");
                                    int nuevoTelefonoSocio = scanner.nextInt();
                                    scanner.nextLine();

                                    socioActualizar.setNombre(nuevoNombreSocio);
                                    socioActualizar.setApellido(nuevoApellidoSocio);
                                    socioActualizar.setDni(nuevoDniSocio);
                                    socioActualizar.setTelefono(nuevoTelefonoSocio);

                                    socioRepository.actualizarSocio(socioActualizar);
                                } else {
                                    System.out.println("Socio no encontrado para actualizar.");
                                }
                                break;

                            case 5:
                                System.out.println("Ingrese ID del socio a eliminar:");
                                long idEliminarSocio = scanner.nextLong();
                                scanner.nextLine();
                                socioRepository.eliminarSocio(idEliminarSocio);
                                break;

                            case 6:
                                menuSocios = false;
                                break;

                            default:
                                System.out.println("Opción inválida.");
                                break;
                        }
                    }
                    break;

                case 4:
                    boolean menuPrestamos = true;
                    while (menuPrestamos) {
                        System.out.println(" MÓDULO DE PRÉSTAMOS Y DEVOLUCIONES ");
                        System.out.println("1 - Realizar préstamo");
                        System.out.println("2 - Devolver libro");
                        System.out.println("3 - Listar préstamos activos");
                        System.out.println("4 - Listar préstamos de un socio");
                        System.out.println("5 - Volver al menú principal");
                        System.out.println("6 - Listar todos los libros prestados actualmente");

                        int opcionPrestamos = scanner.nextInt();
                        scanner.nextLine();

                        switch (opcionPrestamos) {
                            case 1:
                                System.out.println("Ingrese ISBN del libro a prestar:");
                                String isbnPrestamo = scanner.nextLine();
                                System.out.println("Ingrese ID del socio:");
                                long idSocioPrestamo = scanner.nextLong();
                                scanner.nextLine();
                                System.out.println("Ingrese fecha prevista de devolución (YYYY-MM-DD):");
                                String fechaPrevistaStr = scanner.nextLine();
                                LocalDate fechaPrevista = LocalDate.parse(fechaPrevistaStr);

                                prestamoRepository.realizarPrestamo(isbnPrestamo, idSocioPrestamo, fechaPrevista);
                                break;

                            case 2:
                                System.out.println("Ingrese ID del préstamo a devolver:");
                                int idPrestamoDevolver = scanner.nextInt();
                                scanner.nextLine();
                                prestamoRepository.devolverLibro(idPrestamoDevolver);
                                break;

                            case 3:
                                List<Prestamos> listaPrestamosActivos = prestamoRepository.listarPrestamosActivos();
                                System.out.println("\nPréstamos activos:");
                                for (Prestamos prestamo : listaPrestamosActivos) {
                                    System.out.println("ID: " + prestamo.getId() +
                                            ", Libro: " + prestamo.getLibro().getTitulo() +
                                            ", Socio: " + prestamo.getSocio().getNombre() +
                                            ", Fecha préstamo: " + prestamo.getFechaPrestamo() +
                                            ", Fecha prevista devolución: " + prestamo.getFechaDevolucionPrevista());
                                }
                                break;

                            case 4:
                                System.out.println("Ingrese ID del socio:");
                                long idSocioListar = scanner.nextLong();
                                scanner.nextLine();
                                List<Prestamos> listaPrestamosSocio = prestamoRepository
                                        .listarPrestamosPorSocio(idSocioListar);
                                System.out.println("\nPréstamos del socio:");
                                for (Prestamos prestamo : listaPrestamosSocio) {
                                    System.out.println("ID: " + prestamo.getId() +
                                            ", Libro: " + prestamo.getLibro().getTitulo() +
                                            ", Fecha préstamo: " + prestamo.getFechaPrestamo() +
                                            ", Fecha prevista devolución: " + prestamo.getFechaDevolucionPrevista() +
                                            ", Estado: " + prestamo.getEstado());
                                }
                                break;

                            case 5:
                                menuPrestamos = false;
                                break;
                            case 6:
                                System.out.println("\n--- LIBROS PRESTADOS ACTUALMENTE ---");
                                libroRepository.listarLibrosPrestados(); 
                                break;
                            default:
                                System.out.println("Opción inválida.");
                                break;
                        }
                    }
                    break;

                case 5:
                    menuPrincipal = false;
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida, intente de nuevo.");
                    break;
            }
        }

        scanner.close();
    }
}
