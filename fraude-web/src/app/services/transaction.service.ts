import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Transaction } from '../interfaces/transaction';
import { AnalysisResult } from '../interfaces/analysisResult';

@Injectable({
  providedIn: 'root',
})
export class TransactionService {
  private readonly http = inject(HttpClient);
  private readonly apiUrl = 'http://localhost:8080/transaction';

  analyzeTransaction(transaction: Transaction) {
    return this.http.post<AnalysisResult>(this.apiUrl, transaction);
  }
}