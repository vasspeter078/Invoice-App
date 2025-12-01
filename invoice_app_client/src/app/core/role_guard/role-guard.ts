import { CanActivateFn } from '@angular/router';
import { AuthenticationService } from '../authentication_service/authentication-service';
import { inject } from '@angular/core';

export const roleGuard: CanActivateFn = (route, state) => {
  const authService = inject(AuthenticationService);
  const requiredRoles = route.data['roles'] as string[];
  const userRoles = authService.getRoles();
  if (!requiredRoles || requiredRoles.length === 0) {
    return true;
  }
  const hasRole = requiredRoles.some(role => userRoles.includes(role));
  if (hasRole) {
    return true;
  }
  return false;
};
