import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { EventService } from '../../services/event.service';
import { RegistrationService } from '../../services/registration.service';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-event-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './event-list.component.html'
})
export class EventListComponent implements OnInit {
  events: any[] = [];
  role = '';
  message = '';

  constructor(
    private eventService: EventService, 
    private registrationService: RegistrationService,
    private authService: AuthService
  ) {}

  ngOnInit(): void {
    const user = this.authService.getUserFromToken();
    if(user) this.role = user.role;
    this.loadEvents();
  }

  loadEvents() {
    this.eventService.getAllEvents().subscribe(data => {
      this.events = data;
    });
  }

  register(eventId: number) {
    this.registrationService.registerForEvent(eventId).subscribe({
      next: () => {
        this.message = 'Successfully registered!';
        // Refresh to maybe update capacity if needed
      },
      error: err => {
        this.message = err.error || 'Failed to register';
      }
    });
  }
}
