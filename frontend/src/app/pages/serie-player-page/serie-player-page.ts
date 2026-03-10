
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { environment } from '../../../environments/environment.prod';

@Component({
  selector: 'app-serie-player-page',
  imports: [],
  templateUrl: './serie-player-page.html',
  styleUrl: './serie-player-page.scss',
})
export class SeriePlayerPage implements OnInit {
  private baseUrl = `${environment.apiUrl}/series`;
  streamUrl?: string;

  constructor(private route: ActivatedRoute) {}

  ngOnInit() {
    const id = this.route.snapshot.paramMap.get('id');

    this.streamUrl = `${this.baseUrl}/episodes/${id}/stream`;
  }
}
