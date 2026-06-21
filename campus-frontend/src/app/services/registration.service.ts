import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class RegistrationService {
  private apiUrl = 'http://localhost:8080/api/v1/registrations';

  constructor(private http: HttpClient) { }

  registerForEvent(eventId: number): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/${eventId}`, {});
  }

  cancelRegistration(registrationId: number): Observable<any> {
    return this.http.delete(`${this.apiUrl}/${registrationId}`, { responseType: 'text' });
  }

  getMyRegistrations(): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/my`);
  }

  getParticipants(eventId: number): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/event/${eventId}`);
  }
}
