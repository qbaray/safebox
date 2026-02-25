import { Observable, throwError } from 'rxjs';
import { HttpClient, HttpParams } from '@angular/common/http';
import { catchError } from 'rxjs/internal/operators';

export abstract class AbstractSafeboxService {  

  protected httpClient: HttpClient

  constructor(httpClient: HttpClient) {
    this.httpClient = httpClient; 
  }
 
  protected getCall<T>(serviceUri: string, params: HttpParams): Observable<T> {
    if (params == null) {
      return this.httpClient.get<T>(this.resolveRootURI() + serviceUri)
        .pipe(catchError((err) => throwError(err)));
    } else {
      return this.httpClient.get<T>(this.resolveRootURI() + serviceUri, { params: params })
        .pipe(catchError((err) => throwError(err)));
    }
  }

  protected postCall<T, R>(serviceUri: string, request: R): Observable<T> {
    return this.httpClient.post<T>(this.resolveRootURI() + serviceUri, request)
      .pipe(catchError((err) => throwError(err)));
  }

  protected abstract resolveRootURI(): string;
}
