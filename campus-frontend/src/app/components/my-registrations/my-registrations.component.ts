import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RegistrationService } from '../../services/registration.service';
import { EventService } from '../../services/event.service';

@Component({
  selector: 'app-my-registrations',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './my-registrations.component.html'
})
export class MyRegistrationsComponent implements OnInit {
  registrations: any[] = [];
  eventsMap = new Map<number, any>();
  message = '';

  constructor(
    private regService: RegistrationService,
    private eventService: EventService
  ) {}

  ngOnInit(): void {
    this.loadRegistrations();
  }

  loadRegistrations() {
    this.regService.getMyRegistrations().subscribe(data => {
      this.registrations = data;
      this.registrations.forEach(r => {
        if (!this.eventsMap.has(r.eventId)) {
          this.eventService.getEventById(r.eventId).subscribe(e => {
            this.eventsMap.set(r.eventId, e);
          });
        }
      });
    });
  }

  cancel(id: number) {
    this.regService.cancelRegistration(id).subscribe({
      next: () => {
        this.message = 'Registration cancelled successfully.';
        this.loadRegistrations();
      },
      error: err => {
        this.message = 'Failed to cancel registration.';
      }
    });
  }
}
