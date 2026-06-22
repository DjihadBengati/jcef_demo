import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';

@Component({
  selector: 'app-root',
  imports: [],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  message = 'Loading...';

  constructor(private readonly http: HttpClient) {
    this.http.get<{ message: string }>('/api/hello').subscribe({
      next: ({ message }) => {
        this.message = message;
      },
      error: () => {
        this.message = 'Backend is unreachable. Is Spring Boot running on :8080?';
      }
    });
  }
}
