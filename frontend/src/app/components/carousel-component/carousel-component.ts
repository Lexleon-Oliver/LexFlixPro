import { Component, ElementRef, EventEmitter, Input, Output, ViewChild } from '@angular/core';
import { PosterFilme } from '../../models/poster-filme-model';
import { CommonModule } from '@angular/common';


@Component({
  selector: 'app-carousel-component',
  standalone: true,
  imports: [CommonModule,
  ],
  templateUrl: './carousel-component.html',
  styleUrl: './carousel-component.scss',
})
export class CarouselComponent {

  @Input() titulo!: string;
  @Input() posters!: PosterFilme[];
  @Output() selecionar = new EventEmitter<number>();
  @ViewChild('scrollContainer', { static: false })
  scrollContainer!: ElementRef<HTMLDivElement>;
  @Output() carregarMais = new EventEmitter<void>();
  private lastEmit = 0;

  ngAfterViewInit() {
    const el = this.scrollContainer.nativeElement;

    el.addEventListener('scroll', () => {

      const now = Date.now();
      if (now - this.lastEmit < 500) return;

      const nearEnd =
        el.scrollLeft + el.clientWidth >= el.scrollWidth - 200;

      if (nearEnd) {
        this.lastEmit = now;
        this.carregarMais.emit();
      }
    });
  }

  onSelect(id: number) {
    this.selecionar.emit(id);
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
