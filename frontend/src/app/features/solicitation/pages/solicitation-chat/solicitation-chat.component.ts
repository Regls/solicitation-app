import { Component, OnInit, OnDestroy, ElementRef, ViewChild, ChangeDetectorRef } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { SolicitationService } from '../../services/solicitation.service';
import { AuthService } from '../../../../core/auth/auth.service';
import { AttachmentResponse, MessageResponse } from '../../models/solicitation.model';

@Component({
  selector: 'app-solicitation-chat',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './solicitation-chat.component.html',
  styleUrl: './solicitation-chat.component.css'
})
export class SolicitationChatComponent implements OnInit, OnDestroy {

  @ViewChild('messagesEnd') messagesEnd!: ElementRef;
  @ViewChild('fileInput') fileInput!: ElementRef;

  solicitationId!: number;
  messages: MessageResponse[] = [];
  newMessage = '';
  username = '';
  selectedFile: File | null = null;
  blobUrls = new Map<string, string>();
  lightboxUrl: string | null = null;
  private pollingInterval: any;

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private solicitationService: SolicitationService,
    private auth: AuthService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit() {
    this.solicitationId = Number(this.route.snapshot.paramMap.get('id'));
    this.username = this.auth.getUsername();
    this.loadMessages();
    this.pollingInterval = setInterval(() => this.loadMessages(), 5000);
  }

  ngOnDestroy() {
    clearInterval(this.pollingInterval);
    this.blobUrls.forEach(url => URL.revokeObjectURL(url));
  }

  loadMessages() {
    this.solicitationService.getMessages(this.solicitationId).subscribe({
      next: data => {
        this.messages = [...data];
        data.forEach(msg => msg.attachments.forEach(att => this.resolveBlobUrl(att)));
        this.cdr.detectChanges();
        setTimeout(() => this.scrollToBottom(), 50);
      },
      error: (err) => {
        console.error('Erro ao carregar mensagens:', err);
        this.router.navigate(['/solicitations']);
      }
    });
  }

  resolveBlobUrl(att: AttachmentResponse) {
    if (this.blobUrls.has(att.fileKey)) return;
    this.solicitationService.getAttachmentUrl(this.solicitationId, att.fileKey).subscribe({
      next: blob => {
        const url = URL.createObjectURL(blob);
        this.blobUrls.set(att.fileKey, url);
        this.cdr.detectChanges();
      }
    });
  }

  getBlobUrl(fileKey: string): string {
    return this.blobUrls.get(fileKey) ?? '';
  }

  onFileSelected(event: Event) {
    const input = event.target as HTMLInputElement;
    if (input.files?.length) this.selectedFile = input.files[0];
  }

  removeFile() {
    this.selectedFile = null;
    this.fileInput.nativeElement.value = '';
  }

  send() {
    const content = this.newMessage.trim();
    if (!content && !this.selectedFile) return;

    this.solicitationService.sendMessage(this.solicitationId, content, this.selectedFile ?? undefined).subscribe({
      next: msg => {
        msg.attachments.forEach(att => this.resolveBlobUrl(att));
        this.messages.push(msg);
        this.newMessage = '';
        this.selectedFile = null;
        this.fileInput.nativeElement.value = '';
        this.cdr.detectChanges();
        setTimeout(() => this.scrollToBottom(), 50);
      }
    });
  }

  onEnter(event: Event) {
    const keyEvent = event as KeyboardEvent;
    if (keyEvent.shiftKey) return;
    event.preventDefault();
    this.send();
  }

  isImage(fileType: string): boolean {
    return fileType === 'image/png' || fileType === 'image/jpeg';
  }

  isMine(msg: MessageResponse): boolean {
    return msg.senderUsername === this.username;
  }

  openLightbox(url: string) {
    this.lightboxUrl = url;
  }

  closeLightbox() {
    this.lightboxUrl = null;
  }

  private scrollToBottom() {
    this.messagesEnd?.nativeElement.scrollIntoView({ behavior: 'smooth' });
  }

  goBack() {
    this.router.navigate(['/solicitations']);
  }
}
