package com.example.taskmanager

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

@Composable
fun TaskDialog(
    task: Task?,
    onDismiss: () -> Unit,
    onSave: (Task) -> Unit
) {
    var title by remember { mutableStateOf(task?.title ?: "") }
    var description by remember { mutableStateOf(task?.description ?: "") }
    var dueDate by remember { mutableStateOf(task?.dueDate ?: "") }

    val bgColor = Color(0xFF121212)
    val fieldBgColor = Color(0xFF1E1E1E)
    val accentBlue = Color(0xFF3B82F6)
    val textColor = Color.White
    val hintColor = Color(0xFF8E8E93)

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = bgColor
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp, vertical = 20.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 40.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Cancel",
                        color = accentBlue,
                        fontSize = 17.sp,
                        modifier = Modifier.clickable { onDismiss() }
                    )
                    Text(
                        text = if (task == null) "New Task" else "Edit Task",
                        color = textColor,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Done",
                        color = if (title.isNotBlank()) accentBlue else Color.DarkGray,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable {
                            if (title.isNotBlank()) {
                                onSave(
                                    Task(
                                        taskId = task?.taskId ?: 0,
                                        title = title,
                                        description = description,
                                        dueDate = dueDate
                                    )
                                )
                            }
                        }
                    )
                }

                // Title Section
                Text(
                    text = "TITLE",
                    color = hintColor,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(fieldBgColor, RoundedCornerShape(12.dp))
                        .padding(16.dp)
                ) {
                    CustomTextField(
                        value = title,
                        onValueChange = { title = it },
                        placeholder = "e.g. Redesign Landing Page",
                        singleLine = true
                    )
                }

                Spacer(modifier = Modifier.height(28.dp))

                // Description Section
                Text(
                    text = "DESCRIPTION",
                    color = hintColor,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 120.dp)
                        .background(fieldBgColor, RoundedCornerShape(12.dp))
                        .padding(16.dp)
                ) {
                    CustomTextField(
                        value = description,
                        onValueChange = { description = it },
                        placeholder = "Add notes or subtasks here...",
                        singleLine = false
                    )
                }

                Spacer(modifier = Modifier.height(28.dp))

                // Due Date Section
                Text(
                    text = "DUE DATE",
                    color = hintColor,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(fieldBgColor, RoundedCornerShape(12.dp))
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = null,
                        tint = accentBlue,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    CustomTextField(
                        value = dueDate,
                        onValueChange = { dueDate = it },
                        placeholder = "Today, 5:00 PM",
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    singleLine: Boolean,
    modifier: Modifier = Modifier
) {
    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        singleLine = singleLine,
        textStyle = TextStyle(
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal
        ),
        cursorBrush = SolidColor(Color(0xFF3B82F6)),
        keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
        modifier = modifier,
        decorationBox = { innerTextField ->
            if (value.isEmpty()) {
                Text(
                    text = placeholder,
                    color = Color(0xFF48484A),
                    fontSize = 16.sp
                )
            }
            innerTextField()
        }
    )
}
