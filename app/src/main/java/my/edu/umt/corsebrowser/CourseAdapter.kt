package my.edu.umt.corsebrowser

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.R
import androidx.recyclerview.widget.RecyclerView
import com.example.labfragment2.databinding.ItemCourseBinding

class CourseAdapter(
    private val items: List<Course>,
    privat val onClick: (Course) -> Unit
) : RecyclerViewAdapter<CourseAdapter.CourseViewHolder>() {

    class CourseViewHolder(val binding: ItemCourseBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(holder: CourseViewHolder, position: Int) {
        val course = items[position]
        val context = holder.binding.root.context
        holder.binding.textCode.text = course.code
        holder.binding.textName.text = course.name
        holder.binding.textCredits.text = context.getString(R.string.credit_hours, course.credits)
        holder.binding.root.setOnClickListener { onClick(course) }
    }

    override fun getItemCount(): Int = items.size
}

