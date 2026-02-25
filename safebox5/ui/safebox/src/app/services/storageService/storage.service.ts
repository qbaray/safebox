import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class StorageService {

  constructor() { }

  public add(key: string, value: any) {
    localStorage.setItem(key, JSON.stringify(value));    
  }

  public get(key: string): any {
    return localStorage.getItem(key);
  }

  public pull(key: string): any {    
    const v = this.get(key);
    this.remove(key);
    return v;
  }

  public remove(key: string) {
    localStorage.removeItem(key);    
  }
}