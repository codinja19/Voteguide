package com.electraguide.data

// ─────────────────────────────────────────────
//  MockData.kt
//
//  All static data for the app:
//  • MockAI – keyword-based chat responses
//  • Guide steps for each section
//  • Election timeline items
//  • Required documents list
// ─────────────────────────────────────────────

// ── Chat Message Model ────────────────────────
data class ChatMessage(
    val text   : String,
    val isUser : Boolean,  // true = sent by user, false = AI reply
    val id     : Long = System.currentTimeMillis() + (0..999).random()
)

// ── Mock AI Engine ────────────────────────────
//  Matches keywords in user input → returns structured response
object MockAI {

    // Suggested questions shown as chips in chat
    val suggestedQuestions = listOf(
        "How do I register to vote?",
        "What documents do I need?",
        "When is the next election?",
        "How does EVM work?",
        "Am I eligible to vote?",
        "What is NOTA?",
        "Where is my polling booth?",
        "How is a winner decided?",
    )

    // Main response logic
    fun getResponse(query: String): String {
        val q = query.lowercase().trim()
        return when {

            // ── Registration ──────────────────
            q.containsAny("register", "registration", "enroll", "voter id", "epic") -> """
🗂️ How to Register as a Voter

Step 1 → Visit the National Voters' Service Portal (voters.eci.gov.in) or visit your local Election Commission office.

Step 2 → Fill Form 6 (for new registrations). You can do it online or offline.

Step 3 → Submit documents:
   • Proof of Age (Aadhaar / Birth Certificate)
   • Proof of Address (Aadhaar / Passport / Utility Bill)
   • Recent passport-size photograph

Step 4 → After verification, your name is added to the Electoral Roll.

Step 5 → Download or collect your EPIC (Voter ID Card).

⏱️ Processing Time: 2–4 weeks
✅ You can track status online using your reference number!
            """.trimIndent()

            // ── Documents ─────────────────────
            q.containsAny("document", "id proof", "id card", "what do i need", "bring") -> """
📄 Documents Needed to Vote

Primary Photo ID (carry any ONE):
   ✅ Voter ID Card (EPIC) ← Best option
   ✅ Aadhaar Card
   ✅ Passport
   ✅ Driving License
   ✅ PAN Card (with photo)
   ✅ Government Employee ID
   ✅ Passbook with photo (bank/post office)

Also Carry:
   📋 Voter Slip (distributed before election day)
   📋 Any address proof if asked

❌ Not Accepted Alone:
   • Ration card without photo
   • Handwritten letters
            """.trimIndent()

            // ── How to Vote ───────────────────
            q.containsAny("how to vote", "voting process", "how vote", "cast vote", "ballot") -> """
🗳️ How to Cast Your Vote – Step by Step

Step 1 → Find your name on the Voters' List using your EPIC number at electoralsearch.eci.gov.in

Step 2 → Note your Polling Station (Booth number & address are on your Voter Slip)

Step 3 → On Election Day, reach your booth early (voting: 7 AM – 6 PM usually)

Step 4 → Show your photo ID to the polling officer

Step 5 → Your name is found in the register, you sign/thumb-print

Step 6 → Collect the Voter Slip from Polling Officer 1

Step 7 → Polling Officer 2 marks your left index finger with indelible ink 🖊️

Step 8 → Go to the EVM (Electronic Voting Machine)

Step 9 → Press the button next to your chosen candidate

Step 10 → The VVPAT machine shows a slip confirming your vote ✅

That's it! Your vote is cast anonymously and securely 🎉
            """.trimIndent()

            // ── Eligibility ───────────────────
            q.containsAny("eligible", "eligibility", "can i vote", "who can vote", "qualify") -> """
✅ Voter Eligibility in India

You CAN vote if:
   ✅ You are an Indian Citizen
   ✅ You are 18 years or older on the qualifying date
   ✅ You are ordinarily resident of the constituency
   ✅ Your name is on the Electoral Roll

You CANNOT vote if:
   ❌ You are a non-citizen / foreign national
   ❌ You are below 18 years of age
   ❌ You have been declared of unsound mind
   ❌ You are serving a prison sentence
   ❌ You have been disqualified under any law

🔍 Check your eligibility using our built-in checker →
Go to the Guide tab and tap "Check Eligibility"!
            """.trimIndent()

            // ── EVM ──────────────────────────
            q.containsAny("evm", "electronic voting", "machine", "vvpat") -> """
🖥️ What is an EVM?

EVM = Electronic Voting Machine
VVPAT = Voter Verifiable Paper Audit Trail

How it works:
   → Ballot Unit: Shows candidate names + party symbols with numbered buttons
   → Control Unit: Operated by the Polling Officer
   → VVPAT: Prints a paper slip showing your vote (visible for 7 seconds)

Key Facts:
   ✅ Tamper-proof – sealed before election
   ✅ No internet connection – fully offline
   ✅ Each vote stored in encrypted memory
   ✅ One vote per voter enforced by machine

Manufactured by:
   • BEL (Bharat Electronics Limited)
   • ECIL (Electronics Corporation of India)

🔒 EVMs are one of the most secure voting systems in the world!
            """.trimIndent()

            // ── Timeline / When ───────────────
            q.containsAny("when", "timeline", "schedule", "date", "next election", "result") -> """
📅 Indian Election Timeline (General Process)

Phase 1 – Announcement 🔔
   → Election Commission announces election dates
   → Model Code of Conduct comes into effect

Phase 2 – Nominations 📝
   → Candidates file nominations
   → Scrutiny and withdrawal of nominations

Phase 3 – Campaigning 📢
   → Political parties campaign
   → Campaign ends 48 hrs before polling

Phase 4 – Polling Day 🗳️
   → Voters cast votes at their booths
   → Usually held in multiple phases for large states

Phase 5 – Counting 🔢
   → EVM results tallied constituency-wise

Phase 6 – Results & Oath 🏛️
   → Winners declared
   → New government sworn in

📍 Check Election Commission of India website for exact dates: eci.gov.in
            """.trimIndent()

            // ── NOTA ─────────────────────────
            q.containsAny("nota", "none of the above", "reject") -> """
🚫 What is NOTA?

NOTA = "None of the Above"

It was introduced by the Supreme Court of India in 2013.

What it means:
   → You can vote but reject ALL candidates
   → Your NOTA vote is counted separately
   → It sends a message that no candidate is worthy

How to use:
   → On the EVM, NOTA appears as the LAST option
   → It has its own button with a cross symbol ✗

Important fact:
   ⚠️ Even if NOTA gets the most votes, the candidate with the highest votes among parties STILL wins
   → NOTA does not invalidate the election

Use NOTA when you want your voice heard but don't support any candidate!
            """.trimIndent()

            // ── Polling Booth ─────────────────
            q.containsAny("booth", "polling station", "where to vote", "where is my") -> """
📍 How to Find Your Polling Booth

Option 1 – Official Website:
   → Go to electoralsearch.eci.gov.in
   → Enter your EPIC number OR name + state + DOB
   → Your booth address will be shown

Option 2 – Voter Helpline:
   → Call 1950 (Toll-free Election Commission helpline)
   → Available in multiple languages

Option 3 – SMS:
   → SMS "EPIC <your voter id number>" to 1950

Option 4 – Voter Slip:
   → Booths send voter slips to registered addresses before election day
   → This contains your booth number and address

📌 Remember: You can ONLY vote at YOUR assigned booth – not any other!
            """.trimIndent()

            // ── Winner / Counting ─────────────
            q.containsAny("winner", "count", "result", "elected", "majority", "decided") -> """
🏆 How is an Election Winner Decided?

In India's First-Past-The-Post system:

Step 1 → Votes are counted constituency by constituency

Step 2 → The candidate with the MOST votes in a constituency wins
   → Even if they don't have 50%+ votes
   → This is called "Simple Majority" or "Plurality"

Example:
   Candidate A: 45,000 votes ← WINNER ✅
   Candidate B: 38,000 votes
   Candidate C: 17,000 votes

For Lok Sabha:
   → 543 constituencies → 543 winners
   → Party needing 272+ seats to form government

Coalition Government:
   → If no party gets 272, parties join together to form coalition

The President then invites the coalition leader to form government 🇮🇳
            """.trimIndent()

            // ── First Time / Beginner ─────────
            q.containsAny("first time", "first-time", "new voter", "beginner", "don't know", "help") -> """
👋 Welcome, First-Time Voter!

Here's your 5-step quick guide:

1️⃣ Register
   → Visit voters.eci.gov.in and fill Form 6
   → Or go to your nearest ERO (Electoral Registration Officer)

2️⃣ Get Your Voter ID
   → After registration, collect or download your EPIC card

3️⃣ Check Your Details
   → Verify your name on the voters' list online
   → Make sure your booth address is correct

4️⃣ On Election Day
   → Carry your photo ID + voter slip
   → Go to your assigned booth
   → Follow the officer's instructions

5️⃣ Cast Your Vote!
   → Press the button next to your chosen candidate on the EVM
   → Check the VVPAT slip confirmation

🎉 Congratulations on participating in democracy!
Use the Guide tab for detailed walkthroughs of each step.
            """.trimIndent()

            // ── Fallback ──────────────────────
            else -> """
🤖 I can help you with election-related questions!

Try asking me about:
   → How to register to vote
   → Voter eligibility criteria
   → Documents needed on Election Day
   → How to find your polling booth
   → How the EVM machine works
   → What is NOTA?
   → How winners are decided
   → The election timeline

Or tap one of the suggested questions below 👇
            """.trimIndent()
        }
    }

