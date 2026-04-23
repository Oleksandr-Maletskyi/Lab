package Service;

import Domain.Account;
import Domain.Role;

public class SecurityManager {
    public static boolean hasAccess(Class<?> serviceClass, Account currentUser) {

        if (serviceClass.isAnnotationPresent(ServiceAccess.class)) {

            Role requiredRole = serviceClass.getAnnotation(ServiceAccess.class).value();
            Role userRole = currentUser.getRole();

            if (userRole == Role.ADMIN) return true;
            if (userRole == Role.MANAGER && (requiredRole == Role.MANAGER || requiredRole == Role.USER)) return true;
            if (userRole == Role.USER && requiredRole == Role.USER) return true;

            return false;
        }
        return true;
    }
}
