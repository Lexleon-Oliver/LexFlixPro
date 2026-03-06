import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

@Component({
  selector: 'app-nav-bar-main-component',
  standalone: true,
  imports: [
    FormsModule,
    CommonModule
  ],
  templateUrl: './nav-bar-main-component.html',
  styleUrl: './nav-bar-main-component.scss',
})
export class NavBarMainComponent {

  showSearch: boolean = false;
  navbarOpen: boolean = false;
  searchTerm = '';


  constructor(
    private router: Router,
  ) {
    this.allowSearch();
  }

  toggleNavbar() {
    this.navbarOpen = !this.navbarOpen;
  }

  redirectTo(menuItem: string) {
      this.router.navigate([menuItem]);
  }

  allowSearch() {
    if (this.router.url === '/filmes') {
      this.showSearch = true;
    }else {
      this.showSearch = false;
    }
  }

  performSearch() {

    const term = this.searchTerm.trim();
    if (!term) return;
     this.router.navigate(['/filmes/pesquisa', term]);
  }

}
