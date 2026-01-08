<template>
  <div 
    class="message" 
    :class="[message.type, { 'loading': message.isLoading, 'error': message.isError }]"
  >
    <div class="message-header">
      <div class="avatar" :class="message.type">
        {{ message.type === 'user' ? '👤' : '🤖' }}
      </div>
      <div class="message-info">
        <span class="sender">
          {{ message.type === 'user' ? '您' : 'AI助手' }}
        </span>
        <span class="timestamp">
          {{ formatTime(message.timestamp) }}
        </span>
      </div>
      <div class="message-actions" v-if="!message.isLoading">
        <button 
          v-if="message.type === 'user'"
          @click="$emit('retry')"
          class="action-btn"
          title="重新发送"
        >
          🔄
        </button>
        <button 
          @click="copyMessage"
          class="action-btn"
          title="复制内容"
        >
          📋
        </button>
      </div>
    </div>
    
    <div class="message-content">
      <div v-if="message.isLoading" class="loading-content">
        <div class="loading-dots">
          <span></span>
          <span></span>
          <span></span>
        </div>
      </div>
      <div 
        v-else 
        class="markdown-body"
        v-html="formatContent(message.content)"
      ></div>
    </div>
  </div>
</template>

<script>
import { marked } from "marked";

export default {
  name: 'ChatMessage',
  props: {
    message: {
      type: Object,
      required: true
    },
    index: {
      type: Number,
      required: true
    }
  },
  methods: {
    formatTime(timestamp) {
      if (!timestamp) return ''
      const date = new Date(timestamp)
      return date.toLocaleTimeString('zh-CN', { 
        hour: '2-digit', 
        minute: '2-digit' 
      })
    },
    
    formatContent(content) {
      if (!content) return ''
      return marked(content)
      // 处理代码块
      let formatted = content.replace(
        /```(\w+)?\n([\s\S]*?)```/g,
        '<pre><code class="language-$1">$2</code></pre>'
      )
      
      // 处理单行代码
      formatted = formatted.replace(
        /`([^`]+)`/g,
        '<code>$1</code>'
      )
      
      // 处理换行
      formatted = formatted.replace(/\n/g, '<br>')
      
      // 处理链接
      formatted = formatted.replace(
        /(https?:\/\/[^\s]+)/g,
        '<a href="$1" target="_blank" class="message-link">$1</a>'
      )
      
      return formatted
    },
    
    copyMessage() {
      navigator.clipboard.writeText(this.message.content)
        .then(() => {
          alert('已复制到剪贴板！')
        })
        .catch(err => {
          console.error('复制失败:', err)
        })
    }
  }
}
</script>

<style scoped>
.message {
  background: white;
  border-radius: 12px;
  padding: 1.25rem;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
  transition: transform 0.3s ease;
}

.message:hover {
  transform: translateY(-1px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
}

.message.ai {
  border-left: 4px solid #667eea;
}

.message.user {
  border-left: 4px solid #48bb78;
}

.message.loading {
  opacity: 0.8;
}

.message.error {
  border-left-color: #f56565;
}

.message-header {
  display: flex;
  align-items: center;
  margin-bottom: 0.75rem;
}

.avatar {
  width: 36px;
  height: 36px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 1.2rem;
  margin-right: 0.75rem;
}

.avatar.user {
  background: linear-gradient(135deg, #48bb78, #38a169);
  color: white;
}

.avatar.ai {
  background: linear-gradient(135deg, #667eea, #764ba2);
  color: white;
}

.message-info {
  flex: 1;
}

.sender {
  font-weight: 600;
  color: #333;
  display: block;
  font-size: 0.95rem;
}

.timestamp {
  font-size: 0.8rem;
  color: #718096;
  margin-top: 0.1rem;
}

.message-actions {
  display: flex;
  gap: 0.5rem;
  opacity: 0;
  transition: opacity 0.3s ease;
}

.message:hover .message-actions {
  opacity: 1;
}

.action-btn {
  background: #f7fafc;
  border: 1px solid #e2e8f0;
  border-radius: 6px;
  padding: 0.25rem 0.5rem;
  cursor: pointer;
  font-size: 0.9rem;
  transition: all 0.2s ease;
}

.action-btn:hover {
  background: #edf2f7;
  transform: scale(1.1);
}

.message-content {
  line-height: 1.6;
  color: #2d3748;
}

.content-text {
  font-size: 0.95rem;
}

.content-text code {
  background: #f7fafc;
  border: 1px solid #e2e8f0;
  border-radius: 4px;
  padding: 0.125rem 0.375rem;
  font-family: 'Monaco', 'Menlo', 'Ubuntu Mono', monospace;
  font-size: 0.875rem;
  color: #dd4a68;
}

.content-text pre {
  background: #282c34;
  border-radius: 8px;
  padding: 1rem;
  margin: 0.5rem 0;
  overflow-x: auto;
}

.content-text pre code {
  background: none;
  border: none;
  padding: 0;
  color: #abb2bf;
  font-size: 0.875rem;
}

.message-link {
  color: #4299e1;
  text-decoration: none;
  word-break: break-all;
}

.message-link:hover {
  text-decoration: underline;
}

.loading-content {
  padding: 0.5rem 0;
}

.loading-dots {
  display: flex;
  gap: 0.5rem;
}

.loading-dots span {
  width: 8px;
  height: 8px;
  background: #667eea;
  border-radius: 50%;
  animation: bounce 1.4s infinite ease-in-out both;
}

.loading-dots span:nth-child(1) {
  animation-delay: -0.32s;
}

.loading-dots span:nth-child(2) {
  animation-delay: -0.16s;
}

.markdown-body {
	line-height: 1.6;
	font-size: 14px;
	
	h1, h2, h3, h4, h5, h6 {
		margin-top: 0;
		margin-bottom: 10px;
		color: #2c3e50;
	}
	
	p {
		margin-bottom: 10px;
	}
	
	pre {
		background: #f4f4f4;
		padding: 10px;
		border-radius: 5px;
		overflow-x: auto;
		margin: 10px 0;
	}
	
	code {
		background: #f4f4f4;
		padding: 2px 5px;
		border-radius: 3px;
		font-family: 'Courier New', monospace;
	}
	
	ul, ol {
		padding-left: 20px;
		margin: 10px 0;
	}
}

@keyframes bounce {
  0%, 80%, 100% {
    transform: scale(0);
  }
  40% {
    transform: scale(1);
  }
}

/* 深色模式 */
[data-theme="dark"] .message {
  background: #333;
  color: white;
}

[data-theme="dark"] .sender {
  color: white;
}

[data-theme="dark"] .timestamp {
  color: #a0aec0;
}

[data-theme="dark"] .message-content {
  color: #e2e8f0;
}

[data-theme="dark"] .content-text code {
  background: #4a5568;
  border-color: #2d3748;
  color: #feb2b2;
}

[data-theme="dark"] .action-btn {
  background: #4a5568;
  border-color: #2d3748;
  color: white;
}

[data-theme="dark"] .action-btn:hover {
  background: #5a6578;
}
</style>