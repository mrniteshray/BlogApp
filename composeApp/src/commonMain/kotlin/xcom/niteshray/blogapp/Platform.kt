package xcom.niteshray.blogapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform