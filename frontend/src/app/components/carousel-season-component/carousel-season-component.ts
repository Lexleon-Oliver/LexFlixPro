import { Component, ElementRef, EventEmitter, Input, Output, ViewChild } from '@angular/core';
import { Episode } from '../../models/episode-model';
import { Season } from '../../models/season-model';
import { DatePipe, DecimalPipe } from '@angular/common';

@Component({
  selector: 'app-carousel-season-component',
  standalone: true,
  imports: [
    DatePipe,
    DecimalPipe
  ],
  templateUrl: './carousel-season-component.html',
  styleUrl: './carousel-season-component.scss',
})
export class CarouselSeasonComponent {

  @Input() seasons!: Season[];
  @Output() selecionar = new EventEmitter<Episode>();

  @ViewChild('scrollContainer', { static: false })
  scrollContainer!: ElementRef<HTMLDivElement>;

  onSelect(episode: Episode) {
    this.selecionar.emit(episode);
  }
  scrollLeft() {
    this.scrollContainer.nativeElement.scrollBy({
      left: -600,
      behavior: 'smooth'
    });
  }
  scrollRight() {
    this.scrollContainer.nativeElement.scrollBy({
      left: 600,
      behavior: 'smooth'
    });
  }

   votePercent(vote: number): number {
    return vote
      ? Math.round(vote * 10)
      : 0;
  }
}
