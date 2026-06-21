import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { EventService } from '../../services/event.service';

@Component({
  selector: 'app-admin-dashboard',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './admin-dashboard.component.html'
})
export class AdminDashboardComponent implements OnInit {

  events: any[] = [];

  newEvent = {
    title: '',
    description: '',
    date: '',
    location: '',
    category: '',
    capacity: 0,
    status: 'UPCOMING'
  };

  message = '';

  constructor(private eventService: EventService) {}

  ngOnInit() {
    this.loadEvents();
  }

  loadEvents() {
    this.eventService.getAllEvents().subscribe({
      next: (data) => {
        this.events = data;
      },
      error: (err) => {
        console.log(err);
      }
    });
  }

  createEvent() {

    const eventData = {
      ...this.newEvent,
      date: this.newEvent.date + 'T00:00:00'
    };

    console.log("Sending Event Data:", eventData);

    this.eventService.createEvent(eventData).subscribe({

      next: () => {

        this.message = 'Event created successfully';

        this.newEvent = {
          title: '',
          description: '',
          date: '',
          location: '',
          category: '',
          capacity: 0,
          status: 'UPCOMING'
        };

        this.loadEvents();
      },

      error: (err) => {

        console.log("FULL ERROR:", err);

        if (err.error) {
          console.log("ERROR BODY:", err.error);
        }

        this.message = 'Failed to create event';
      }

    });
  }

  deleteEvent(id: number) {

    this.eventService.deleteEvent(id).subscribe({

      next: () => {
        this.message = 'Event deleted';
        this.loadEvents();
      },

      error: (err) => {
        console.log(err);
        this.message = 'Failed to delete event';
      }

    });
  }
}