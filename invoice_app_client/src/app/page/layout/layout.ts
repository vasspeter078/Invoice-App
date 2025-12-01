import { Component } from '@angular/core';
import { AuthenticationService } from '../../core/authentication_service/authentication-service';
import { RouterLink, RouterOutlet } from '@angular/router';
import { Nav } from '../../component/nav/nav';

@Component({
  selector: 'app-layout',
  imports: [RouterOutlet, Nav, RouterLink],
  templateUrl: './layout.html',
  styleUrl: './layout.css'
})
export class Layout {

  constructor(public authService: AuthenticationService) {}

}
