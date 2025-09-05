package co.com.crediya.api.constants;

public final class ValidationMessages {

    private ValidationMessages() {}

    /********************** Validation messages **********************/
    public static final String IDENTIFICATION_REQUIRED = "La identificación no puede ser nula";
    public static final String IDENTIFICATION_NUMBERS = "La identificación debe contener solo números";

    public static final String NAME_REQUIRED = "El nombre no puede ser nulo o vacío";
    public static final String NAME_INVALID = "El nombre solo puede contener letras o espacios";

    public static final String LASTNAME_REQUIRED = "El apellido no puede ser nulo o vacío";
    public static final String LASTNAME_INVALID = "El apellido solo puede contener letras o espacios";

    public static final String DEFAULT_DATE = "Fecha inválida";
    public static final String DEFAULT_FIELD_NAME = "La fecha";
    public static final String VALID_DATE = "La %s solo puede contener números con formato dd/MM/yyyy";
    public static final String VALID_DATE_FORMAT = "La %s debe tener un formato válido dd/MM/yyyy";

    public static final String ADDRESS_MAX = "La dirección puede tener máximo 200 caracteres";

    public static final String PHONE_NUMBERS = "El teléfono solo puede contener números";

    public static final String MAIL_REQUIRED = "El e-mail no puede ser nulo o vacío";
    public static final String MAIL_INVALID = "El e-mail debe tener un formato válido";

    public static final String SALARY_REQUIRED = "El salario no puede ser nulo o vacío";

    /********************** Validation regular expressions **********************/
    public static final String ONLY_NUMBERS = "^[0-9]+$";
    public static final String ONLY_LETTERS_N_SPACES = "^[A-Za-zÀ-ÖØ-öø-ÿ\\s]+$";
    public static final String DATE_FORMAT = "^\\d{2}/\\d{2}/\\d{4}$";
    public static final String EMAIL_FORMAT = ".+@.+\\..+";

    public static final String BIRTHDATE_FIELD_NAME = "Fecha de nacimiento";

    public static final String INTERNAL_SERVER_ERROR = "Error interno del servidor";
    public static final String SERVER_WEB_INPUT_ERROR = "La petición contiene campos no reconocidos";

}
