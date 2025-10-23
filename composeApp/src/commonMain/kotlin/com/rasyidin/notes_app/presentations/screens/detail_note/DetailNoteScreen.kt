package com.rasyidin.notes_app.presentations.screens.detail_note

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRestorer
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.rasyidin.notes_app.domain.model.MenuToolbarUi
import com.rasyidin.notes_app.domain.model.ToastAction
import com.rasyidin.notes_app.domain.model.ToastType
import com.rasyidin.notes_app.presentations.components.DialogConfirmationComponent
import com.rasyidin.notes_app.presentations.components.ToolbarComponent
import com.rasyidin.notes_app.presentations.themes.NyatetColor
import com.rasyidin.notes_app.presentations.themes.NyatetTypography
import com.rasyidin.notes_app.utils.getCardNotePlaceholder
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun DetailNoteScreen(
    id: Int? = null,
    viewModel: DetailNoteViewModel = koinViewModel(),
    onNavigateBack: () -> Unit,
) {
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusRequestor = remember { FocusRequester() }
    val events by viewModel.events.collectAsStateWithLifecycle(
        initialValue = DetailNoteEvent.Idle
    )
    LaunchedEffect(events) {
        when (events) {
            DetailNoteEvent.Idle -> Unit
            DetailNoteEvent.DeleteFailed -> ToastAction.show(
                message = "Failed to delete note",
                toastType = ToastType.Failed
            )
            DetailNoteEvent.DeleteSuccessful -> onNavigateBack()
            DetailNoteEvent.SaveFailed -> {
                ToastAction.show(
                    message = "Failed to save note",
                    toastType = ToastType.Failed
                )
            }
            DetailNoteEvent.SaveSuccessful -> {
                viewModel.setNoteState(NoteState.Reading)
            }
        }
    }
    LaunchedEffect(viewModel.uiState.state) {
        if (viewModel.uiState.state is NoteState.CreatingNewNote) {
            println("Fired request focus")
            focusRequestor.requestFocus()
            delay(100L)
            keyboardController?.show()
        }
    }
    LaunchedEffect(Unit) {
        if (id != null) {
            viewModel.setNoteId(id)
            viewModel.getNoteDetail()
            return@LaunchedEffect
        }
        viewModel.setNoteState(NoteState.CreatingNewNote)
    }
    DetailNoteContent(
        uiState = viewModel.uiState,
        onNavigateBack = {
            val isEditing = viewModel.uiState.state is NoteState.Editing
            val isCreatingNewNoteAndAlreadyTypingSomething = viewModel.uiState.state is NoteState.CreatingNewNote &&
                    (viewModel.uiState.title.isNotEmpty() || viewModel.uiState.content.isNotEmpty())
            if (isEditing) {
                viewModel.onAction(DetailNoteAction.Save)
                return@DetailNoteContent
            }
            if (isCreatingNewNoteAndAlreadyTypingSomething) {
                viewModel.onAction(DetailNoteAction.Save)
                return@DetailNoteContent
            }
            onNavigateBack()
        },
        onToolbarMenuClick = { menu ->
            when (menu.id) {
                DetailNoteViewModel.MENU_SAVE -> viewModel.onAction(DetailNoteAction.Save)
                DetailNoteViewModel.MENU_EDIT -> viewModel.onAction(DetailNoteAction.Edit)
                DetailNoteViewModel.MENU_DELETE -> viewModel.onAction(DetailNoteAction.ShowDialogDeleteConfirmation)
            }
        },
        onTitleChange = { title ->
            viewModel.onAction(DetailNoteAction.TypingTitle(title))
        },
        onContentChange = { content ->
            viewModel.onAction(DetailNoteAction.TypingContent(content))
        },
        onNegativeButtonClick = {
            viewModel.onAction(DetailNoteAction.HideDialogDeleteConfirmation)
        },
        onPositiveButtonClick = {
            viewModel.onAction(DetailNoteAction.Delete)
        },
        onDismissDialog = {
            viewModel.onAction(DetailNoteAction.HideDialogDeleteConfirmation)
        }
    )
}

