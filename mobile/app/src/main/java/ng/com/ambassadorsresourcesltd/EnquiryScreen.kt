@file:OptIn(ExperimentalMaterial3Api::class)

package ng.com.ambassadorsresourcesltd

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenu
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp

@Composable
fun EnquiryScreen(hiring: Boolean, onHiringChange: (Boolean) -> Unit, onBack: () -> Unit) {
    val context = LocalContext.current
    var name by rememberSaveable { mutableStateOf("") }
    var location by rememberSaveable { mutableStateOf("") }
    var area by rememberSaveable { mutableStateOf("") }
    var details by rememberSaveable { mutableStateOf("") }
    var showErrors by rememberSaveable { mutableStateOf(false) }
    var status by rememberSaveable { mutableStateOf("") }

    fun submit() {
        if (listOf(name, location, area, details).any { it.isBlank() }) {
            showErrors = true
            status = "Please fill in the fields marked in red."
            return
        }
        showErrors = false
        val subject = Uri.encode("App enquiry")
        val body = Uri.encode(buildMessage(hiring, name, location, area, details))
        val email = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:$EMAIL?subject=$subject&body=$body"))
        status = try {
            context.startActivity(email)
            "Press send in your email app to finish. If it did not open, write to $EMAIL."
        } catch (_: ActivityNotFoundException) {
            "No email app was found on this phone. Please write to $EMAIL."
        }
    }

    Column(
        Modifier
            .fillMaxSize()
            .background(Color.White)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            Modifier.widthIn(max = 640.dp).fillMaxWidth().padding(start = 20.dp, end = 20.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            TextButton(onBack, Modifier.padding(top = 4.dp), shape = ButtonShape) { Text("Back") }
            Text(
                "Tell us what you are looking for",
                Modifier.semantics { heading() },
                color = Ink,
                style = MaterialTheme.typography.headlineMedium,
            )

            Column(Modifier.selectableGroup(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Choice("I need someone", hiring) { onHiringChange(true) }
                Choice("I offer skills", !hiring) { onHiringChange(false) }
            }

            Field("Your name or business", name, showErrors, 80) { name = it }
            Field("City and state", location, showErrors, 80) { location = it }
            AreaPicker(area, showErrors) { area = it }
            Field(
                if (hiring) "What do you need, and by when?" else "What do you do, and for how long?",
                details, showErrors, 1000, lines = 4,
            ) { details = it }

            Button(::submit, Modifier.fillMaxWidth().heightIn(min = 54.dp), shape = ButtonShape) {
                Text("Continue by email")
            }
            if (status.isNotEmpty()) {
                SelectionContainer {
                    Text(
                        status,
                        Modifier.semantics { liveRegion = LiveRegionMode.Polite },
                        color = Ink,
                        style = MaterialTheme.typography.bodyLarge,
                    )
                }
            }
        }
    }
}

@Composable
private fun Choice(text: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        Modifier.fillMaxWidth(),
        shape = ButtonShape,
        color = if (selected) Pale else Color.White,
        border = BorderStroke(1.dp, if (selected) Indigo else MaterialTheme.colorScheme.outline),
    ) {
        Row(
            Modifier
                .selectable(selected, role = Role.RadioButton, onClick = onClick)
                .heightIn(min = 52.dp)
                .padding(horizontal = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            RadioButton(selected, onClick = null)
            Text(text, style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
private fun Field(
    label: String,
    value: String,
    showErrors: Boolean,
    max: Int,
    lines: Int = 1,
    onChange: (String) -> Unit,
) {
    val error = showErrors && value.isBlank()
    OutlinedTextField(
        value,
        { onChange(it.take(max)) },
        Modifier.fillMaxWidth(),
        label = { Text(label) },
        isError = error,
        supportingText = if (error) ({ Text("Required") }) else null,
        singleLine = lines == 1,
        minLines = lines,
        keyboardOptions = KeyboardOptions(
            capitalization = if (lines == 1) KeyboardCapitalization.Words else KeyboardCapitalization.Sentences,
        ),
    )
}

@Composable
private fun AreaPicker(area: String, showErrors: Boolean, onPick: (String) -> Unit) {
    var open by rememberSaveable { mutableStateOf(false) }
    val error = showErrors && area.isBlank()
    ExposedDropdownMenuBox(open, { open = it }) {
        OutlinedTextField(
            area,
            {},
            Modifier.fillMaxWidth().menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable),
            readOnly = true,
            label = { Text("Area of work") },
            isError = error,
            supportingText = if (error) ({ Text("Required") }) else null,
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(open) },
        )
        ExposedDropdownMenu(open, { open = false }) {
            areas.forEach { option ->
                DropdownMenuItem({ Text(option) }, onClick = { onPick(option); open = false })
            }
        }
    }
}
