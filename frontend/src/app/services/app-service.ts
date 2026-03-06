import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { environment } from '../../environments/environment.prod';

@Injectable({
  providedIn: 'root',
})
export class AppService {
  private baseUrl = `${environment.apiUrl}`; // ajuste conforme seu backend

  constructor(private http: HttpClient) {}

}
