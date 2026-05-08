import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';
import { AuthService } from '../../../../core/auth/auth.service';
import { SolicitationService } from '../../services/solicitation.service';
import { SolicitationResponse } from '../../models/solicitation.model';

@Component({
  selector: 'app-solicitation-list',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './solicitation-list.component.html',
  styleUrl: './solicitation-list.component.css'
})
export class SolicitationListComponent implements OnInit {

  username = '';
  email = '';
  isAdmin = false;
  isAdv = false;
  solicitations: SolicitationResponse[] = [];

  constructor(
    private auth: AuthService,
    private solicitationService: SolicitationService,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit() {
    this.username = this.auth.getUsername();
    this.email = this.auth.getEmail();
    this.isAdmin = this.auth.isAdmin();
    this.isAdv = this.auth.isAdv();
    this.loadSolicitations();
  }

  loadSolicitations() {
    const request$ = this.isAdmin || this.isAdv
      ? this.solicitationService.findAll()
      : this.solicitationService.findMine();

    request$.subscribe({
      next: data => {
        this.solicitations = [...data];
        this.cdr.detectChanges();
      },
      error: () => this.auth.logout()
    });
  }

  isParticipant(s: SolicitationResponse): boolean {
    const isApplicant = s.applicant === this.email;
    const isAssigned = s.assigned !== null && s.assigned.split(' : ')[0] === this.username;
    return isApplicant || isAssigned;
  }

  openChat(s: SolicitationResponse) {
    this.router.navigate(['/solicitations', s.id, 'chat']);
  }

  assignToMe(s: SolicitationResponse) {
    this.solicitationService.assign(s.id).subscribe({
      next: () => this.loadSolicitations(),
      error: () => {}
    });
  }

  nextStep(s: SolicitationResponse) {
    const request$ = s.status === 'OPEN'
      ? this.solicitationService.analyze(s.id)
      : this.solicitationService.done(s.id);

    request$.subscribe({
      next: () => this.loadSolicitations(),
      error: () => {}
    });
  }

  get open() { return this.solicitations.filter(s => s.status === 'OPEN'); }
  get inAnalysis() {
    if (this.isAdv) return this.solicitations.filter(s => s.status === 'IN_ANALYSIS' && this.isParticipant(s));
    return this.solicitations.filter(s => s.status === 'IN_ANALYSIS');
  }
  get done() { return this.solicitations.filter(s => s.status === 'DONE'); }

  logout() {
    this.auth.logout();
  }
}
