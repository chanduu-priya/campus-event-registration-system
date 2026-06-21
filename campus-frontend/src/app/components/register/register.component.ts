import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './register.component.html'
})
export class RegisterComponent {
  user = { username: '', password: '', email: '', role: 'STUDENT' };
  message = '';
  error = '';

  constructor(private authService: AuthService, private router: Router) {}

  onSubmit() {
    this.authService.register(this.user).subscribe({
      next: res => {
        this.message = 'Registration successful! Please login.';
        this.error = '';
        setTimeout(() => this.router.navigate(['/login']), 2000);
      },
      error: err => {
  console.log('FULL ERROR:', err);
  console.log('ERROR BODY:', err.error);

  this.error = JSON.stringify(err.error || err);
  this.message = '';
}
    });
  }
}
