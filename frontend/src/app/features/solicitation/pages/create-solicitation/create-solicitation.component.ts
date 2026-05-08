import { Component } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { SolicitationService } from '../../services/solicitation.service';
import { SolicitationRequest } from '../../models/solicitation.model';

@Component({
  selector: 'app-create-solicitation',
  standalone: true,
  imports: [FormsModule, RouterLink],
  templateUrl: './create-solicitation.component.html',
  styleUrl: './create-solicitation.component.css'
})
export class CreateSolicitationComponent {

  form: SolicitationRequest = {
    title: '',
    description: ''
  };

  errorMessage = '';
  loading = false;

  constructor(
    private solicitationService: SolicitationService,
    private router: Router
  ) {}

  onSubmit(createForm: NgForm) {
    if (createForm.invalid) return;

    this.errorMessage = '';
    this.loading = true;

    this.solicitationService.create(this.form).subscribe({
      next: () => this.router.navigate(['/solicitations']),
      error: () => {
        this.errorMessage = 'Erro ao criar solicitação. Tente novamente.';
        this.loading = false;
      }
    });
  }
}
