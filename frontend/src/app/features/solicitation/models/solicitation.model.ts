export interface SolicitationRequest {
  title: string;
  description: string;
}

export interface SolicitationResponse {
  id: number;
  title: string;
  description: string;
  applicant: string;
  assignedName: string | null;
  assignedOab: string | null;
  date: string;
  status: string;
}

export interface AttachmentResponse {
  id: number;
  fileName: string;
  fileKey: string;
  fileType: string;
}

export interface MessageResponse {
  id: number;
  solicitationId: number;
  senderId: string;
  senderUsername: string;
  content: string;
  sentAt: string;
  attachments: AttachmentResponse[];
}
