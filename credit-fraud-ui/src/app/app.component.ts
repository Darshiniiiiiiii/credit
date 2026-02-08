import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms'; // Required for the form
import { CommonModule } from '@angular/common'; // Required for *ngIf
import { TransactionService } from './transaction.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule], // Import these so Angular understands the form
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {
  // This object holds the data from your form
  transactionData = {
    cardNumber: '',
    amount: 0,
    merchant: ''
  };

  result: any = null; // To store the response from Spring Boot

  constructor(private transactionService: TransactionService) {}

  onSubmit() {
    this.transactionService.createTransaction(this.transactionData).subscribe({
      // 1. Add ': any' here
      next: (response: any) => { 
        this.result = response;
        console.log('Success:', response);
      },
      // 2. Add ': any' here
      error: (err: any) => { 
        console.error('Error occurred:', err);
        alert('Check if your Spring Boot server is running on port 8080!');
      }
    });
}
}