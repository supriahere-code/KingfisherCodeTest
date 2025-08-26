import spock.lang.Specification
import com.password.service.PasswordValidation

class PasswordValidationTest extends Specification{

    PasswordValidation validation = new PasswordValidation()

    def "Password Validation process"() {

        given:
        def password = "Welcome@2025"

        when:
         validation.validationProcess(password)

        then:
        noException()
    }
    def "Password validation process with exception #scenario"() {
        given:
        def password = "WELL"

        when:
        def ex = validation.validationProcess(password)

        then:
        ex.message = "Password should have 1 lower case char"
    }





}