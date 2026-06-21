import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, Observable } from 'rxjs';
import { tap } from 'rxjs/operators';
import { jwtDecode } from 'jwt-decode';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private apiUrl = 'http://localhost:8080/api/v1/auth';

  public currentUserSubject = new BehaviorSubject<any>(this.getUserFromToken());

  constructor(private http: HttpClient) { }

  public get currentUserValue(): any {
    return this.currentUserSubject.value;
  }

  login(credentials: any): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/login`, credentials).pipe(
      tap(response => {
        if (response && response.token) {
          localStorage.setItem('token', response.token);
          this.currentUserSubject.next(this.getUserFromToken());
        }
      })
    );
  }

  register(user: any): Observable<any> {
    return this.http.post(
      `${this.apiUrl}/register`,
      user,
      {
        responseType: 'text' as 'json'
      }
    );
  }

  logout() {
    localStorage.removeItem('token');
    this.currentUserSubject.next(null);
  }

  getToken(): string | null {
    return localStorage.getItem('token');
  }

  getUserFromToken(): any {
    const token = this.getToken();

    if (token) {
      try {
        return jwtDecode(token);
      } catch (e) {
        return null;
      }
    }

    return null;
  }
}