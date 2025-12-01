import { Component } from '@angular/core';
import { UserDto } from '../../core/dto/user-dto';
import { UserService } from '../../core/user_service/user-service';
import { ActivatedRoute } from '@angular/router';
import { RoleDto } from '../../core/dto/role-dto';
import { DatePipe } from '@angular/common';

@Component({
  selector: 'app-home',
  imports: [DatePipe],
  templateUrl: './home.html',
  styleUrl: './home.css'
})
export class Home {

  user: UserDto | null = null;

  constructor(private userService: UserService, private route: ActivatedRoute) {}

  ngOnInit() {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.userService.getUser(id).subscribe({
      next: (data) => this.user = data
    });
  }

}
