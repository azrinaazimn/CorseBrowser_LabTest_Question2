package my.edu.umt.corsebrowser

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.activityViewModels
import com.example.labfragment2.SharedViewModel
import com.example.labfragment2.databinding.FragmentListBinding
import kotlin.properties.ReadOnlyProperty

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class ListFragment : Fragment() {
    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!
    // One ViewModel shared through the Activity
    private val viewModel: SharedViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val districts = listOf("Kuala Terengganu", "Kemaman", "Besut", "Dungun")
        binding.listView.adapter = ArrayAdapter(
            requireContext(), android.R.layout.simple_list_item_1, districts
        )
        binding.listView.setOnItemClickListener { _, _, position, _ ->
            viewModel.select(districts[position])
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}