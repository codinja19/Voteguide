package com.electraguide.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.electraguide.data.ChatMessage
import com.electraguide.data.MockAI
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// ─────────────────────────────────────────────
//  ChatViewModel
//
//  MVVM ViewModel manages:
//  • List of chat messages (State)
//  • Typing indicator (State)
//  • sendMessage() → mock AI response
//
//  Why ViewModel?
//  → Survives screen rotation (unlike local var)
//  → Keeps UI code clean (UI just observes states)
//  → Easy to swap MockAI with real API later
// ─────────────────────────────────────────────

class ChatViewModel : ViewModel() {

    // ── State: List of messages ───────────────
    // MutableStateFlow = reactive state container
    // UI observes this and recomposes when it changes
    private val _messages = MutableStateFlow<List<ChatMessage>>(
        listOf(
            // Welcome message shown on first open
            ChatMessage(
                text = """
👋 Hi! I'm ElectraBot, your Smart Election Assistant!

I can help you with:
   🗳️ How to register and vote
   📄 Documents needed on Election Day
   ✅ Voter eligibility criteria
   📅 Election timeline and phases
   🔍 Finding your polling booth
   ... and much more!

Just type your question or tap one of the suggestions below!
                """.trimIndent(),
                isUser = false
            )
        )
    )
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

    // ── State: Is AI "typing"? ────────────────
    private val _isTyping = MutableStateFlow(false)
    val isTyping: StateFlow<Boolean> = _isTyping.asStateFlow()

    // ── State: Current text input ─────────────
    private val _inputText = MutableStateFlow("")
    val inputText: StateFlow<String> = _inputText.asStateFlow()

    // ── Action: Update input field ────────────
    fun onInputChange(text: String) {
        _inputText.value = text
    }

    // ── Action: Send a message ────────────────
    fun sendMessage(text: String = _inputText.value) {
        val userText = text.trim()
        if (userText.isEmpty()) return

        // 1. Add user's message to the list
        addMessage(ChatMessage(text = userText, isUser = true))

        // 2. Clear the input field
        _inputText.value = ""

        // 3. Simulate AI typing delay (realistic UX)
        viewModelScope.launch {
            _isTyping.value = true

            // Simulate network/thinking delay: 1–2 seconds
            delay((1200..2000).random().toLong())

            // 4. Get response from MockAI engine
            val response = MockAI.getResponse(userText)

            // 5. Add AI response to message list
            addMessage(ChatMessage(text = response, isUser = false))
            _isTyping.value = false
        }
    }

    // ── Helper: Append a message ──────────────
    private fun addMessage(message: ChatMessage) {
        _messages.value = _messages.value + message
    }

    // ── Action: Clear chat history ────────────
    fun clearChat() {
        _messages.value = listOf(
            ChatMessage(
                text = "Chat cleared! Ask me anything about elections 🗳️",
                isUser = false
            )
        )
    }
}
