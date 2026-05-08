import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { SolicitationRequest, SolicitationResponse, MessageResponse } from '../models/solicitation.model';

@Injectable({ providedIn: 'root' })
export class SolicitationService {

  private baseUrl = 'http://localhost:8080/api/solicitations';

  constructor(private http: HttpClient) {}

  findAll() {
    return this.http.get<SolicitationResponse[]>(this.baseUrl);
  }

  findMine() {
    return this.http.get<SolicitationResponse[]>(`${this.baseUrl}/me`);
  }

  create(request: SolicitationRequest) {
    return this.http.post<SolicitationResponse>(this.baseUrl, request);
  }

  analyze(id: number) {
    return this.http.put(`${this.baseUrl}/${id}/analyze`, {}, { observe: 'response' });
  }

  done(id: number) {
    return this.http.put(`${this.baseUrl}/${id}/done`, {}, { observe: 'response' });
  }

  assign(id: number) {
    return this.http.put(`${this.baseUrl}/${id}/assign`, {}, { observe: 'response' });
  }

  getMessages(solicitationId: number) {
    return this.http.get<MessageResponse[]>(`${this.baseUrl}/${solicitationId}/messages`);
  }

  sendMessage(solicitationId: number, content: string, file?: File) {
    const form = new FormData();
    if (content.trim()) form.append('content', content);
    if (file) form.append('file', file);
    return this.http.post<MessageResponse>(`${this.baseUrl}/${solicitationId}/messages`, form);
  }

  getAttachmentUrl(solicitationId: number, fileKey: string) {
    return this.http.get(`${this.baseUrl}/${solicitationId}/messages/attachments/${fileKey}`, { responseType: 'blob' });
  }
}
