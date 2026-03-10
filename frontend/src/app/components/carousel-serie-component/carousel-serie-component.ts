import { Component, ElementRef, EventEmitter, Input, Output, ViewChild } from '@angular/core';
import { Season } from '../../models/season-model';
import { Episode } from '../../models/episode-model';
import { Serie } from '../../models/serie-model';
import { DatePipe, DecimalPipe } from '@angular/common';

@Component({
  selector: 'app-carousel-serie-component',
  standalone: true,
  imports: [DecimalPipe, DatePipe],
  templateUrl: './carousel-serie-component.html',
  styleUrl: './carousel-serie-component.scss',
})
export class CarouselSerieComponent {

  @Input() series: Serie[] = [];
  @Output() selecionarSerie = new EventEmitter<Serie>();
  @Input() seasons!: Season[]; // Verifique se está como @Input()
  @Output() selecionar = new EventEmitter<Episode>();

  @ViewChild('scrollContainer', { static: false })
  scrollContainer!: ElementRef<HTMLDivElement>;

  onSelect(serie: Serie) {
    this.selecionarSerie.emit(serie);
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
}
