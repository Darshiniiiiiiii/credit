import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http'; // 1. Check this import
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class TransactionService {
  private apiUrl = 'http://localhost:8080/api/transactions';

  constructor(private http: HttpClient) { } // 2. Check that it says 'private http: HttpClient'

  // 3. Make sure this name is spelled exactly 'createTransaction'
  createTransaction(transaction: any): Observable<any> {
    return this.http.post(this.apiUrl, transaction);
  }
}