    // Helper extension function to check multiple keywords
    private fun String.containsAny(vararg keywords: String): Boolean =
        keywords.any { this.contains(it) }
}

// ── Guide Section Data ────────────────────────

data class GuideStep(
    val stepNumber : Int,
    val title      : String,
    val description: String,
    val icon       : String   // emoji icon
)

data class GuideSection(
    val id          : String,
    val title       : String,
    val subtitle    : String,
    val emoji       : String,
    val steps       : List<GuideStep>
)

object GuideData {

    val firstTimeVoterSteps = listOf(
        GuideStep(1, "Check Eligibility",
            "You must be 18+ years old and an Indian citizen to vote.",
            "✅"),
        GuideStep(2, "Register Online",
            "Visit voters.eci.gov.in → Click 'New Registration' → Fill Form 6 with your details.",
            "🌐"),
        GuideStep(3, "Upload Documents",
            "Upload age proof, address proof, and a passport-size photograph.",
            "📎"),
        GuideStep(4, "Track Application",
            "Use the reference number to track your application status online.",
            "🔍"),
        GuideStep(5, "Receive Voter ID",
            "Once approved, download your e-EPIC or collect your physical Voter ID card.",
            "🪪"),
        GuideStep(6, "Verify Your Details",
            "Cross-check your name and booth on the voters' list at electoralsearch.eci.gov.in.",
            "✔️"),
    )

