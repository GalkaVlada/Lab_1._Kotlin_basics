fun generateGreeting(name: String?): String {
    val actualName = name?.takeIf { it.isNotBlank() } ?: "Guest"
    return "Welcome, $actualName!"
}
