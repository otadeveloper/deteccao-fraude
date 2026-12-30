import { Component, inject, signal } from '@angular/core';
import {
  AbstractControl,
  FormControl,
  FormGroup,
  ReactiveFormsModule,
  ValidationErrors,
  Validators,
} from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { TransactionService } from '../../services/transaction.service';
import { Transaction } from '../../interfaces/transaction';
import { AnalysisResult } from '../../interfaces/analysisResult';

function positiveValueValidator(control: AbstractControl): ValidationErrors | null {
  const value = control.value;
  return value == null || (typeof value === 'number' && value > 0)
    ? null
    : { positive: true };
}

@Component({
  selector: 'app-analise',
  imports: [
    ReactiveFormsModule,
    MatButtonModule,
    MatCardModule,
    MatFormFieldModule,
    MatInputModule,
    MatSelectModule,
  ],
  standalone: true,
  templateUrl: './analise.component.html',
  styleUrl: './analise.component.scss',
})
export class AnaliseComponent {
  readonly result = signal<AnalysisResult | null>(null);
  readonly transactionService = inject(TransactionService);

  readonly form = new FormGroup({
    amount: new FormControl<number | null>(null, [
      Validators.required,
      positiveValueValidator,
    ]),
    city: new FormControl('', {
      nonNullable: true,
      validators: [Validators.required],
    }),
    time: new FormControl<number | null>(null, [
      Validators.required,
      Validators.min(0),
      Validators.max(23),
      Validators.pattern(/^\d+$/),
    ]),
    type: new FormControl('', {
      nonNullable: true,
      validators: [Validators.required],
    }),
  });

  submittedData: Transaction | null = null;

  onSubmit(): void {
    this.form.markAllAsTouched();
    if (this.form.invalid) {
      this.submittedData = null;
      return;
    }

    const formData = this.form.getRawValue();
    if (formData.amount === null || formData.time === null) {
      return;
    }

    const transaction: Transaction = {
      ...formData,
      amount: formData.amount,
      time: formData.time,
    };
    this.submittedData = transaction;
    this.transactionService.analyzeTransaction(transaction)
    .subscribe({
      next: (response) => {
        console.log('Transaction analyzed successfully:', response);
        this.result.set(response);
      },
      error: (error) => {
        console.error('Error analyzing transaction:', error);
      }
    });
  }

  clearForm(): void {
    this.form.reset();
    this.submittedData = null;
    this.result.set(null);
  }
}
