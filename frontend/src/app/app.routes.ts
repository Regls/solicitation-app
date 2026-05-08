import { Routes } from '@angular/router';
import { LoginComponent } from './features/auth/pages/login/login.component';
import { RegisterComponent } from './features/auth/pages/register/register.component';
import { ConfirmEmailComponent } from './features/auth/pages/confirm-email/confirm-email.component';
import { SolicitationListComponent } from './features/solicitation/pages/solicitation-list/solicitation-list.component';
import { CreateSolicitationComponent } from './features/solicitation/pages/create-solicitation/create-solicitation.component';
import { SolicitationChatComponent } from './features/solicitation/pages/solicitation-chat/solicitation-chat.component';
import { LayoutComponent } from './shared/components/layout/layout.component';
import { authGuard } from './core/auth/auth.guard';

export const routes: Routes = [
  { path: 'login', component: LoginComponent },
  { path: 'register', component: RegisterComponent },
  { path: 'confirm-email', component: ConfirmEmailComponent },
  {
    path: '',
    component: LayoutComponent,
    canActivate: [authGuard],
    children: [
      { path: 'solicitations', component: SolicitationListComponent },
      { path: 'solicitations/:id/chat', component: SolicitationChatComponent },
      { path: 'create-solicitation', component: CreateSolicitationComponent },
      { path: '', redirectTo: 'solicitations', pathMatch: 'full' }
    ]
  }
];