    val votingProcessSteps = listOf(
        GuideStep(1, "Election Announced",
            "The Election Commission announces the election schedule and date.",
            "📢"),
        GuideStep(2, "Receive Voter Slip",
            "A voter slip is delivered to your address with booth details.",
            "📬"),
        GuideStep(3, "Reach Your Booth",
            "On Election Day, go to your designated polling station with photo ID.",
            "🚶"),
        GuideStep(4, "Verification",
            "Polling Officer 1 verifies your name in the electoral roll.",
            "📋"),
        GuideStep(5, "Ink Marking",
            "Polling Officer 2 applies indelible ink on your left index finger.",
            "🖊️"),
        GuideStep(6, "EVM Voting",
            "Enter the voting booth. Press the button next to your chosen candidate.",
            "🗳️"),
        GuideStep(7, "VVPAT Confirmation",
            "A paper slip shows your vote in the VVPAT machine for 7 seconds.",
            "🖨️"),
        GuideStep(8, "Done!",
            "You've voted! Your vote is anonymous and securely stored.",
            "🎉"),
    )

    val requiredDocuments = listOf(
        GuideStep(1, "Voter ID Card (EPIC)",
            "The primary and most accepted document. Issued by the Election Commission.",
            "🪪"),
        GuideStep(2, "Aadhaar Card",
            "Accepted as valid photo identity proof at polling stations.",
            "🔑"),
        GuideStep(3, "Passport",
            "Valid Indian passport with photo is accepted.",
            "🛂"),
        GuideStep(4, "Driving Licence",
            "Valid driving license with photograph is accepted.",
            "🚗"),
        GuideStep(5, "PAN Card",
            "PAN card with photograph is accepted as ID proof.",
            "💳"),
        GuideStep(6, "Voter Slip",
            "Not mandatory but recommended – distributed before election day.",
            "📋"),
    )
}

