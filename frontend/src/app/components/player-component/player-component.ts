import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { environment } from '../../../environments/environment.prod';

@Component({
  selector: 'app-player-component',
  imports: [CommonModule],
  templateUrl: './player-component.html',
  styleUrl: './player-component.scss',
})
export class PlayerComponent implements OnInit {

  movieId!: number;
  videoUrl!: string;

  constructor(private route: ActivatedRoute) {}

  ngOnInit() {
    this.movieId = Number(this.route.snapshot.paramMap.get('id'));
    this.videoUrl = `${environment.apiUrl}/movies/${this.movieId}/stream`;
  }
}

