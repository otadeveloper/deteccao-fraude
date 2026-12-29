import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AnaliseComponent } from './analise.component';

describe('AnaliseComponent', () => {
  let component: AnaliseComponent;
  let fixture: ComponentFixture<AnaliseComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AnaliseComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(AnaliseComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should render all four reactive form fields', () => {
    fixture.detectChanges();

    const form = fixture.nativeElement.querySelector('form');
    expect(form.querySelector('[formControlName="amount"]')).not.toBeNull();
    expect(form.querySelector('[formControlName="city"]')).not.toBeNull();
    expect(form.querySelector('[formControlName="time"]')).not.toBeNull();
    expect(form.querySelector('[formControlName="type"]')).not.toBeNull();
  });

  it('should require all fields before showing submitted data', () => {
    component.onSubmit();

    expect(component.form.invalid).toBe(true);
    expect(component.form.controls.amount.touched).toBe(true);
    expect(component.submittedData).toBeNull();
  });

  it('should accept only positive values', () => {
    component.form.controls.amount.setValue(0);
    expect(component.form.controls.amount.hasError('positive')).toBe(true);

    component.form.controls.amount.setValue(-0.01);
    expect(component.form.controls.amount.hasError('positive')).toBe(true);

    component.form.controls.amount.setValue(0.01);
    expect(component.form.controls.amount.valid).toBe(true);
  });

  it('should accept only integer hours from 0 through 23', () => {
    component.form.controls.time.setValue(0);
    expect(component.form.controls.time.valid).toBe(true);

    component.form.controls.time.setValue(23);
    expect(component.form.controls.time.valid).toBe(true);

    component.form.controls.time.setValue(24);
    expect(component.form.controls.time.hasError('max')).toBe(true);

    component.form.controls.time.setValue(12.5);
    expect(component.form.controls.time.hasError('pattern')).toBe(true);
  });

  it('should save the values after a valid submission', () => {
    component.form.setValue({
      amount: 125.5,
      city: 'São Paulo',
      time: 14,
      type: 'PIX',
    });

    component.onSubmit();

    expect(component.submittedData).toEqual({
      amount: 125.5,
      city: 'São Paulo',
      time: 14,
      type: 'PIX',
    });
  });
});