// ── Timeline Data ─────────────────────────────

data class TimelineItem(
    val phase    : String,
    val title    : String,
    val details  : String,
    val duration : String,
    val emoji    : String
)

object TimelineData {
    val items = listOf(
        TimelineItem(
            phase    = "Phase 1",
            title    = "Election Announcement",
            details  = "The Election Commission of India announces the election schedule. The Model Code of Conduct (MCC) comes into effect, restricting government from announcing new policies or schemes.",
            duration = "60–90 days before polling",
            emoji    = "📣"
        ),
        TimelineItem(
            phase    = "Phase 2",
            title    = "Filing Nominations",
            details  = "Candidates file nomination papers with the Returning Officer. Each paper must have a proposer and the candidate's declaration. A security deposit is also paid.",
            duration = "~45 days before polling",
            emoji    = "📝"
        ),
        TimelineItem(
            phase    = "Phase 3",
            title    = "Scrutiny & Withdrawals",
            details  = "Nominations are scrutinized for validity. Candidates can withdraw nominations. The final list of contesting candidates is published.",
            duration = "~40 days before polling",
            emoji    = "🔎"
        ),
        TimelineItem(
            phase    = "Phase 4",
            title    = "Election Campaign",
            details  = "Parties and candidates campaign actively – rallies, speeches, door-to-door. All campaign activities must stop 48 hours before polling begins (Silent Period).",
            duration = "~30 days of campaigning",
            emoji    = "📢"
        ),
        TimelineItem(
            phase    = "Phase 5",
            title    = "Polling Day 🗳️",
            details  = "Voters visit their designated booths. Polling is conducted in multiple phases for large states. Voting hours are typically 7 AM to 6 PM. Security is high.",
            duration = "1 day per phase",
            emoji    = "🗳️"
        ),
        TimelineItem(
            phase    = "Phase 6",
            title    = "Vote Counting",
            details  = "Votes are counted at counting centers under strict supervision. EVM results are tallied. Agents from each party can observe the counting process.",
            duration = "Counting Day",
            emoji    = "🔢"
        ),
        TimelineItem(
            phase    = "Phase 7",
            title    = "Results Declared",
            details  = "Winners in each constituency are declared. The party/coalition with majority seats is invited to form the government. The President appoints the Prime Minister.",
            duration = "1–2 days after counting",
            emoji    = "🏆"
        ),
        TimelineItem(
            phase    = "Phase 8",
            title    = "Government Formation",
            details  = "The winning leader is sworn in as Prime Minister. Cabinet ministers are appointed. The new government presents its agenda in Parliament.",
            duration = "Within 2 weeks of results",
            emoji    = "🏛️"
        ),
    )
}

// ── Quick Stats for Home Screen ───────────────
data class StatItem(val value: String, val label: String, val emoji: String)

object HomeStats {
    val stats = listOf(
        StatItem("96 Cr+", "Registered Voters", "🗳️"),
        StatItem("10.5 L+", "Polling Stations",  "📍"),
        StatItem("543",     "Lok Sabha Seats",   "🏛️"),
        StatItem("18+",     "Voting Age",        "✅"),
    )
}
