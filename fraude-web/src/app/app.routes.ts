import { Routes } from '@angular/router';

export const routes: Routes = [
    {
        path: 'analise',
        loadComponent: () => import('./features/analise/analise.component').then(m => m.AnaliseComponent)
    }
];
