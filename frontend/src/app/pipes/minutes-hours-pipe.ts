import { Pipe, PipeTransform } from "@angular/core";

@Pipe({
  name: 'minutesToHours'
})
export class MinutesToHoursPipe implements PipeTransform {
  transform(minutes: number): string {
    if (!minutes && minutes !== 0) return '';

    const hours = Math.floor(minutes / 60);
    const mins = minutes % 60;

    const parts = [];
    if (hours > 0) parts.push(`${hours}h`);
    if (mins > 0) parts.push(`${mins}min`);

    return parts.join(' ');
  }
}
