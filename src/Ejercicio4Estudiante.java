public  class Ejercicio4Estudiante {
    public static void main(String[] args) {
        Estudiante alumno1 = new Estudiante("Ismael", 27, 8.5);
        alumno1.mostrarInfo();
        System.out.println("El alumno " + alumno1.getNombre()+ " tiene una edad de " + alumno1.getEdad() + " y su nota es " + alumno1.getNota());

        Estudiante alumno2 = new Estudiante("Zaira", 17, 18);
        alumno2.mostrarInfo();
        System.out.println("El alumno " + alumno2.getNombre()+ " tiene una edad de " + alumno2.getEdad() + " y su nota es " + alumno2.getNota());
    }
}