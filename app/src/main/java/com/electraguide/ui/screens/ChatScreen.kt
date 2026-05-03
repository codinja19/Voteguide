package com.electraguide.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.electraguide.data.ChatMessage
import com.electraguide.data.MockAI
import com.electraguide.viewmodel.ChatViewModel
import com.electraguide.ui.theme.*

// ─────────────────────────────────────────────
//  ChatScreen.kt
//
//  Full AI chatbot interface.
//  Features:
//  → Scrollable message list
//  → User & AI message bubbles (styled differently)
//  → Typing indicator (animated dots)
//  → Text input + Send button
//  → Suggestion chips
//  → Clear chat option
// ─────────────────────────────────────────────

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(chatViewModel: ChatViewModel = viewModel()) {

    // Observe ViewModel states
    val messages    by chatViewModel.messages.collectAsState()
    val isTyping    by chatViewModel.isTyping.collectAsState()
    val inputText   by chatViewModel.inputText.collectAsState()

    // For auto-scrolling to latest message
    val listState       = rememberLazyListState()
    val keyboardController = LocalSoftwareKeyboardController.current

    // Auto-scroll when new message arrives
    LaunchedEffect(messages.size, isTyping) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(
                index = messages.size - 1 + if (isTyping) 1 else 0
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {

        // ── Chat Top Bar ──────────────────────
        ChatTopBar(onClearChat = { chatViewModel.clearChat() })

        // ── Messages List ─────────────────────
        LazyColumn(
            state          = listState,
            modifier       = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Message bubbles
            items(messages, key = { it.id }) { message ->
                AnimatedVisibility(
                    visible      = true,
                    enter        = fadeIn(tween(300)) + slideInVertically(
                        initialOffsetY = { it / 2 }
                    )
                ) {
                    MessageBubble(message = message)
                }
            }

            // Typing indicator
            if (isTyping) {
                item {
                    TypingIndicator()
                }
            }
        }

        // ── Suggestion Chips ──────────────────
        // Show when chat has <= 1 message (just the welcome)
        if (messages.size <= 1 && !isTyping) {
            SuggestionChips(
                suggestions = MockAI.suggestedQuestions.take(4),
                onSuggestionClick = { chatViewModel.sendMessage(it) }
            )
        }

        // ── Input Bar ─────────────────────────
        ChatInputBar(
            text          = inputText,
            onTextChange  = { chatViewModel.onInputChange(it) },
            onSend        = {
                chatViewModel.sendMessage()
                keyboardController?.hide()
            },
            isEnabled     = !isTyping
        )
    }
}

// ── Chat Header ───────────────────────────────
@Composable
private fun ChatTopBar(onClearChat: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = Brush.horizontalGradient(
                    listOf(MaterialTheme.colorScheme.primary, ElectraAccent)
                )
            )
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        Row(
            modifier          = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Bot avatar
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("🤖", fontSize = 22.sp)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text       = "ElectraBot",
                        style      = MaterialTheme.typography.titleMedium,
                        color      = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(ElectraSuccess)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text  = "Online",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                }
            }

            // Clear chat button
            IconButton(onClick = onClearChat) {
                Icon(
                    imageVector        = Icons.Filled.DeleteOutline,
                    contentDescription = "Clear chat",
                    tint               = Color.White
                )
            }
        }
    }
}

