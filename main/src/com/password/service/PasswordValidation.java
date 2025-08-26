public class PasswordValidation {

private final String password = "Welcome@2025";


public void validationProcess(final String password) {

    List<Integer> validationError = validation(password);
    if (!validationError.contains(4) && validationError.size()<=2) {
        System.out.println("Password is OK")
    }
    else if (validationError.contains(4)) {
        System.out.println("Password never ok");
    }
    else {
        if (validationError.contains(1) {
            throws new Exception("Password should have more than 8 chars")
        }
       else if (validationError.contains(2) {
            throws new Exception("Password must required");
        }
       else if (validationError.contains(3) {
            throws new Exception("Password should have 1 uppercase char");
       }
       else if (validationError.contains(4) {
            throws new Exception("Password should have 1 lowercase char");
       }
       else if (validationError.contains(5) {
            throws new Exception("Password should have 1 digit");
       }
    }
}

private List<Integer> validation(final String password) {

List<Integer> validationError = new ArrayList<>();
    if (password.length <= 8) {
        validationError.add(1);
    }
    if (ObjectUtils.isEmpty(password)) {
        validationError.add(2);
    }
    if (!checkUpperCase(password)) {
        validationError.add(3);
    }
    if (!checkLowerCase(password)) {
        validationError.add(4);
    }
    if (!checkDigit(password)) {
        validationError.add(5);
    }
    return validationError;
}


private boolean checkUpperCase(final String password) {
    for (Char ch : password.toCharArray()) {
            if(Character.isUpperCase(ch)) {
                return true;
            }
    }
    return false;
}

private boolean checkLowerCase(final String password) {
    for(Char ch : password.toCharArray()) {
        if(Character.isLowerCase(ch) {
            return true;
         }
    }
    return false;
}
private boolean checkDigit( final String password) {
    for(Char ch : password.toCharArray()) {
        if(Character.isDigit(ch) {
            return true;
        }
    }
    return false;
}
}