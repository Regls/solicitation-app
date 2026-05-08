import { Component, Input, Output, EventEmitter } from '@angular/core';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { AuthService } from '../../../core/auth/auth.service';

@Component({
  selector: 'app-sidebar',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './sidebar.component.html',
  styleUrl: './sidebar.component.css'
})
export class SidebarComponent {

  @Input() open = false;
  @Input() oabNumber: string | null = null;
  @Output() close = new EventEmitter<void>();

  username = '';
  isAdv = false;

  constructor(private auth: AuthService, private router: Router) {
    this.username = this.auth.getUsername();
    this.isAdv = this.auth.isAdv();
  }

  get welcomeMessage(): string {
    return `Bem-vindo, ${this.username}!`;
  }

  get oabLine(): string | null {
    return this.isAdv && this.oabNumber ? `OAB: ${this.oabNumber}` : null;
  }

  navigate(path: string) {
    this.router.navigate([path]);
    this.close.emit();
  }

  logout() {
    this.auth.logout();
    this.close.emit();
  }
}
