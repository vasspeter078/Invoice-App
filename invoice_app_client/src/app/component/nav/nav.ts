import { Component } from '@angular/core';
import { AuthenticationService } from '../../core/authentication_service/authentication-service';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-nav',
  imports: [ RouterLink ],
  templateUrl: './nav.html',
  styleUrl: './nav.css'
})
export class Nav {

  constructor(private authService: AuthenticationService) {}

  isUser(): boolean {
    return this.authService.isUser();
  }

  isAccountant(): boolean {
    return this.authService.isAccountant();
  }

  isAdmin(): boolean {
    return this.authService.isAdmin();
  }

  logout(): void {
    this.authService.logout();
  }

}
