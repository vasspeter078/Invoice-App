import { Component } from '@angular/core';
import { UserService } from '../../core/user_service/user-service';
import { UserDto } from '../../core/dto/user-dto';
import { FormBuilder, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-administration',
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './administration.html',
  styleUrl: './administration.css'
})
export class Administration {

  changeRoleOnUserForm: FormGroup;

  users: UserDto[] = [];

  constructor(private userService: UserService, private formBuilder: FormBuilder) {
      this.changeRoleOnUserForm = this.formBuilder.group({
        USER: [false],
        ACCOUNTANT: [false],
        ADMIN: [false]
    });
  }

  ngOnInit() {
    this.userService.getUsers().subscribe(data => {
      this.users = data;
    });
  }

  deleteUser(id: number) {
    this.userService.deleteUser(id).subscribe({
      next: () => {
        location.reload();
      }
    });
  }

  onSubmit(id: number) {
    if (this.changeRoleOnUserForm.valid) {
      const formValue = this.changeRoleOnUserForm.value;
      const roles = Object.entries(formValue)
        .filter(([_, checked]) => checked)
        .map(([role]) => role);
      this.userService.changeRoleOnUser(id, roles).subscribe({
        next: () => {
          location.reload();
        }
      });
    }
  }

}
