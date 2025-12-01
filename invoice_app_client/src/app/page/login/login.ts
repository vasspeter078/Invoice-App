import { Component } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthenticationService } from '../../core/authentication_service/authentication-service';
import { Router, RouterLink } from '@angular/router';
import { RecaptchaFormsModule, RecaptchaModule } from 'ng-recaptcha';

@Component({
  selector: 'app-login',
  imports: [ ReactiveFormsModule, RecaptchaModule, RecaptchaFormsModule, RouterLink],
  templateUrl: './login.html',
  styleUrl: './login.css'
})
export class Login {
  loginForm: FormGroup;

  captchaRequired = false;

  siteKey = '6Le8ktArAAAAAOgsohLIvXBBVr4j91NyX5cgSNzs';

  constructor(private formBuilder: FormBuilder, private authService: AuthenticationService, private router: Router) {
    this.loginForm = this.formBuilder.group({
      username: ['', Validators.required],
      password: ['', Validators.required],
      captchaToken: ['']
    });
  }

  onCaptchaResolved(token: string | null): void {
    this.loginForm.patchValue({ captchaToken: token });
  }

  onSubmit() {
    if (this.loginForm.valid) {
        this.authService.login(this.loginForm.value.username, this.loginForm.value.password, this.loginForm.value.captchaToken).subscribe({
          next: (data) => {
            this.router.navigate(['/home', data.id]);
          },
          error: (err) => {this.captchaRequired = err.error.captchaRequired;}
    });
    }
  }
}
