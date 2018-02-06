object PatternTest {
    @JvmStatic
    fun main(args: Array<String>) {
        val editor = Editor()
        val blank = editor.save()
        editor.text = "first"
        val first = editor.save()
        editor.text = "second"
        editor.restore(blank)
        check(editor.text.isEmpty())
        editor.restore(first)
        check(editor.text == "first")
        println("Tests passed")
    }
}
