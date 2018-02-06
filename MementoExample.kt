class Editor {
    sealed interface Snapshot
    private data class SavedText(val text: String) : Snapshot

    var text: String = ""
    fun save(): Snapshot = SavedText(text)
    fun restore(saved: Snapshot) {
        text = when (saved) { is SavedText -> saved.text }
    }
}

fun main() {
    val editor = Editor()
    editor.text = "Draft"
    val saved = editor.save()
    editor.text = "Revision"
    editor.restore(saved)
    println(editor.text)
}