// ── Single Message Bubble ─────────────────────
@Composable
private fun MessageBubble(message: ChatMessage) {
    val isUser = message.isUser

    Row(
        modifier              = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start,
        verticalAlignment     = Alignment.Bottom
    ) {

        // Bot avatar on left
        if (!isUser) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text("🤖", fontSize = 14.sp)
            }
            Spacer(modifier = Modifier.width(8.dp))
        }

        // Message bubble
        Box(
            modifier = Modifier
                .widthIn(max = 280.dp)
                .clip(
                    RoundedCornerShape(
                        topStart    = 18.dp,
                        topEnd      = 18.dp,
                        bottomStart = if (isUser) 18.dp else 4.dp,
                        bottomEnd   = if (isUser) 4.dp else 18.dp,
                    )
                )
                .background(
                    if (isUser)
                        Brush.horizontalGradient(
                            listOf(MaterialTheme.colorScheme.primary, ElectraAccent)
                        )
                    else
                        Brush.horizontalGradient(
                            listOf(
                                MaterialTheme.colorScheme.surface,
                                MaterialTheme.colorScheme.surface
                            )
                        )
                )
                .border(
                    width = if (isUser) 0.dp else 1.dp,
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                    shape = RoundedCornerShape(
                        topStart    = 18.dp,
                        topEnd      = 18.dp,
                        bottomStart = if (isUser) 18.dp else 4.dp,
                        bottomEnd   = if (isUser) 4.dp else 18.dp,
                    )
                )
                .padding(horizontal = 14.dp, vertical = 10.dp)
        ) {
            Text(
                text  = message.text,
                style = MaterialTheme.typography.bodyMedium,
                color = if (isUser) Color.White else MaterialTheme.colorScheme.onSurface,
                lineHeight = 20.sp
            )
        }

        // User avatar on right
        if (isUser) {
            Spacer(modifier = Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Text("🧑", fontSize = 14.sp)
            }
        }
    }
}

// ── Animated Typing Indicator ─────────────────
//  Three bouncing dots showing "AI is thinking"
@Composable
private fun TypingIndicator() {
    Row(
        modifier          = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Text("🤖", fontSize = 14.sp)
        }
        Spacer(modifier = Modifier.width(8.dp))
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(18.dp))
                .background(MaterialTheme.colorScheme.surface)
                .border(
                    1.dp,
                    MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                    RoundedCornerShape(18.dp)
                )
                .padding(horizontal = 14.dp, vertical = 12.dp)
        ) {
            // Reuse loading dots from SplashScreen but smaller
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                repeat(3) {
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.5f))
                    )
                }
            }
        }
    }
}

// ── Suggestion Chips ──────────────────────────
@Composable
private fun SuggestionChips(
    suggestions  : List<String>,
    onSuggestionClick: (String) -> Unit
) {
    Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)) {
        Text(
            text  = "Suggested questions:",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
        )
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            modifier              = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            suggestions.forEach { suggestion ->
                SuggestionChip(
                    onClick = { onSuggestionClick(suggestion) },
                    label   = { Text(suggestion, style = MaterialTheme.typography.labelMedium) }
                )
            }
        }
    }
}

// ── Chat Input Bar ────────────────────────────
@Composable
private fun ChatInputBar(
    text        : String,
    onTextChange: (String) -> Unit,
    onSend      : () -> Unit,
    isEnabled   : Boolean
) {
    Surface(
        modifier        = Modifier.fillMaxWidth(),
        shadowElevation = 8.dp,
        color           = MaterialTheme.colorScheme.surface
    ) {
        Row(
            modifier          = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Text input field
            OutlinedTextField(
                value         = text,
                onValueChange = onTextChange,
                modifier      = Modifier.weight(1f),
                placeholder   = {
                    Text(
                        "Ask about elections...",
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                    )
                },
                shape         = RoundedCornerShape(24.dp),
                maxLines      = 3,
                enabled       = isEnabled,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                keyboardActions = KeyboardActions(onSend = { onSend() }),
                colors        = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor   = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                )
            )

            Spacer(modifier = Modifier.width(8.dp))

            // Send button
            FilledIconButton(
                onClick  = onSend,
                enabled  = text.isNotBlank() && isEnabled,
                modifier = Modifier.size(48.dp),
                colors   = IconButtonDefaults.filledIconButtonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Icon(
                    imageVector        = Icons.Filled.Send,
                    contentDescription = "Send message",
                    tint               = Color.White
                )
            }
        }
    }
}
