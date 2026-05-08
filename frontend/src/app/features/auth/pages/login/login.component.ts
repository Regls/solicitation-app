import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink, ActivatedRoute } from '@angular/router';
import { AuthService } from '../../../../core/auth/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule, RouterLink],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
  username = '';
  password = '';
  errorMessage = '';
  successMessage = '';

  constructor(private auth: AuthService, private router: Router, private route: ActivatedRoute) {
    this.route.queryParams.subscribe(params => {
      if (params['email_verified'] === 'true') {
        this.successMessage = 'Email verificado com sucesso! Faça login para continuar.';
      }
    });
  }

  onSubmit() {
    this.errorMessage = '';
    this.auth.login(this.username, this.password).subscribe({
      next: () => this.router.navigate(['/solicitations']),
      error: (err) => {
        const errorDesc = err?.error?.error_description ?? '';
        if (errorDesc.includes('Account is not fully set up')) {
          this.errorMessage = 'Verifique seu email antes de fazer login.';
        } else {
          this.errorMessage = 'Usuário ou senha inválidos.';
        }
      }
    });
  }
}
