
/**
 * FIX_ME: класс должен быть final, если не предполагается наследование.
 * public class Name {
 */
public final class Name {
    private String surname;
    private String personalName;
    private String patronymic;

    /**
     * FIX_ME: геттеры не должны использовать this, если нет конфликта имён. Исправим скобки
     * public String getSurname() { return this.surname; }
     */
    public String getSurname() {
        return surname;
    }

    /**
     * FIX_ME: аналогично getSurname().
     * public String getPersonalName() { return this.personalName; }
     */
    public String getPersonalName() {
        return personalName;
    }

    /**
     * FIX_ME: аналогично getSurname().
     * public String getPatronymic() { return this.patronymic; }
     */
    public String getPatronymic() {
        return patronymic;
    }

    /**
     * FIX_ME: аналогично setSurname().
     * public void setPersonalName(String personalName) { this.personalName = personalName; }
     */
    public void setPersonalName(String personalName) {
        this.personalName = personalName;
    }

    /**
     * FIX_ME: аналогично setSurname().
     * public void setPatronymic(String patronymic) { this.patronymic = patronymic; }
     */
    public void setPatronymic(String patronymic) {
        this.patronymic = patronymic;
    }

    public Name(String surname, String personalName, String patronymic) {
        this.surname = surname;
        this.personalName = personalName;
        this.patronymic = patronymic;
    }

    /**
     * FIX_ME: вызов конструктора с (String)null — допустимо, но выглядит неаккуратно.
     * public Name(String surname, String personalName) {
     *     this(surname, personalName, (String)null);
     * }
     */
    public Name(String surname, String personalName) {
        this(surname, personalName, null);
    }

    /**
     * FIX_ME: аналогично предыдущему конструктору.
     * public Name(String personalName) {
     *     this((String)null, personalName, (String)null);
     * }
     */
    public Name(String personalName) {
        this(null, personalName, null);
    }

    /**
     * FIX_ME: отсутствует @Override.
     * FIX_ME: использование this в toString() без необходимости.
     * public String toString() {
     *     StringBuilder result = new StringBuilder();
     *     if (this.surname != null && !this.surname.isEmpty()) {
     *         result.append(this.surname);
     *     }
     *     ...
     * }
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        if (surname != null && !surname.isEmpty()) {
            result.append(surname);
        }

        if (personalName != null && !personalName.isEmpty()) {
            if (result.length() > 0) {
                result.append(" ");
            }
            result.append(personalName);
        }

        if (patronymic != null && !patronymic.isEmpty()) {
            if (result.length() > 0) {
                result.append(" ");
            }
            result.append(patronymic);
        }

        return result.toString();
    }
}