@Composable
private fun DetailNoteContent(
    uiState: DetailNoteState,
    onNavigateBack: () -> Unit,
    onToolbarMenuClick: (MenuToolbarUi) -> Unit,
    onTitleChange: (String) -> Unit,
    onContentChange: (String) -> Unit,
    onPositiveButtonClick: () -> Unit,
    onNegativeButtonClick: () -> Unit,
    onDismissDialog: () -> Unit,
    focusRequestor: FocusRequester = FocusRequester()
) {
    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 16.dp)
        ) {
            ToolbarComponent(
                showNavigationIcon = true,
                onNavBackClick = onNavigateBack,
                menus = uiState.menusToolbar,
                onMenuClick = onToolbarMenuClick
            )
            Spacer(Modifier.height(20.dp))
            AnimatedVisibility(uiState.showBanner) {
                BannerNote(uiState.banner.orEmpty())
            }
            AnimatedVisibility(uiState.showBanner) {
                Spacer(Modifier.height(46.dp))
            }
            BasicTextField(
                value = uiState.title,
                onValueChange = onTitleChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRestorer(focusRequestor),
                enabled = when (uiState.state) {
                    NoteState.CreatingNewNote, NoteState.Editing -> true
                    NoteState.Idle, NoteState.Reading, NoteState.Saved -> false
                },
                textStyle = NyatetTypography.titleBold01.copy(
                    color = NyatetColor.darkColor100
                ),
                readOnly = when (uiState.state) {
                    NoteState.CreatingNewNote, NoteState.Editing -> false
                    NoteState.Idle, NoteState.Reading, NoteState.Saved -> true
                },
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words,
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),
                decorationBox = { innerBox ->
                    if (uiState.title.isEmpty()) {
                        Text(
                            text = "Your Notes Title",
                            style = NyatetTypography.titleBold01,
                            color = NyatetColor.darkColor60
                        )
                    }
                    innerBox()
                }
            )
            Spacer(Modifier.height(10.dp))
            BasicTextField(
                value = uiState.content,
                onValueChange = onContentChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1F),
                enabled = when (uiState.state) {
                    NoteState.CreatingNewNote, NoteState.Editing -> true
                    NoteState.Idle, NoteState.Reading, NoteState.Saved -> false
                },
                textStyle = NyatetTypography.desc01.copy(
                    color = NyatetColor.descColor100
                ),
                singleLine = false,
                readOnly = when (uiState.state) {
                    NoteState.CreatingNewNote, NoteState.Editing -> false
                    NoteState.Idle, NoteState.Reading, NoteState.Saved -> true
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Default
                ),
                decorationBox = { innerBox ->
                    if (uiState.content.isEmpty()) {
                        Text(
                            text = "Enter your content here",
                            style = NyatetTypography.desc01,
                            color = NyatetColor.descColor60
                        )
                    }
                    innerBox()
                }
            )
        }
        if (uiState.showDialogDeleteConfirmation) {
            Dialog(
                onDismissRequest = onDismissDialog,
            ) {
                DialogConfirmationComponent(
                    title = "Delete Note?",
                    description = "This action cannot be undone. All data will be permanently lost",
                    positiveButton = "Yes",
                    negativeButton = "Cancel",
                    onPositiveButtonClick = onPositiveButtonClick,
                    onNegativeButtonClick = onNegativeButtonClick
                )
            }
        }
    }
}

@Composable
private fun BannerNote(
    banner: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .dropShadow(
                shape = RoundedCornerShape(12.dp),
                shadow = Shadow(
                    radius = 20.dp,
                    color = NyatetColor.mainColor100,
                    spread = 2.dp,
                    offset = DpOffset(0.dp, 100.dp),
                )
            )
            .fillMaxHeight(0.2F)

    ) {
        if (banner.isNotEmpty()) {
            AsyncImage(
                model = banner,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Image(
                painter = painterResource(getCardNotePlaceholder()),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
    }

}