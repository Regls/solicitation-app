import { Component } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../../../core/auth/auth.service';
import { RegisterRequest } from '../../models/register.model';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [FormsModule, RouterLink],
  templateUrl: './register.component.html',
  styleUrl: './register.component.css'
})
export class RegisterComponent {
  form: RegisterRequest = {
    firstName: '',
    lastName: '',
    username: '',
    password: '',
    email: '',
    oabNumber: ''
  };

  errorMessage = '';
  successMessage = '';
  loading = false;

  constructor(private auth: AuthService, private router: Router) {}

  onSubmit(registerForm: NgForm) {
    if (registerForm.invalid) return;

    this.errorMessage = '';
    this.successMessage = '';
    this.loading = true;

    this.auth.register(this.form).subscribe({
      next: () => {
        this.successMessage = 'Cadastro realizado! Verifique seu email para ativar sua conta.';
        setTimeout(() => this.router.navigate(['/login']), 3000);
      },
      error: (err) => {
        const errorMsg = err?.error?.errorMessage ?? '';
        if (errorMsg.includes('User exists with same')) {
          this.errorMessage = 'Email ou username já cadastrado.';
        } else {
          this.errorMessage = 'Erro ao realizar cadastro. Tente novamente.';
        }
        this.loading = false;
      }
    });
  }
}
