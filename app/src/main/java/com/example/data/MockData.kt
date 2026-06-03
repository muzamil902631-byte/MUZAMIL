package com.example.data

data class Camera(
    val id: String,
    val title: String,
    val location: String,
    val country: String,
    val imageUrl: String,
    val isLive: Boolean = true
)

object MockData {
    val allCameras = listOf(
        Camera(
            id = "cam_1",
            title = "Times Square Live",
            location = "New York City, NY",
            country = "United States",
            imageUrl = "https://images.unsplash.com/photo-1534430480872-3498386e7856?w=800&q=80"
        ),
        Camera(
            id = "cam_2",
            title = "Shibuya Crossing",
            location = "Tokyo",
            country = "Japan",
            imageUrl = "https://images.unsplash.com/photo-1542051812871-75ec4294ca7b?w=800&q=80"
        ),
        Camera(
            id = "cam_3",
            title = "Eiffel Tower View",
            location = "Paris",
            country = "France",
            imageUrl = "https://images.unsplash.com/photo-1511739001486-6bfe10ce785f?w=800&q=80"
        ),
        Camera(
            id = "cam_4",
            title = "Piazza Navona",
            location = "Rome",
            country = "Italy",
            imageUrl = "https://images.unsplash.com/photo-1552832230-c0197dd311b5?w=800&q=80"
        ),
        Camera(
            id = "cam_5",
            title = "Bondi Beach",
            location = "Sydney",
            country = "Australia",
            imageUrl = "https://images.unsplash.com/photo-1621360841013-c76831f1fc8a?w=800&q=80"
        ),
        Camera(
            id = "cam_6",
            title = "Copacabana Coast",
            location = "Rio de Janeiro",
            country = "Brazil",
            imageUrl = "https://images.unsplash.com/photo-1483729558449-99ef09a8c325?w=800&q=80"
        ),
        Camera(
            id = "cam_7",
            title = "Downtown Traffic",
            location = "Toronto",
            country = "Canada",
            imageUrl = "https://images.unsplash.com/photo-1477545164472-882200dc89d5?w=800&q=80"
        ),
        Camera(
            id = "cam_8",
            title = "Tower Bridge Live",
            location = "London",
            country = "United Kingdom",
            imageUrl = "https://images.unsplash.com/photo-1513635269975-59663e0ac1ad?w=800&q=80"
        ),
        Camera(
            id = "cam_9",
            title = "Badshahi Mosque",
            location = "Lahore",
            country = "Pakistan",
            imageUrl = "https://images.unsplash.com/photo-1610411800185-1317d7b27ff7?w=800&q=80"
        ),
        Camera(
            id = "cam_10",
            title = "Burj Khalifa Stream",
            location = "Dubai",
            country = "United Arab Emirates",
            imageUrl = "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=800&q=80"
        ),
        Camera(
            id = "cam_11",
            title = "Faisal Mosque View",
            location = "Islamabad",
            country = "Pakistan",
            imageUrl = "https://images.unsplash.com/photo-1588636787884-699eecca326c?w=800&q=80"
        )
    )
}
