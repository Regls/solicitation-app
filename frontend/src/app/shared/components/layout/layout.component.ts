import { Component, OnInit } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { SidebarComponent } from '../sidebar/sidebar.component';
import { AuthService } from '../../../core/auth/auth.service';
import { SolicitationService } from '../../../features/solicitation/services/solicitation.service';

@Component({
  selector: 'app-layout',
  standalone: true,
  imports: [RouterOutlet, SidebarComponent],
  templateUrl: './layout.component.html',
  styleUrl: './layout.component.css'
})
export class LayoutComponent implements OnInit {

  sidebarOpen = false;
  oabNumber: string | null = null;

  constructor(private auth: AuthService, private solicitationService: SolicitationService) {}

  ngOnInit() {
    if (this.auth.isAdv()) this.loadOab();
  }

  loadOab() {
    this.solicitationService.findAll().subscribe({
      next: solicitations => {
        const username = this.auth.getUsername();
        const assigned = solicitations
          .map(s => s.assigned)
          .find(a => a != null && a.startsWith(username + ' : '));
        if (assigned) this.oabNumber = assigned.split(' : ')[1];
      }
    });
  }
}
