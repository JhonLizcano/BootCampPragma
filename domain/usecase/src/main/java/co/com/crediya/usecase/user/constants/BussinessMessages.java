package co.com.crediya.usecase.user.constants;

public class BussinessMessages {

    private BussinessMessages() {}

    /********************** Validation messages **********************/
    public static final String USER_NOT_FOUND = "Usuario no encontrado";
    public static final String USERS_NOT_FOUND = "No hay usuarios para mostrar";
    public static final String USER_ALREADY_EXISTS = "El usuario ya existe";
    public static final String USER_SAME_MAIL = "Ya existe un usuario con este correo";

    public static final String BIRTHDATE_PAST = "La fecha de nacimiento debe ser anterior a la actual";
    public static final String VALID_SALARY = "El salario debe estar entre 0 y 15.000.000";

}
