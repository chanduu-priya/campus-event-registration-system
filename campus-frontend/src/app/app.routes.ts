import { Routes } from '@angular/router';
import { LoginComponent } from './components/login/login.component';
import { RegisterComponent } from './components/register/register.component';
import { AdminDashboardComponent } from './components/admin-dashboard/admin-dashboard.component';
import { StudentDashboardComponent } from './components/student-dashboard/student-dashboard.component';
import { EventListComponent } from './components/event-list/event-list.component';
import { MyRegistrationsComponent } from './components/my-registrations/my-registrations.component';

export const routes: Routes = [
  { path: 'login', component: LoginComponent },
  { path: 'register', component: RegisterComponent },
  { path: 'admin', component: AdminDashboardComponent },
  { path: 'student', component: StudentDashboardComponent },
  { path: 'events', component: EventListComponent },
  { path: 'my-registrations', component: MyRegistrationsComponent },
  { path: '', redirectTo: '/login', pathMatch: 'full' }
];
