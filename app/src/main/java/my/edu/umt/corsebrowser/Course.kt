package my.edu.umt.corsebrowser

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.labfragment2.R

data class Course(val code: String, val name: String, val credits:Int)

val courses = listOf(
    Course("LAB101" , "INTRODUCTION TO KOTLIN",3),
    Course("LAB102" , "LAYOUT AND VIEWS",3),
    Course("LAB103" , "ACTIVITY LIFECYCLE",2),
    Course("LAB104" , "INTENTS",2),
    Course("LAB105" , "FRAGMENTS",3),
    Course("LAB106" , "VIEWMODEL AND LIVEDATA",3),
    Course("LAB107" , "RECYCLERVIEW",2),
    Course("LAB108" , "NAVIGATION",2),
)