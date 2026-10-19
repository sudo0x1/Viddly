package com.dev.viddly.data




data class CourseSection(
    val id: Int=-0,
    val title: String="",
    val titleEn: String="",
    val videoUri:String="",
)

data class CourseItem(
    val id:Int=0,
    val name:String="",
    val nameEn:String="",
    val title:String="",
    val titleEn:String="",
    val image:String="",
    val introductionVideo:String = "",
    val section:List<CourseSection> = emptyList(),
)


val aiCourses = listOf(
    CourseItem(
        id = 5,
        name = "جيت باك كومبوز",
        nameEn = "Jetpack Compose",
        title = "أكمل دورة لتعلم Jetpack Compose لتصميم واجهات المستخدم في أندرويد",
        titleEn = "The most complete course to learn Jetpack Compose for Android UI design",
        image = "https://images.unsplash.com/photo-1607252650355-f7fd0460ccdb?w=511&h=312&fit=crop",
        introductionVideo = "https://www.youtube.com/watch?v=XXXXXXXXXXX", // Jetpack Compose intro
        section = listOf<CourseSection>(
            CourseSection(
                id = 50,
                title = "ما هو Jetpack Compose؟",
                titleEn = "What is Jetpack Compose?",
                videoUri = "https://www.youtube.com/watch?v=XXXXXXXXXXX" // What is Jetpack Compose
            ),
            CourseSection(
                id = 51,
                title = "الفرق بين مكتبة Jetpack و Compose",
                titleEn = "The difference between Jetpack library and Compose",
                videoUri = "https://www.youtube.com/watch?v=XXXXXXXXXXX" // Jetpack vs Compose
            ),
        )
    ),
)

val websiteDesignCourses = listOf(
    CourseItem(
        id = 5,
        name = "جيت باك كومبوز",
        nameEn = "Jetpack Compose",
        title = "أكمل دورة لتعلم Jetpack Compose لتصميم واجهات المستخدم في أندرويد",
        titleEn = "The most complete course to learn Jetpack Compose for Android UI design",
        image = "https://images.unsplash.com/photo-1607252650355-f7fd0460ccdb?w=511&h=312&fit=crop",
        introductionVideo = "https://www.youtube.com/watch?v=XXXXXXXXXXX", // Jetpack Compose intro
        section = listOf<CourseSection>(
            CourseSection(
                id = 50,
                title = "ما هو Jetpack Compose؟",
                titleEn = "What is Jetpack Compose?",
                videoUri = "https://www.youtube.com/watch?v=XXXXXXXXXXX" // What is Jetpack Compose
            ),
            CourseSection(
                id = 51,
                title = "الفرق بين مكتبة Jetpack و Compose",
                titleEn = "The difference between Jetpack library and Compose",
                videoUri = "https://www.youtube.com/watch?v=XXXXXXXXXXX" // Jetpack vs Compose
            ),
        )
    ),
)
val mobileAppDevelopmentCourses = listOf(
    CourseItem(
        id = 5,
        name = "جيت باك كومبوز",
        nameEn = "Jetpack Compose",
        title = "أكمل دورة لتعلم Jetpack Compose لتصميم واجهات المستخدم في أندرويد",
        titleEn = "The most complete course to learn Jetpack Compose for Android UI design",
        image = "https://images.unsplash.com/photo-1607252650355-f7fd0460ccdb?w=511&h=312&fit=crop",
        introductionVideo = "https://www.youtube.com/watch?v=XXXXXXXXXXX", // Jetpack Compose intro
        section = listOf<CourseSection>(
            CourseSection(
                id = 50,
                title = "ما هو Jetpack Compose؟",
                titleEn = "What is Jetpack Compose?",
                videoUri = "https://www.youtube.com/watch?v=XXXXXXXXXXX" // What is Jetpack Compose
            ),
            CourseSection(
                id = 51,
                title = "الفرق بين مكتبة Jetpack و Compose",
                titleEn = "The difference between Jetpack library and Compose",
                videoUri = "https://www.youtube.com/watch?v=XXXXXXXXXXX" // Jetpack vs Compose
            ),
        )
    ),
)

val gameDevelopmentCourses = listOf(
    CourseItem(
        id = 5,
        name = "جيت باك كومبوز",
        nameEn = "Jetpack Compose",
        title = "أكمل دورة لتعلم Jetpack Compose لتصميم واجهات المستخدم في أندرويد",
        titleEn = "The most complete course to learn Jetpack Compose for Android UI design",
        image = "https://images.unsplash.com/photo-1607252650355-f7fd0460ccdb?w=511&h=312&fit=crop",
        introductionVideo = "https://www.youtube.com/watch?v=XXXXXXXXXXX", // Jetpack Compose intro
        section = listOf<CourseSection>(
            CourseSection(
                id = 50,
                title = "ما هو Jetpack Compose؟",
                titleEn = "What is Jetpack Compose?",
                videoUri = "https://www.youtube.com/watch?v=XXXXXXXXXXX" // What is Jetpack Compose
            ),
            CourseSection(
                id = 51,
                title = "الفرق بين مكتبة Jetpack و Compose",
                titleEn = "The difference between Jetpack library and Compose",
                videoUri = "https://www.youtube.com/watch?v=XXXXXXXXXXX" // Jetpack vs Compose
            ),
        )
    ),
)


val courses = listOf(websiteDesignCourses,mobileAppDevelopmentCourses,aiCourses,gameDevelopmentCourses)