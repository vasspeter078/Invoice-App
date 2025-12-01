import { Routes } from '@angular/router';
import { Home } from './page/home/home';
import { Register } from './page/register/register';
import { Login } from './page/login/login';
import { Administration } from './page/administration/administration';
import { Invoices } from './page/invoices/invoices';
import { Invoice } from './page/invoice/invoice';
import { CreateInvoice } from './page/create-invoice/create-invoice';
import { roleGuard } from './core/role_guard/role-guard';

export const routes: Routes = [
    { path: 'login', component: Login },
    { path: 'register', component: Register },
    { path: 'home/:id', component: Home, canActivate: [roleGuard], data: { roles: ["USER", "ACCOUNTANT", "ADMIN"]} },
    { path: 'administration', component: Administration, canActivate: [roleGuard], data: { roles: ["ADMIN"]} },
    { path: 'invoices', component: Invoices, canActivate: [roleGuard], data: { roles: ["USER", "ACCOUNTANT", "ADMIN"]} },
    { path: 'invoice/:id', component: Invoice, canActivate: [roleGuard], data: { roles: ["USER", "ACCOUNTANT", "ADMIN"]} },
    { path: 'create-invoice', component: CreateInvoice, canActivate: [roleGuard], data: { roles: ["ACCOUNTANT", "ADMIN"]} }
];
