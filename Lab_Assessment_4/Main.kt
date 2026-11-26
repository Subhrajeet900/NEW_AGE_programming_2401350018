data class Course(
    val id: String,
    val title: String,
    val credits: Int,
    val instructor: String?
)

data class Student(
    val id: Int,
    val name: String,
    val email: String?,
    val courses: List<Course>
)

fun Course.summary(): String {
    val teacher = instructor ?: "Staff"
    return "$title ($credits credits, Instructor: $teacher)"
}

fun Student.totalCredits(): Int {
    var sum = 0
    for (course in courses) {
        sum += course.credits
    }
    return sum
}

fun Student.contactInfo(): String {
    return email ?: "No email provided"
}

class CourseListBuilder {
    val courses = mutableListOf<Course>()

    fun course(id: String, title: String, credits: Int, instructor: String? = null) {
        courses.add(Course(id, title, credits, instructor))
    }
}

class RegistrationBuilder {
    val students = mutableListOf<Student>()

    fun student(id: Int, name: String, email: String?, block: CourseListBuilder.() -> Unit) {
        val builder = CourseListBuilder()
        builder.block()
        students.add(Student(id, name, email, builder.courses))
    }
}

fun registration(block: RegistrationBuilder.() -> Unit): List<Student> {
    val builder = RegistrationBuilder()
    builder.block()
    return builder.students
}

class ReportBuilder {
    var title: String = ""
    val lines = mutableListOf<String>()

    fun line(text: String) {
        lines.add(text)
    }

    fun display() {
        println("\n=== $title ===")
        for (l in lines) {
            println(l)
        }
    }
}

fun report(block: ReportBuilder.() -> Unit): ReportBuilder {
    val r = ReportBuilder()
    r.block()
    return r
}

fun main() {
    val students = registration {
        student(101, "Subhrajeet", "subhrajeet@gmail.com") {
            course("CS101", "Kotlin Programming", 4, "Dr. Sharma")
            course("CS102", "Data Structures", 3, null)
            course("CS103", "Algorithms", 4, "Dr. Sharma")
        }
        student(102, "Amit", null) {
            course("CS101", "Kotlin Programming", 4, "Dr. Sharma")
            course("CS104", "Web Development", 2, "Prof. Verma")
        }
        student(103, "Priya", "priya@gmail.com") {
            course("CS102", "Data Structures", 3, null)
            course("CS105", "Database Systems", 3, "Prof. Verma")
        }
    }

    val allCourses = students.flatMap { it.courses }.distinctBy { it.id }

    val courseTitles = allCourses.map { it.title }

    val highCreditCourses = allCourses.filter { it.credits >= 4 }

    val totalCredits = allCourses.map { it.credits }.reduce { acc, credits -> acc + credits }

    val coursesByInstructor = allCourses.groupBy { it.instructor ?: "Unassigned" }

    report {
        title = "STUDENT COURSE REGISTRATION REPORT"

        line("1. DOMAIN & EXTENSION FUNCTIONS DEMO:")
        for (s in students) {
            line("Student: ${s.name} | Contact: ${s.contactInfo()} | Total Credits: ${s.totalCredits()}")
            for (c in s.courses) {
                line("   - ${c.summary()}")
            }
        }

        line("\n2. FUNCTIONAL TRANSFORMATIONS:")
        line("All Course Titles (map): $courseTitles")
        line("High Credit Courses (filter >= 4 credits): ${highCreditCourses.map { it.title }}")
        line("Total Credits Across All Unique Courses (reduce): $totalCredits")

        line("\n3. GROUP BY INSTRUCTOR:")
        for ((instructor, courses) in coursesByInstructor) {
            val titles = courses.map { it.title }
            line("$instructor: $titles")
        }
    }.display()
}
