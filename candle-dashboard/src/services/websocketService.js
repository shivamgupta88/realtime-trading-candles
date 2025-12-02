import { Client } from '@stomp/stompjs';
import SockJS from 'sockjs-client';

class WebSocketService {
  constructor() {
    this.client = null;
    this.isConnected = false;
  }

  connect(onCandleReceived) {
    // Create STOMP client with SockJS
    this.client = new Client({
      webSocketFactory: () => new SockJS('http://localhost:8080/ws'),
      
      onConnect: () => {
        console.log('✅ WebSocket Connected!');
        this.isConnected = true;
        
        // Subscribe to candle topic
        this.client.subscribe('/topic/candles', (message) => {
          const candle = JSON.parse(message.body);
          console.log('📊 Received Candle:', candle);
          onCandleReceived(candle);
        });
      },
      
      onStompError: (frame) => {
        console.error('❌ STOMP Error:', frame);
      },
      
      onWebSocketError: (error) => {
        console.error('❌ WebSocket Error:', error);
      },
      
      onDisconnect: () => {
        console.log('⚠️ WebSocket Disconnected');
        this.isConnected = false;
      },
      
      // Reconnect settings
      reconnectDelay: 5000,
      heartbeatIncoming: 4000,
      heartbeatOutgoing: 4000,
    });

    // Activate the client
    this.client.activate();
  }

  disconnect() {
    if (this.client) {
      this.client.deactivate();
      console.log('🔴 WebSocket Disconnected');
    }
  }

  isClientConnected() {
    return this.isConnected;
  }
}

export default new WebSocketService();