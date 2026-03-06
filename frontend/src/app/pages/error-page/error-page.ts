import { Component } from '@angular/core';
import { NavBarMainComponent } from '../../components/nav-bar-main-component/nav-bar-main-component';

@Component({
  selector: 'app-error-page',
  standalone: true,
  imports: [NavBarMainComponent],
  templateUrl: './error-page.html',
  styleUrl: './error-page.scss',
})
export class ErrorPage {

}
