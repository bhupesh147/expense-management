import { Component } from '@angular/core';
import { ChatMessage } from '../../../core/models/ai/chat-message';
import { AIService } from '../../../core/services/ai.service';
import { MatIconModule } from '@angular/material/icon';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';

@Component({
  selector: 'app-ai-chat',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    MatIconModule,
    MatButtonModule
  ],
  templateUrl: './ai-chat.component.html',
  styleUrl: './ai-chat.component.scss'
})
export class AiChatComponent {

  constructor(private aiService: AIService) {}

  isOpen = false;

loading = false;

question = '';

messages: ChatMessage[] = [
  {
    role: 'assistant',
    message: 'Hello 👋 How can I help you today?',
    timestamp: new Date()
  }
];

toggleChat() {

    this.isOpen = !this.isOpen;

}

sendMessage() {

    if (!this.question.trim()) {

        return;

    }

    this.messages.push({

        role: 'user',

        message: this.question,

        timestamp: new Date()

    });

    this.loading = true;

    this.aiService
        .askQuestion(this.question)
        .subscribe({

            next: response => {

                this.messages.push({

                    role: 'assistant',

                    message: response.answer,

                    timestamp: new Date()

                });

                this.loading = false;

            },

            error: () => {

                this.loading = false;

            }

        });

    this.question = '';

}

}
