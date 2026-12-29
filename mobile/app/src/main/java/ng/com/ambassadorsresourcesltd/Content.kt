package ng.com.ambassadorsresourcesltd

// The words shown in the app. Keep them in step with the website.

const val COMPANY = "Ambassadors Resources Ltd."
const val EMAIL = "ceo@ambassadorsresourcesltd.com.ng"
const val PRIVACY_URL = "https://www.ambassadorsresourcesltd.com.ng/privacy.html"

val services = listOf(
    "Skilled people" to "Hire for a permanent role, a short contract or a single job. Tell us the skills, place and budget, and we look for people who fit.",
    "Professional services" to "Get work done by an independent professional or a small firm, from websites and accounts to repairs, training and events.",
    "Opportunities" to "Share your skills with us once. When a job, contract or partnership matches what you do, we contact you.",
)

val steps = listOf(
    "Tell us what you need" to "Send a short enquiry. It opens in your email app, so there is no account to create.",
    "We look for a match" to "We go through your request, ask any questions and suggest a suitable person, service or opportunity.",
    "You agree and start" to "You speak to each other, settle the terms and decide whether to go ahead.",
)

val areas = listOf(
    "Technology and digital",
    "Business, finance and admin",
    "Construction and repairs",
    "Fashion, beauty and events",
    "Health and education",
    "Transport and logistics",
    "Something else",
)

fun buildMessage(hiring: Boolean, name: String, location: String, area: String, details: String) = listOf(
    "Hello $COMPANY",
    if (hiring) "I need a person or service." else "I offer skills or services.",
    "",
    "Name: ${name.trim()}",
    "Location: ${location.trim()}",
    "Area: $area",
    "",
    details.trim(),
).joinToString("\r\n")
