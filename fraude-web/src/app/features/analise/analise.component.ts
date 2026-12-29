import { Component } from '@angular/core';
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

  submittedData: {
    amount: number | null;
    city: string;
    time: number | null;
    type: string;
  } | null = null;

  onSubmit(): void {
    this.form.markAllAsTouched();
    if (this.form.invalid) {
      this.submittedData = null;
      return;
    }

    this.submittedData = this.form.getRawValue();
  }

  clearForm(): void {
    this.form.reset();
    this.submittedData = null;
  }
}
